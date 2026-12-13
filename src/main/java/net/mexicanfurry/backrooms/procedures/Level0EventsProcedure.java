package net.mexicanfurry.backrooms.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mexicanfurry.backrooms.network.BackroomsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class Level0EventsProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (BackroomsModVariables.WorldVariables.get(world).Level0Events == true && getEntityGameType(entity) == GameType.SURVIVAL) {
			if (BackroomsModVariables.WorldVariables.get(world).Level0EventsTimer == 0 && BackroomsModVariables.WorldVariables.get(world).Level0EventBlackout == false
					&& BackroomsModVariables.WorldVariables.get(world).Level0EventFlickeringLights == false) {
				BackroomsModVariables.WorldVariables.get(world).Level0EventsTimer = 6000;
				BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
				if (Math.random() < 0.25) {
					BackroomsModVariables.WorldVariables.get(world).Level0EventBlackout = true;
					BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
				} else if (Math.random() < 0.25) {
					BackroomsModVariables.WorldVariables.get(world).Level0EventFlickeringLights = true;
					BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
				}
			} else {
				BackroomsModVariables.WorldVariables.get(world).Level0EventsTimer = BackroomsModVariables.WorldVariables.get(world).Level0EventsTimer - 1;
				BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
			}
			if (BackroomsModVariables.WorldVariables.get(world).Level0EventBlackout == true) {
				if (BackroomsModVariables.WorldVariables.get(world).Level0EventBlackoutTimer == 0) {
					BackroomsModVariables.WorldVariables.get(world).Level0EventBlackoutTimer = Mth.nextInt(RandomSource.create(), 1200, 6000);
					BackroomsModVariables.WorldVariables.get(world).Level0EventBlackout = false;
					BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
				} else {
					BackroomsModVariables.WorldVariables.get(world).Level0EventBlackoutTimer = BackroomsModVariables.WorldVariables.get(world).Level0EventBlackoutTimer - 1;
					BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
				}
			}
			if (BackroomsModVariables.WorldVariables.get(world).Level0EventFlickeringLights == true) {
				if (BackroomsModVariables.WorldVariables.get(world).Level0EventFlickeringLightsTimer == 0) {
					BackroomsModVariables.WorldVariables.get(world).Level0EventFlickeringLightsTimer = Mth.nextInt(RandomSource.create(), 600, 1200);
					BackroomsModVariables.WorldVariables.get(world).Level0EventFlickeringLights = false;
					BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
				} else {
					BackroomsModVariables.WorldVariables.get(world).Level0EventFlickeringLightsTimer = BackroomsModVariables.WorldVariables.get(world).Level0EventFlickeringLightsTimer - 1;
					BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
				}
			}
		}
	}

	private static GameType getEntityGameType(Entity entity) {
		if (entity instanceof ServerPlayer serverPlayer) {
			return serverPlayer.gameMode.getGameModeForPlayer();
		} else if (entity instanceof Player player && player.level().isClientSide()) {
			PlayerInfo playerInfo = Minecraft.getInstance().getConnection().getPlayerInfo(player.getGameProfile().getId());
			if (playerInfo != null)
				return playerInfo.getGameMode();
		}
		return null;
	}
}