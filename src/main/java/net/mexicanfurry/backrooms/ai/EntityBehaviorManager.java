// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.ai;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.BlockPos;

import java.util.*;

@EventBusSubscriber(modid = "backrooms")
public final class EntityBehaviorManager {
	private static final String OWNER_MOD_ID = "backrooms";
	private static final String FLEE_KEY = OWNER_MOD_ID + ":advanced_procedures_flee";
	private static final String FOLLOW_KEY = OWNER_MOD_ID + ":advanced_procedures_follow";
	private static final Map<ServerLevel, Map<UUID, Task>> ACTIVE = new WeakHashMap<>();
	private static final double FLEE_SCAN_RADIUS = 16.0D;
	private static final long FLEE_SCAN_INTERVAL = 10L;

	private enum Mode {
		FLEE, FOLLOW
	}

	private static final class FleeThreat {
		final String key;
		final boolean allVictims;
		final boolean entityThreat;
		final boolean allTargets;
		final UUID targetId;
		final EntityType<?> threatEntityType;
		final Block threatBlock;
		double distance;
		double speed;
		Vec3 cachedThreatPos;
		long nextThreatScan;

		FleeThreat(String key, boolean allVictims, boolean entityThreat, boolean allTargets, UUID targetId, EntityType<?> threatEntityType, Block threatBlock, double distance, double speed) {
			this.key = key;
			this.allVictims = allVictims;
			this.entityThreat = entityThreat;
			this.allTargets = allTargets;
			this.targetId = targetId;
			this.threatEntityType = threatEntityType;
			this.threatBlock = threatBlock;
			this.distance = distance;
			this.speed = speed;
		}
	}

	private static final class GlobalFleeRule {
		final EntityType<?> victimType;
		final FleeThreat threat;

		GlobalFleeRule(EntityType<?> victimType, FleeThreat threat) {
			this.victimType = victimType;
			this.threat = threat;
		}
	}

	private static final class GlobalFleeRuleSavedData extends SavedData {
		private static final String DATA_NAME = "backrooms_advanced_procedures_flee_rules";
		private final Map<String, GlobalFleeRule> rules = new HashMap<>();
		private static final SavedData.Factory<GlobalFleeRuleSavedData> FACTORY = new SavedData.Factory<>(GlobalFleeRuleSavedData::new, GlobalFleeRuleSavedData::load, null);

		private GlobalFleeRuleSavedData() {
		}

		static GlobalFleeRuleSavedData get(ServerLevel level) {
			ServerLevel overworld = level.getServer().getLevel(Level.OVERWORLD);
			if (overworld == null)
				overworld = level;
			return overworld.getDataStorage().computeIfAbsent(FACTORY, DATA_NAME);
		}

		boolean putRule(String key, GlobalFleeRule rule) {
			GlobalFleeRule previous = rules.get(key);
			if (previous != null && Double.compare(previous.threat.distance, rule.threat.distance) == 0 && Double.compare(previous.threat.speed, rule.threat.speed) == 0)
				return false;
			rules.put(key, rule);
			setDirty();
			return true;
		}

		boolean removeRule(String key) {
			if (rules.remove(key) == null)
				return false;
			setDirty();
			return true;
		}

		private static GlobalFleeRuleSavedData load(CompoundTag tag, HolderLookup.Provider provider) {
			GlobalFleeRuleSavedData data = new GlobalFleeRuleSavedData();
			ListTag list = tag.getList("Rules", Tag.TAG_COMPOUND);
			for (int i = 0; i < list.size(); i++) {
				CompoundTag entry = list.getCompound(i);
				EntityType<?> victimType = EntityType.byString(entry.getString("VictimType")).orElse(null);
				FleeThreat threat = readFleeThreat(entry.getCompound("Threat"));
				if (victimType == null || threat == null || !threat.allVictims)
					continue;
				data.rules.put(makeGlobalRuleKey(victimType, threat.key), new GlobalFleeRule(victimType, threat));
			}
			return data;
		}

		@Override
		public CompoundTag save(CompoundTag tag, HolderLookup.Provider provider) {
			ListTag list = new ListTag();
			for (GlobalFleeRule rule : rules.values()) {
				CompoundTag entry = new CompoundTag();
				ResourceLocation victimId = EntityType.getKey(rule.victimType);
				if (victimId == null)
					continue;
				entry.putString("VictimType", victimId.toString());
				entry.put("Threat", writeFleeThreat(rule.threat));
				list.add(entry);
			}
			tag.put("Rules", list);
			return tag;
		}
	}

	private static final class Task {
		final UUID sourceId;
		final Mode mode;
		final List<FleeThreat> fleeThreats = new ArrayList<>();
		UUID targetId;
		double distance, speed, maxDistance;
		String stopWhen = "FOREVER";
		boolean overrideAI, attack;
		double lastSourceHealth = Double.NaN;
		double lastTargetHealth = Double.NaN;
		long nextRepath;
		Vec3 lastPathTarget;

		Task(UUID sourceId, Mode mode) {
			this.sourceId = sourceId;
			this.mode = mode;
		}
	}

	private EntityBehaviorManager() {
	}

	public static synchronized void setFlee(ServerLevel level, Mob source, Entity threat, Block threatBlock, String scopeMode, double distance, double speed, boolean active) {
		if (level == null || source == null || source.isRemoved() || source.level() != level)
			return;
		boolean entityThreat = threat != null && threat != source && !threat.isRemoved() && threat.isAlive() && threat.level() == level;
		boolean blockThreat = !entityThreat && threatBlock != null && threatBlock != Blocks.AIR;
		if (!entityThreat && !blockThreat)
			return;
		String scope = scopeMode == null ? "ALL_VICTIMS_ALL_TARGETS" : scopeMode;
		boolean allVictims = "ALL_VICTIMS_ALL_TARGETS".equals(scope) || "ONLY_ALL_VICTIMS".equals(scope);
		boolean allTargets = "ALL_VICTIMS_ALL_TARGETS".equals(scope) || "ONLY_ALL_TARGETS".equals(scope);
		if (blockThreat)
			allTargets = true;
		UUID targetId = entityThreat && !allTargets ? threat.getUUID() : null;
		EntityType<?> targetType = entityThreat ? threat.getType() : null;
		Block selectedBlock = blockThreat ? threatBlock : Blocks.AIR;
		String threatKey = makeThreatKey(allVictims, entityThreat, allTargets, targetId, targetType, selectedBlock);
		double safeDistance = clamp(Double.isFinite(distance) && distance > 0.0D ? distance : 16.0D, 1.0D, 128.0D);
		double safeSpeed = clamp(speed, 0.1D, 4.0D);
		FleeThreat requestedRule = new FleeThreat(threatKey, allVictims, entityThreat, allTargets, targetId, targetType, selectedBlock, safeDistance, safeSpeed);
		if (!allVictims) {
			updateFleeRule(level, source, requestedRule, active);
			return;
		}
		GlobalFleeRuleSavedData globalData = GlobalFleeRuleSavedData.get(level);
		String globalKey = makeGlobalRuleKey(source.getType(), threatKey);
		boolean changed;
		if (active) {
			changed = globalData.putRule(globalKey, new GlobalFleeRule(source.getType(), copyFleeThreat(requestedRule)));
		} else {
			changed = globalData.removeRule(globalKey);
		}
		if (!changed)
			return;
		for (ServerLevel victimLevel : level.getServer().getAllLevels()) {
			for (Entity entity : victimLevel.getAllEntities()) {
				if (entity instanceof Mob victim && !victim.isRemoved() && victim.isAlive() && victim.getType() == source.getType()) {
					updateFleeRule(victimLevel, victim, requestedRule, active);
				}
			}
		}
	}

	private static String makeThreatKey(boolean allVictims, boolean entityThreat, boolean allTargets, UUID targetId, EntityType<?> targetType, Block block) {
		String victimScope = allVictims ? "ALL_VICTIMS" : "SINGLE_VICTIM";
		if (entityThreat) {
			if (allTargets) {
				net.minecraft.resources.ResourceLocation entityId = targetType == null ? null : EntityType.getKey(targetType);
				return victimScope + "|ENTITY_TYPE|" + (entityId == null ? "unknown" : entityId.toString());
			}
			return victimScope + "|ENTITY_INSTANCE|" + (targetId == null ? "unknown" : targetId.toString());
		}
		net.minecraft.resources.ResourceLocation blockId = block == null ? null : BuiltInRegistries.BLOCK.getKey(block);
		return victimScope + "|BLOCK_TYPE|" + (blockId == null ? "unknown" : blockId.toString());
	}

	private static String makeGlobalRuleKey(EntityType<?> victimType, String threatKey) {
		ResourceLocation victimId = EntityType.getKey(victimType);
		return (victimId == null ? "unknown" : victimId.toString()) + "|" + threatKey;
	}

	private static FleeThreat copyFleeThreat(FleeThreat source) {
		return new FleeThreat(source.key, source.allVictims, source.entityThreat, source.allTargets, source.targetId, source.threatEntityType, source.threatBlock, source.distance, source.speed);
	}

	private static void updateFleeRule(ServerLevel level, Mob source, FleeThreat requestedRule, boolean active) {
		Map<UUID, Task> tasks = ACTIVE.get(level);
		Task task = tasks == null ? null : tasks.get(source.getUUID());
		if (!active) {
			if (task == null || task.mode != Mode.FLEE)
				return;
			boolean removed = task.fleeThreats.removeIf(rule -> rule.key.equals(requestedRule.key));
			if (!removed)
				return;
			if (task.fleeThreats.isEmpty()) {
				tasks.remove(source.getUUID());
				source.getPersistentData().remove(FLEE_KEY);
				if (tasks.isEmpty())
					ACTIVE.remove(level);
				source.getNavigation().stop();
			} else {
				persistFlee(source, task);
			}
			return;
		}
		if (tasks == null)
			tasks = ACTIVE.computeIfAbsent(level, ignored -> new HashMap<>());
		if (task == null || task.mode != Mode.FLEE) {
			task = new Task(source.getUUID(), Mode.FLEE);
			tasks.put(source.getUUID(), task);
		}
		FleeThreat existing = null;
		for (FleeThreat rule : task.fleeThreats) {
			if (rule.key.equals(requestedRule.key)) {
				existing = rule;
				break;
			}
		}
		if (existing == null) {
			task.fleeThreats.add(copyFleeThreat(requestedRule));
		} else {
			existing.distance = requestedRule.distance;
			existing.speed = requestedRule.speed;
			existing.cachedThreatPos = null;
			existing.nextThreatScan = 0L;
		}
		persistFlee(source, task);
	}

	public static synchronized void setFollow(ServerLevel level, Mob source, Entity target, double distance, double speed, double maxDistance, String stopWhen, boolean overrideAI, boolean attack, boolean manualStop) {
		if (level == null || source == null || source.isRemoved() || source.level() != level)
			return;
		if (manualStop) {
			removeTask(level, source, Mode.FOLLOW);
			return;
		}
		if (target != null && (target.isRemoved() || !target.isAlive() || target.level() != level || target == source))
			return;
		Map<UUID, Task> tasks = ACTIVE.get(level);
		Task task = tasks == null ? null : tasks.get(source.getUUID());
		if (target == null && (task == null || task.mode != Mode.FOLLOW))
			return;
		if (tasks == null)
			tasks = ACTIVE.computeIfAbsent(level, ignored -> new HashMap<>());
		if (task == null || task.mode != Mode.FOLLOW || (target != null && !Objects.equals(task.targetId, target.getUUID()))) {
			if (target == null)
				return;
			task = new Task(source.getUUID(), Mode.FOLLOW);
			task.targetId = target.getUUID();
			task.lastSourceHealth = source.getHealth();
			task.lastTargetHealth = target instanceof LivingEntity living ? living.getHealth() : Double.NaN;
			tasks.put(source.getUUID(), task);
		} else if (target != null) {
			task.targetId = target.getUUID();
		}
		task.distance = clamp(distance, 0.0D, 128.0D);
		task.speed = clamp(speed, 0.1D, 4.0D);
		task.maxDistance = clamp(maxDistance, 0.0D, 512.0D);
		task.stopWhen = stopWhen == null ? "FOREVER" : stopWhen;
		task.overrideAI = overrideAI;
		task.attack = attack;
		persistFollow(source, task);
	}

	private static UUID readUuid(String value) {
		if (value == null || value.isBlank())
			return null;
		try {
			return UUID.fromString(value);
		} catch (IllegalArgumentException ignored) {
			return null;
		}
	}

	private static double clamp(double value, double min, double max) {
		if (!Double.isFinite(value))
			return min;
		return Math.max(min, Math.min(max, value));
	}

	private static Vec3 findFleeThreatPosition(ServerLevel level, Mob source, FleeThreat threat, Entity target, long gameTime) {
		if (threat.entityThreat && !threat.allTargets) {
			if (target == null || target == source || target.isRemoved() || !target.isAlive() || target.level() != level)
				return null;
			return target.position().add(0.0D, target.getBbHeight() * 0.5D, 0.0D);
		}
		if (gameTime < threat.nextThreatScan)
			return threat.cachedThreatPos;
		double radius = threat.entityThreat ? Math.max(FLEE_SCAN_RADIUS, threat.distance) : FLEE_SCAN_RADIUS;
		double radiusSqr = radius * radius;
		Vec3 sourceCenter = source.position().add(0.0D, source.getBbHeight() * 0.5D, 0.0D);
		Vec3 repulsion = Vec3.ZERO;
		Vec3 nearestAway = null;
		double nearestSqr = Double.POSITIVE_INFINITY;
		if (threat.entityThreat && threat.allTargets) {
			if (threat.threatEntityType != null) {
				AABB searchBox = source.getBoundingBox().inflate(radius);
				if (threat.threatEntityType == EntityType.PLAYER) {
					for (net.minecraft.world.entity.player.Player candidate : level.players()) {
						if (candidate.getUUID().equals(source.getUUID()) || !candidate.isAlive() || !searchBox.intersects(candidate.getBoundingBox()))
							continue;
						Vec3 candidatePos = candidate.position().add(0.0D, candidate.getBbHeight() * 0.5D, 0.0D);
						Vec3 away = sourceCenter.subtract(candidatePos);
						double d = away.lengthSqr();
						if (d > radiusSqr)
							continue;
						if (d < nearestSqr) {
							nearestSqr = d;
							nearestAway = away;
						}
						repulsion = repulsion.add(away.scale(1.0D / Math.max(d, 0.25D)));
					}
				} else {
					for (Entity candidate : level.getEntities(source, searchBox, entity -> entity.isAlive() && entity.getType() == threat.threatEntityType)) {
						Vec3 candidatePos = candidate.position().add(0.0D, candidate.getBbHeight() * 0.5D, 0.0D);
						Vec3 away = sourceCenter.subtract(candidatePos);
						double d = away.lengthSqr();
						if (d > radiusSqr)
							continue;
						if (d < nearestSqr) {
							nearestSqr = d;
							nearestAway = away;
						}
						repulsion = repulsion.add(away.scale(1.0D / Math.max(d, 0.25D)));
					}
				}
			}
		} else if (!threat.entityThreat && threat.threatBlock != null && threat.threatBlock != Blocks.AIR) {
			BlockPos origin = source.blockPosition();
			int scan = (int) Math.ceil(radius);
			for (int dx = -scan; dx <= scan; dx++) {
				for (int dy = -scan; dy <= scan; dy++) {
					for (int dz = -scan; dz <= scan; dz++) {
						double cx = origin.getX() + dx + 0.5D;
						double cy = origin.getY() + dy + 0.5D;
						double cz = origin.getZ() + dz + 0.5D;
						Vec3 candidatePos = new Vec3(cx, cy, cz);
						Vec3 away = sourceCenter.subtract(candidatePos);
						double d = away.lengthSqr();
						if (d > radiusSqr)
							continue;
						BlockPos cursor = origin.offset(dx, dy, dz);
						if (!level.hasChunkAt(cursor) || !level.getBlockState(cursor).is(threat.threatBlock))
							continue;
						if (d < nearestSqr) {
							nearestSqr = d;
							nearestAway = away;
						}
						repulsion = repulsion.add(away.scale(1.0D / Math.max(d, 0.25D)));
					}
				}
			}
		}
		Vec3 closest = null;
		if (nearestAway != null) {
			if (repulsion.lengthSqr() < 1.0E-6D)
				repulsion = nearestAway;
			if (repulsion.lengthSqr() < 1.0E-6D)
				repulsion = new Vec3(1.0D, 0.0D, 0.0D);
			closest = sourceCenter.subtract(repulsion.normalize().scale(Math.sqrt(nearestSqr)));
		}
		threat.cachedThreatPos = closest;
		threat.nextThreatScan = gameTime + FLEE_SCAN_INTERVAL;
		return closest;
	}

	private static CompoundTag writeFleeThreat(FleeThreat threat) {
		CompoundTag data = new CompoundTag();
		data.putBoolean("allVictims", threat.allVictims);
		data.putBoolean("entityThreat", threat.entityThreat);
		data.putBoolean("allTargets", threat.allTargets);
		if (threat.targetId != null)
			data.putString("target", threat.targetId.toString());
		if (threat.threatEntityType != null) {
			ResourceLocation entityId = EntityType.getKey(threat.threatEntityType);
			if (entityId != null)
				data.putString("entityType", entityId.toString());
		}
		if (threat.threatBlock != null && threat.threatBlock != Blocks.AIR) {
			ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(threat.threatBlock);
			if (blockId != null)
				data.putString("block", blockId.toString());
		}
		data.putDouble("distance", threat.distance);
		data.putDouble("speed", threat.speed);
		return data;
	}

	private static void persistFlee(Mob source, Task task) {
		ListTag list = new ListTag();
		for (FleeThreat threat : task.fleeThreats)
			list.add(writeFleeThreat(threat));
		if (list.isEmpty())
			source.getPersistentData().remove(FLEE_KEY);
		else
			source.getPersistentData().put(FLEE_KEY, list);
		source.getPersistentData().remove(FOLLOW_KEY);
	}

	private static void persistFollow(Mob source, Task task) {
		CompoundTag data = new CompoundTag();
		if (task.targetId != null)
			data.putString("target", task.targetId.toString());
		data.putDouble("distance", task.distance);
		data.putDouble("speed", task.speed);
		data.putDouble("maxDistance", task.maxDistance);
		data.putString("stopWhen", task.stopWhen);
		data.putBoolean("overrideAI", task.overrideAI);
		data.putBoolean("attack", task.attack);
		source.getPersistentData().put(FOLLOW_KEY, data);
		source.getPersistentData().remove(FLEE_KEY);
	}

	private static FleeThreat readFleeThreat(CompoundTag data) {
		boolean allVictims = data.getBoolean("allVictims");
		boolean entityThreat = data.getBoolean("entityThreat");
		boolean allTargets = (data.contains("allTargets") ? data.getBoolean("allTargets") : data.getBoolean("sameEntityType"));
		UUID targetId = readUuid(data.getString("target"));
		EntityType<?> targetType = EntityType.byString(data.getString("entityType")).orElse(null);
		ResourceLocation blockId = ResourceLocation.tryParse(data.getString("block"));
		Block block = blockId == null ? Blocks.AIR : BuiltInRegistries.BLOCK.getOptional(blockId).orElse(Blocks.AIR);
		if ((entityThreat && allTargets && targetType == null) || (entityThreat && !allTargets && targetId == null) || (!entityThreat && block == Blocks.AIR))
			return null;
		String key = makeThreatKey(allVictims, entityThreat, allTargets, targetId, targetType, block);
		return new FleeThreat(key, allVictims, entityThreat, allTargets, targetId, targetType, block, clamp(data.getDouble("distance"), 1.0D, 128.0D), clamp(data.getDouble("speed"), 0.1D, 4.0D));
	}

	public static synchronized void clearFlee(ServerLevel level, Mob source) {
		if (level == null || source == null || source.isRemoved() || source.level() != level)
			return;
		clearGlobalFleeRulesForVictimType(level, source.getType());
		removeTask(level, source, Mode.FLEE);
	}

	private static void clearGlobalFleeRulesForVictimType(ServerLevel level, EntityType<?> victimType) {
		GlobalFleeRuleSavedData data = GlobalFleeRuleSavedData.get(level);
		String prefix = (EntityType.getKey(victimType) == null ? "unknown" : EntityType.getKey(victimType).toString()) + "|";
		List<String> toRemove = new ArrayList<>();
		for (String key : data.rules.keySet()) {
			if (key.startsWith(prefix))
				toRemove.add(key);
		}
		for (String key : toRemove)
			data.removeRule(key);
		for (ServerLevel victimLevel : level.getServer().getAllLevels()) {
			for (Entity entity : victimLevel.getAllEntities()) {
				if (entity instanceof Mob victim && victim.isAlive() && victim.getType() == victimType) {
					Map<UUID, Task> tasks = ACTIVE.get(victimLevel);
					Task task = tasks == null ? null : tasks.get(victim.getUUID());
					if (task != null && task.mode == Mode.FLEE) {
						task.fleeThreats.removeIf(rule -> rule.allVictims);
						if (task.fleeThreats.isEmpty()) {
							tasks.remove(victim.getUUID());
							victim.getPersistentData().remove(FLEE_KEY);
							victim.getNavigation().stop();
							if (tasks.isEmpty())
								ACTIVE.remove(victimLevel);
						} else {
							persistFlee(victim, task);
						}
					}
				}
			}
		}
	}

	public static synchronized void clearFollow(ServerLevel level, Mob source) {
		if (level == null || source == null || source.isRemoved() || source.level() != level)
			return;
		removeTask(level, source, Mode.FOLLOW);
	}

	public static synchronized void clearAll(ServerLevel level, Mob source) {
		if (level == null || source == null || source.isRemoved() || source.level() != level)
			return;
		clearGlobalFleeRulesForVictimType(level, source.getType());
		Map<UUID, Task> tasks = ACTIVE.get(level);
		if (tasks != null) {
			tasks.remove(source.getUUID());
			if (tasks.isEmpty())
				ACTIVE.remove(level);
		}
		source.getPersistentData().remove(FLEE_KEY);
		source.getPersistentData().remove(FOLLOW_KEY);
		source.getNavigation().stop();
	}

	private static void removeTask(ServerLevel level, Mob source, Mode mode) {
		Map<UUID, Task> tasks = ACTIVE.get(level);
		boolean removed = false;
		if (tasks != null) {
			Task current = tasks.get(source.getUUID());
			if (current != null && current.mode == mode) {
				tasks.remove(source.getUUID());
				removed = true;
			}
			if (tasks.isEmpty())
				ACTIVE.remove(level);
		}
		if (mode == Mode.FLEE)
			source.getPersistentData().remove(FLEE_KEY);
		else
			source.getPersistentData().remove(FOLLOW_KEY);
		if (removed && !source.isRemoved())
			source.getNavigation().stop();
	}

	@SubscribeEvent
	public static synchronized void onEntityJoin(EntityJoinLevelEvent event) {
		if (!(event.getLevel() instanceof ServerLevel level) || !(event.getEntity() instanceof Mob source))
			return;
		CompoundTag persistent = source.getPersistentData();
		GlobalFleeRuleSavedData globalData = GlobalFleeRuleSavedData.get(level);
		Task fleeTask = new Task(source.getUUID(), Mode.FLEE);
		if (persistent.contains(FLEE_KEY)) {
			if (persistent.contains(FLEE_KEY, Tag.TAG_LIST)) {
				ListTag list = persistent.getList(FLEE_KEY, Tag.TAG_COMPOUND);
				for (int i = 0; i < list.size(); i++) {
					FleeThreat savedRule = readFleeThreat(list.getCompound(i));
					addRestoredFleeRule(level, source, globalData, fleeTask, savedRule);
				}
			} else if (persistent.contains(FLEE_KEY, Tag.TAG_COMPOUND)) {
				CompoundTag legacy = persistent.getCompound(FLEE_KEY);
				if (!legacy.isEmpty()) {
					FleeThreat savedRule = readFleeThreat(legacy);
					addRestoredFleeRule(level, source, globalData, fleeTask, savedRule);
				}
			}
		}
		for (GlobalFleeRule globalRule : globalData.rules.values()) {
			if (globalRule.victimType == source.getType()) {
				addFleeRuleIfMissing(fleeTask, copyFleeThreat(globalRule.threat));
			}
		}
		if (!fleeTask.fleeThreats.isEmpty()) {
			ACTIVE.computeIfAbsent(level, ignored -> new HashMap<>()).put(source.getUUID(), fleeTask);
			persistFlee(source, fleeTask);
			return;
		}
		persistent.remove(FLEE_KEY);
		if (persistent.contains(FOLLOW_KEY)) {
			CompoundTag data = persistent.getCompound(FOLLOW_KEY);
			UUID savedTarget = readUuid(data.getString("target"));
			if (savedTarget == null)
				return;
			Task task = new Task(source.getUUID(), Mode.FOLLOW);
			task.targetId = savedTarget;
			task.distance = clamp(data.getDouble("distance"), 0.0D, 128.0D);
			task.speed = clamp(data.getDouble("speed"), 0.1D, 4.0D);
			task.maxDistance = clamp(data.getDouble("maxDistance"), 0.0D, 512.0D);
			task.stopWhen = data.getString("stopWhen");
			task.overrideAI = data.getBoolean("overrideAI");
			task.attack = data.getBoolean("attack");
			task.lastSourceHealth = source.getHealth();
			ACTIVE.computeIfAbsent(level, ignored -> new HashMap<>()).put(source.getUUID(), task);
		}
	}

	private static void addRestoredFleeRule(ServerLevel level, Mob source, GlobalFleeRuleSavedData globalData, Task task, FleeThreat rule) {
		if (rule == null)
			return;
		if (rule.allVictims) {
			GlobalFleeRule globalRule = globalData.rules.get(makeGlobalRuleKey(source.getType(), rule.key));
			if (globalRule == null)
				return;
			rule = copyFleeThreat(globalRule.threat);
		}
		addFleeRuleIfMissing(task, rule);
	}

	private static void addFleeRuleIfMissing(Task task, FleeThreat rule) {
		for (FleeThreat existing : task.fleeThreats) {
			if (existing.key.equals(rule.key))
				return;
		}
		task.fleeThreats.add(rule);
	}

	@SubscribeEvent
	public static synchronized void onLevelTick(LevelTickEvent.Post event) {
		if (!(event.getLevel() instanceof ServerLevel level))
			return;
		Map<UUID, Task> tasks = ACTIVE.get(level);
		if (tasks == null || tasks.isEmpty())
			return;
		long gameTime = level.getGameTime();
		Iterator<Map.Entry<UUID, Task>> it = tasks.entrySet().iterator();
		while (it.hasNext()) {
			Task task = it.next().getValue();
			Entity sourceEntity = level.getEntity(task.sourceId);
			if (!(sourceEntity instanceof Mob source) || source.isRemoved() || !source.isAlive()) {
				it.remove();
				continue;
			}
			if (task.mode == Mode.FLEE) {
				Vec3 sourceCenter = source.position().add(0.0D, source.getBbHeight() * 0.5D, 0.0D);
				Vec3 combinedAway = Vec3.ZERO;
				double requestedDistance = 0.0D;
				double requestedSpeed = 0.0D;
				boolean threatened = false;
				for (FleeThreat rule : task.fleeThreats) {
					Entity target = rule.targetId == null ? null : level.getEntity(rule.targetId);
					Vec3 threatPos = findFleeThreatPosition(level, source, rule, target, gameTime);
					if (threatPos == null)
						continue;
					Vec3 away = sourceCenter.subtract(threatPos);
					double currentDistance = away.length();
					if (currentDistance >= rule.distance - 0.35D)
						continue;
					if (away.lengthSqr() < 1.0E-6D)
						away = new Vec3(1.0D, 0.0D, 0.0D);
					combinedAway = combinedAway.add(away.normalize().scale(1.0D / Math.max(currentDistance, 0.5D)));
					requestedDistance = Math.max(requestedDistance, rule.distance);
					requestedSpeed = Math.max(requestedSpeed, rule.speed);
					threatened = true;
				}
				if (!threatened) {
					source.getNavigation().stop();
					task.lastPathTarget = null;
					continue;
				}
				if (combinedAway.lengthSqr() < 1.0E-6D)
					combinedAway = new Vec3(1.0D, 0.0D, 0.0D);
				Vec3 destination = source.position().add(combinedAway.normalize().scale(requestedDistance));
				boolean movedThreat = task.lastPathTarget == null || task.lastPathTarget.distanceToSqr(destination) > 1.0D;
				BlockPos navigationTarget = source.getNavigation().getTargetPos();
				double navDx = navigationTarget == null ? Double.POSITIVE_INFINITY : navigationTarget.getX() + 0.5D - destination.x;
				double navDy = navigationTarget == null ? Double.POSITIVE_INFINITY : navigationTarget.getY() - destination.y;
				double navDz = navigationTarget == null ? Double.POSITIVE_INFINITY : navigationTarget.getZ() + 0.5D - destination.z;
				boolean navigationOverridden = navigationTarget != null && navDx * navDx + navDy * navDy + navDz * navDz > 4.0D;
				if (movedThreat || navigationOverridden || gameTime >= task.nextRepath) {
					source.getLookControl().setLookAt(destination.x, destination.y + source.getBbHeight() * 0.5D, destination.z);
					source.getNavigation().moveTo(destination.x, destination.y, destination.z, requestedSpeed);
					task.lastPathTarget = destination;
					task.nextRepath = gameTime + 10L;
				}
				continue;
			}
			Entity target = task.targetId == null ? null : level.getEntity(task.targetId);
			if (target == null) {
				source.getNavigation().stop();
				continue;
			}
			if (target.isRemoved() || !target.isAlive()) {
				source.getNavigation().stop();
				if (task.attack && source.getTarget() == target)
					source.setTarget(null);
				source.getPersistentData().remove(FOLLOW_KEY);
				it.remove();
				continue;
			}
			if (task.maxDistance > 0.0D && source.distanceToSqr(target) > task.maxDistance * task.maxDistance) {
				source.getNavigation().stop();
				task.lastPathTarget = null;
				continue;
			}
			boolean stop = false;
			if ("TARGET_DEAD".equals(task.stopWhen))
				stop = !target.isAlive();
			else if ("TARGET_HURT".equals(task.stopWhen) && target instanceof LivingEntity living) {
				double health = living.getHealth();
				stop = !Double.isNaN(task.lastTargetHealth) && health < task.lastTargetHealth - 1.0E-4D;
				task.lastTargetHealth = health;
			} else if ("SOURCE_HURT".equals(task.stopWhen)) {
				double health = source.getHealth();
				stop = !Double.isNaN(task.lastSourceHealth) && health < task.lastSourceHealth - 1.0E-4D;
				task.lastSourceHealth = health;
			} else {
				if (target instanceof LivingEntity living)
					task.lastTargetHealth = living.getHealth();
				task.lastSourceHealth = source.getHealth();
			}
			if ("SOURCE_LOW".equals(task.stopWhen))
				stop = source.getHealth() <= source.getMaxHealth() * 0.25F;
			else if ("TARGET_LOW".equals(task.stopWhen) && target instanceof LivingEntity living)
				stop = living.getHealth() <= living.getMaxHealth() * 0.25F;
			else if ("REACHED_DISTANCE".equals(task.stopWhen))
				stop = source.distanceToSqr(target) <= task.distance * task.distance;
			if (stop) {
				source.getNavigation().stop();
				if (task.attack && source.getTarget() == target)
					source.setTarget(null);
				source.getPersistentData().remove(FOLLOW_KEY);
				it.remove();
				continue;
			}
			if (task.attack && target instanceof LivingEntity living)
				source.setTarget(living);
			Vec3 awayFromTarget = source.position().subtract(target.position());
			if (awayFromTarget.lengthSqr() < 1.0E-6D)
				awayFromTarget = new Vec3(1.0D, 0.0D, 0.0D);
			Vec3 destination = target.position().add(awayFromTarget.normalize().scale(task.distance));
			boolean targetMoved = task.lastPathTarget == null || task.lastPathTarget.distanceToSqr(destination) > 4.0D;
			BlockPos navigationTarget = source.getNavigation().getTargetPos();
			double navDx = navigationTarget == null ? Double.POSITIVE_INFINITY : navigationTarget.getX() + 0.5D - destination.x;
			double navDy = navigationTarget == null ? Double.POSITIVE_INFINITY : navigationTarget.getY() - destination.y;
			double navDz = navigationTarget == null ? Double.POSITIVE_INFINITY : navigationTarget.getZ() + 0.5D - destination.z;
			boolean navigationOverridden = navigationTarget != null && navDx * navDx + navDy * navDy + navDz * navDz > 4.0D;
			boolean mayRepath = task.overrideAI ? (gameTime >= task.nextRepath || targetMoved || source.getNavigation().isDone() || navigationOverridden) : (source.getNavigation().isDone() || (targetMoved && gameTime >= task.nextRepath));
			if (source.distanceToSqr(target) > (task.distance + 0.35D) * (task.distance + 0.35D) && mayRepath) {
				source.getNavigation().moveTo(destination.x, destination.y, destination.z, task.speed);
				task.lastPathTarget = destination;
				task.nextRepath = gameTime + (task.overrideAI ? 5L : 10L);
			} else if (source.distanceToSqr(target) <= task.distance * task.distance) {
				source.getNavigation().stop();
			}
		}
		if (tasks.isEmpty())
			ACTIVE.remove(level);
	}
}