// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.ai;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.nbt.CompoundTag;

import java.util.WeakHashMap;
import java.util.UUID;
import java.util.Map;
import java.util.Iterator;
import java.util.HashMap;

@EventBusSubscriber(modid = "backrooms")
public final class EntityFacingManager {
	private static final String DATA_KEY = "backrooms:advanced_procedures_facing";
	private static final Map<ServerLevel, Map<UUID, Task>> ACTIVE = new WeakHashMap<>();

	private static final class Task {
		final UUID id;
		final String mode;
		final int delay;
		final float power;

		Task(UUID id, String mode, int delay, float power) {
			this.id = id;
			this.mode = mode;
			this.delay = delay;
			this.power = power;
		}
	}

	private EntityFacingManager() {
	}

	public static synchronized void configure(ServerLevel level, LivingEntity entity, String mode, int delay, float power, boolean active) {
		if (level == null || entity == null || entity.isRemoved() || entity.level() != level || level.isClientSide())
			return;
		if (!active) {
			Map<UUID, Task> tasks = ACTIVE.get(level);
			boolean wasActive = tasks != null && tasks.containsKey(entity.getUUID());
			if (tasks != null) {
				tasks.remove(entity.getUUID());
				if (tasks.isEmpty())
					ACTIVE.remove(level);
			}
			wasActive |= entity.getPersistentData().getCompound(DATA_KEY).contains("mode");
			entity.getPersistentData().remove(DATA_KEY);
			entity.yBodyRotO = entity.yBodyRot;
			entity.yBodyRot = entity.getYRot();
			if (wasActive)
				net.mexicanfurry.backrooms.network.EntityFacingNetwork.sendToTracking(entity, false, 0, 1.0F, false);
			return;
		}
		String safeMode = "HEAD_BACKWARD".equals(mode) ? "HEAD_BACKWARD" : "HEAD_FIRST";
		int safeDelay = Mth.clamp(delay, 0, 120);
		float safePower = Float.isFinite(power) ? Mth.clamp(power, 0.0F, 4.0F) : 1.0F;
		Map<UUID, Task> tasks = ACTIVE.computeIfAbsent(level, ignored -> new HashMap<>());
		Task previous = tasks.get(entity.getUUID());
		boolean changed = previous == null || !previous.mode.equals(safeMode) || previous.delay != safeDelay || Math.abs(previous.power - safePower) > 1.0E-4F;
		if (changed)
			tasks.put(entity.getUUID(), new Task(entity.getUUID(), safeMode, safeDelay, safePower));
		CompoundTag data = new CompoundTag();
		data.putString("mode", safeMode);
		data.putInt("delay", safeDelay);
		data.putFloat("power", safePower);
		entity.getPersistentData().put(DATA_KEY, data);
		if (changed)
			net.mexicanfurry.backrooms.network.EntityFacingNetwork.sendToTracking(entity, true, safeDelay, safePower, "HEAD_BACKWARD".equals(safeMode));
	}

	@SubscribeEvent
	public static void onStartTracking(PlayerEvent.StartTracking event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player && event.getTarget() instanceof LivingEntity entity) {
			CompoundTag data = entity.getPersistentData().getCompound(DATA_KEY);
			boolean active = data.contains("mode");
			net.mexicanfurry.backrooms.network.EntityFacingNetwork.sendToPlayer(player, entity, active, data.getInt("delay"), data.getFloat("power"), "HEAD_BACKWARD".equals(data.getString("mode")));
		}
	}

	@SubscribeEvent
	public static void onStopTracking(PlayerEvent.StopTracking event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player && event.getTarget() instanceof LivingEntity entity) {
			net.mexicanfurry.backrooms.network.EntityFacingNetwork.sendToPlayer(player, entity, false, 0, 1.0F, false);
		}
	}

	@SubscribeEvent
	public static synchronized void onEntityJoin(EntityJoinLevelEvent event) {
		if (!(event.getLevel() instanceof ServerLevel level) || !(event.getEntity() instanceof LivingEntity entity))
			return;
		CompoundTag data = entity.getPersistentData().getCompound(DATA_KEY);
		if (!data.contains("mode"))
			return;
		String mode = "HEAD_BACKWARD".equals(data.getString("mode")) ? "HEAD_BACKWARD" : "HEAD_FIRST";
		int delay = Mth.clamp(data.getInt("delay"), 0, 120);
		float power = Mth.clamp(data.getFloat("power"), 0.0F, 4.0F);
		ACTIVE.computeIfAbsent(level, ignored -> new HashMap<>()).put(entity.getUUID(), new Task(entity.getUUID(), mode, delay, power));
		net.mexicanfurry.backrooms.network.EntityFacingNetwork.sendToTracking(entity, true, delay, power, "HEAD_BACKWARD".equals(mode));
	}

	@SubscribeEvent
	public static synchronized void onLevelTick(LevelTickEvent.Post event) {
		if (!(event.getLevel() instanceof ServerLevel level))
			return;
		Map<UUID, Task> tasks = ACTIVE.get(level);
		if (tasks == null || tasks.isEmpty())
			return;
		Iterator<Map.Entry<UUID, Task>> iterator = tasks.entrySet().iterator();
		while (iterator.hasNext()) {
			Task task = iterator.next().getValue();
			Entity raw = level.getEntity(task.id);
			if (!(raw instanceof LivingEntity entity) || entity.isRemoved() || !entity.isAlive()) {
				iterator.remove();
				continue;
			}
			float targetBodyYaw = entity.getYHeadRot();
			if ("HEAD_BACKWARD".equals(task.mode))
				targetBodyYaw += 180.0F;
			targetBodyYaw = Mth.wrapDegrees(targetBodyYaw);
			float maxStep = task.delay <= 0 ? 180.0F : Mth.clamp(180.0F / task.delay, 2.0F, 36.0F);
			float currentBodyYaw = entity.yBodyRot;
			float nextBodyYaw = Mth.approachDegrees(currentBodyYaw, targetBodyYaw, maxStep);
			entity.yBodyRotO = currentBodyYaw;
			entity.yBodyRot = nextBodyYaw;
		}
		if (tasks.isEmpty())
			ACTIVE.remove(level);
	}
}