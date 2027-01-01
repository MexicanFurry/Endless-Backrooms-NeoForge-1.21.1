// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.client;

import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.client.Minecraft;

import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;
import java.util.Map;

import java.lang.ref.WeakReference;

@EventBusSubscriber(modid = "backrooms", value = Dist.CLIENT)
public final class EntityFacingClientState {
	private static final class State {
		WeakReference<Entity> entity = new WeakReference<>(null);
		int delay;
		float bodyPitch;
		float bodyYaw;
		float power = 1.0F;
		boolean backward;
		boolean initialized;
	}

	private static final Map<UUID, State> ACTIVE = new ConcurrentHashMap<>();

	private EntityFacingClientState() {
	}

	public static void apply(long most, long least, boolean active, int delay, float power, boolean backward) {
		UUID id = new UUID(most, least);
		if (!active) {
			ACTIVE.remove(id);
			return;
		}
		State state = ACTIVE.computeIfAbsent(id, ignored -> new State());
		state.delay = Math.max(0, Math.min(120, delay));
		state.power = Float.isFinite(power) ? Mth.clamp(power, 0.0F, 4.0F) : 1.0F;
		state.backward = backward;
	}

	public static boolean isActive(Entity entity) {
		return entity != null && ACTIVE.containsKey(entity.getUUID());
	}

	public static boolean isBackward(Entity entity) {
		if (entity == null)
			return false;
		State state = ACTIVE.get(entity.getUUID());
		return state != null && state.backward;
	}

	private static float getCurrentBodyYaw(Entity entity) {
		return entity instanceof LivingEntity living ? living.yBodyRot : entity.getYRot();
	}

	public static float getBodyPitch(Entity entity) {
		if (entity == null)
			return 0.0F;
		State state = ACTIVE.get(entity.getUUID());
		if (state == null)
			return entity.getXRot();
		state.entity = new WeakReference<>(entity);
		if (!state.initialized) {
			state.bodyPitch = entity.getXRot();
			state.bodyYaw = getCurrentBodyYaw(entity);
			state.initialized = true;
		}
		return state.bodyPitch;
	}

	public static float getBodyYaw(Entity entity) {
		if (entity == null)
			return 0.0F;
		State state = ACTIVE.get(entity.getUUID());
		if (state == null)
			return getCurrentBodyYaw(entity);
		state.entity = new WeakReference<>(entity);
		if (!state.initialized) {
			state.bodyPitch = entity.getXRot();
			state.bodyYaw = getCurrentBodyYaw(entity);
			state.initialized = true;
		}
		return state.bodyYaw;
	}

	@SubscribeEvent
	public static void onTick(ClientTickEvent.Post event) {
		if (Minecraft.getInstance().level == null) {
			ACTIVE.clear();
			return;
		}
		ACTIVE.entrySet().removeIf(entry -> {
			State state = entry.getValue();
			Entity entity = state.entity.get();
			if (entity == null || entity.isRemoved())
				return false;
			if (!(entity instanceof LivingEntity living))
				return false;
			float step = state.delay <= 0 ? 180.0F : Mth.clamp(180.0F / state.delay, 2.0F, 36.0F);
			float targetYaw = living.getYHeadRot() + (state.backward ? 180.0F : 0.0F);
			state.bodyYaw = Mth.approachDegrees(state.bodyYaw, Mth.wrapDegrees(targetYaw), step);
			float poweredPitch = Mth.clamp(living.getXRot() * state.power, -90.0F, 90.0F);
			state.bodyPitch = Mth.approachDegrees(state.bodyPitch, poweredPitch, step);
			return false;
		});
	}

	@SubscribeEvent
	public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
		ACTIVE.clear();
	}
}