package net.mexicanfurry.backrooms.world;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos;

import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;
import java.util.Set;
import java.util.List;
import java.util.HashSet;
import java.util.ArrayList;

@EventBusSubscriber
public class TeleportBlockHandler {
	public record PortalKey(ResourceKey<Level> dimension, BlockPos pos) {
	}

	public record TeleportData(PortalKey key, ResourceKey<Level> targetDimension, double targetX, double targetY, double targetZ, SoundEvent sound, ParticleOptions particle, int requiredTicks, int triggerOffsetY, String entityFilter) {
	}

	private record ChargeKey(UUID entityId, PortalKey portalKey) {
	}

	private static final ConcurrentHashMap<ChargeKey, Integer> ENTITY_CHARGING = new ConcurrentHashMap<>();

	public static void registerPortal(ServerLevel level, ResourceKey<Level> currentDim, BlockPos pos, ResourceKey<Level> targetDim, double tx, double ty, double tz, SoundEvent sound, ParticleOptions particle, int ticks, int offsetY,
			String entityFilter) {
		if (pos == null || currentDim == null || targetDim == null || level == null)
			return;
		PortalKey key = new PortalKey(currentDim, pos.immutable());
		PortalSavedData saveData = PortalSavedData.get(level);
		String filter = normalizeFilter(entityFilter);
		saveData.getPortals().put(key, new TeleportData(key, targetDim, tx, ty, tz, sound, particle, Math.max(1, ticks), offsetY, filter));
		ENTITY_CHARGING.keySet().removeIf(charge -> charge.portalKey().equals(key));
		saveData.setDirty();
	}

	public static void unregisterPortal(ServerLevel level, ResourceKey<Level> currentDim, BlockPos pos) {
		if (pos == null || currentDim == null || level == null)
			return;
		PortalKey key = new PortalKey(currentDim, pos.immutable());
		PortalSavedData saveData = PortalSavedData.get(level);
		if (saveData.getPortals().remove(key) != null) {
			ENTITY_CHARGING.keySet().removeIf(charge -> charge.portalKey().equals(key));
			saveData.setDirty();
		}
	}

	public static synchronized void cancelAll(ServerLevel level) {
		if (level == null)
			return;
		PortalSavedData saved = PortalSavedData.get(level);
		saved.getPortals().clear();
		ENTITY_CHARGING.clear();
	}

	private static String normalizeFilter(String filter) {
		if (filter == null)
			return "ALL";
		return switch (filter.trim().toUpperCase(java.util.Locale.ROOT)) {
			case "PLAYERS", "MOBS", "HOSTILE", "PASSIVE" -> filter.trim().toUpperCase(java.util.Locale.ROOT);
			default -> "ALL";
		};
	}

	private static boolean matchesEntityFilter(Entity entity, String filter) {
		return switch (normalizeFilter(filter)) {
			case "PLAYERS" -> entity instanceof ServerPlayer;
			case "MOBS" -> entity instanceof Mob;
			case "HOSTILE" -> entity instanceof Mob && entity instanceof Enemy;
			case "PASSIVE" -> entity instanceof Mob && !(entity instanceof Enemy);
			default -> true;
		};
	}

	private static void playPrivateSound(ServerPlayer player, SoundEvent sound, SoundSource source, double x, double y, double z) {
		if (sound == null || player == null)
			return;
		player.connection.send(new ClientboundSoundPacket(Holder.direct(sound), source, x, y, z, 1.0f, 1.0f, player.getRandom().nextLong()));
	}

	private static void playEntitySound(ServerLevel level, Entity entity, SoundEvent sound, SoundSource source) {
		if (sound == null || entity == null)
			return;
		if (entity instanceof ServerPlayer player) {
			playPrivateSound(player, sound, source, entity.getX(), entity.getY(), entity.getZ());
		} else {
			level.playSound(null, entity.getX(), entity.getY(), entity.getZ(), sound, source, 1.0f, 1.0f);
		}
	}

	private static boolean teleportEntity(Entity entity, ServerLevel sourceLevel, ServerLevel targetLevel, TeleportData portal) {
		boolean changingDimension = !sourceLevel.dimension().equals(targetLevel.dimension());
		ServerPlayer player = entity instanceof ServerPlayer serverPlayer ? serverPlayer : null;
		if (player != null && changingDimension) {
			player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
		}
		boolean teleported = entity.teleportTo(targetLevel, portal.targetX(), portal.targetY(), portal.targetZ(), Set.of(), entity.getYRot(), entity.getXRot());
		if (!teleported)
			return false;
		if (player != null && changingDimension) {
			player.connection.send(new ClientboundPlayerAbilitiesPacket(player.getAbilities()));
			for (MobEffectInstance effect : player.getActiveEffects()) {
				player.connection.send(new ClientboundUpdateMobEffectPacket(player.getId(), effect, false));
			}
			player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
		}
		SoundEvent arrivalSound = portal.sound() != null ? portal.sound() : SoundEvents.ENDERMAN_TELEPORT;
		playEntitySound(targetLevel, entity, arrivalSound, SoundSource.PLAYERS);
		return true;
	}

	@SubscribeEvent
	public static void onLevelTick(LevelTickEvent.Post event) {
		if (!(event.getLevel() instanceof ServerLevel level))
			return;
		ResourceKey<Level> currentDimension = level.dimension();
		PortalSavedData saveData = PortalSavedData.get(level);
		ConcurrentHashMap<PortalKey, TeleportData> activePortals = saveData.getPortals();
		if (activePortals.isEmpty()) {
			ENTITY_CHARGING.keySet().removeIf(charge -> charge.portalKey().dimension().equals(currentDimension));
			return;
		}
		List<PortalKey> toRemovePortals = new ArrayList<>();
		for (PortalKey portalKey : activePortals.keySet()) {
			if (portalKey.dimension().equals(currentDimension)) {
				BlockPos portalPos = portalKey.pos();
				if (level.isLoaded(portalPos) && level.getBlockState(portalPos).isAir()) {
					toRemovePortals.add(portalKey);
				}
			}
		}
		if (!toRemovePortals.isEmpty()) {
			for (PortalKey key : toRemovePortals) {
				activePortals.remove(key);
				ENTITY_CHARGING.keySet().removeIf(charge -> charge.portalKey().equals(key));
			}
			saveData.setDirty();
		}
		List<TeleportData> levelPortals = new ArrayList<>();
		for (TeleportData data : activePortals.values()) {
			if (data.key().dimension().equals(currentDimension))
				levelPortals.add(data);
		}
		if (levelPortals.isEmpty()) {
			ENTITY_CHARGING.keySet().removeIf(charge -> charge.portalKey().dimension().equals(currentDimension));
			return;
		}
		Set<ChargeKey> activeChargesThisTick = new HashSet<>();
		Set<UUID> teleportedThisTick = new HashSet<>();
		for (TeleportData portal : levelPortals) {
			BlockPos portalPos = portal.key().pos();
			double centerX = portalPos.getX() + 0.5D;
			double centerY = portalPos.getY() + portal.triggerOffsetY();
			double centerZ = portalPos.getZ() + 0.5D;
			AABB triggerBox = new AABB(centerX - 1.25D, centerY - 0.8D, centerZ - 1.25D, centerX + 1.25D, centerY + 2.0D, centerZ + 1.25D);
			List<Entity> candidates = level.getEntities((Entity) null, triggerBox, entity -> !entity.isRemoved() && !teleportedThisTick.contains(entity.getUUID()) && matchesEntityFilter(entity, portal.entityFilter()));
			for (Entity entity : candidates) {
				if (entity.isRemoved() || entity.level() != level || teleportedThisTick.contains(entity.getUUID()))
					continue;
				double dx = entity.getX() - centerX;
				double dy = entity.getY() - centerY;
				double dz = entity.getZ() - centerZ;
				boolean inside = Math.abs(dx) <= 1.25D && Math.abs(dz) <= 1.25D && dy >= -0.8D && dy <= 2.0D;
				if (!inside)
					continue;
				ChargeKey chargeKey = new ChargeKey(entity.getUUID(), portal.key());
				activeChargesThisTick.add(chargeKey);
				int currentTicks = ENTITY_CHARGING.merge(chargeKey, 1, Integer::sum);
				int requiredTicks = Math.max(1, portal.requiredTicks());
				float progress = Math.min(1.0F, (float) currentTicks / (float) requiredTicks);
				ParticleOptions particle = portal.particle() != null ? portal.particle() : ParticleTypes.PORTAL;
				int particleCount = 8 + (int) (progress * 16.0F);
				double radius = 1.2D * (1.0D - progress);
				for (int i = 0; i < particleCount; i++) {
					double angle = level.getRandom().nextDouble() * Math.PI * 2.0D;
					double spawnX = entity.getX() + Math.cos(angle) * radius;
					double spawnY = entity.getY() + 0.2D + level.getRandom().nextDouble() * Math.max(0.5D, entity.getBbHeight());
					double spawnZ = entity.getZ() + Math.sin(angle) * radius;
					double vx = (entity.getX() - spawnX) * 0.3D;
					double vy = (entity.getY() + entity.getBbHeight() * 0.5D - spawnY) * 0.3D;
					double vz = (entity.getZ() - spawnZ) * 0.3D;
					level.sendParticles(particle, spawnX, spawnY, spawnZ, 0, vx, vy, vz, 0.5D);
				}
				SoundEvent chargeSound = portal.sound() != null ? portal.sound() : SoundEvents.PORTAL_TRIGGER;
				if (currentTicks == 1)
					playEntitySound(level, entity, chargeSound, SoundSource.BLOCKS);
				if (currentTicks >= requiredTicks) {
					ServerLevel targetLevel = level.getServer().getLevel(portal.targetDimension());
					if (targetLevel != null && teleportEntity(entity, level, targetLevel, portal)) {
						ENTITY_CHARGING.remove(chargeKey);
						teleportedThisTick.add(entity.getUUID());
					}
				}
			}
		}
		ENTITY_CHARGING.keySet().removeIf(charge -> charge.portalKey().dimension().equals(currentDimension) && !activeChargesThisTick.contains(charge));
	}
}