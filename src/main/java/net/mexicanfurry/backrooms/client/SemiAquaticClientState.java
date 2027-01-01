// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.client;

import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.Minecraft;

import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;
import java.util.Set;

@EventBusSubscriber(modid = "backrooms", value = Dist.CLIENT)
public final class SemiAquaticClientState {
	private static final Set<UUID> ACTIVE = ConcurrentHashMap.newKeySet();
	private static final Set<UUID> TILTING = ConcurrentHashMap.newKeySet();

	private SemiAquaticClientState() {
	}

	public static void apply(long uuidMost, long uuidLeast, boolean active, boolean tilt) {
		UUID id = new UUID(uuidMost, uuidLeast);
		if (active)
			ACTIVE.add(id);
		else
			ACTIVE.remove(id);
		if (active && tilt)
			TILTING.add(id);
		else
			TILTING.remove(id);
	}

	public static boolean isActive(Entity entity) {
		return entity != null && ACTIVE.contains(entity.getUUID());
	}

	public static boolean isTiltEnabled(Entity entity) {
		return entity != null && TILTING.contains(entity.getUUID());
	}

	public static float getBodyYaw(Entity entity) {
		return entity instanceof LivingEntity living ? living.getYHeadRot() : (entity == null ? 0.0F : entity.getYRot());
	}

	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post event) {
		if (Minecraft.getInstance().level == null) {
			ACTIVE.clear();
			TILTING.clear();
		}
	}

	@SubscribeEvent
	public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
		ACTIVE.clear();
		TILTING.clear();
	}
}