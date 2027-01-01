package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mexicanfurry.backrooms.network.BackroomsModVariables;
import net.mexicanfurry.backrooms.init.BackroomsModItems;
import net.mexicanfurry.backrooms.BackroomsMod;

public class GetBetaValueProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double X = 0;
		double LevelHeight = 0;
		double LevelLenght = 0;
		double LevelTime = 0;
		double LevelSpeed = 0;
		BackroomsMod.queueServerWork(1, () -> {
			if (entity instanceof Player _player)
				_player.closeContainer();
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal(("β = " + entity.getData(BackroomsModVariables.PLAYER_VARIABLES).PercentageMeterBetaValueX)), false);
			if (getEntityGameType(entity) == GameType.SURVIVAL) {
				if (world instanceof ServerLevel _level) {
					new ItemStack(BackroomsModItems.PERCENTAGE_METER.get()).hurtAndBreak(1, _level, null, _stkprov -> {
					});
				}
			}
		});
		if (X != 0 && X != -0.01) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = 1 / (1000 * Math.pow(X, 2));
				_vars.markSyncDirty();
			}
		} else if (X == 0) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = 0.01;
				_vars.markSyncDirty();
			}
		}
		if ((entity.level().dimension()) == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0"))) {
			X = 0;
			LevelHeight = 302;
			LevelLenght = 39420704;
			LevelTime = Math.pow(LevelHeight, 2) / (LevelSpeed * LevelLenght);
			LevelSpeed = Math.PI * (LevelHeight / LevelLenght) * (world.getServer() != null ? world.getServer().tickRateManager().tickrate() : ((Level) world).tickRateManager().tickrate());
		} else if ((entity.level().dimension()) == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0")) && new Vec3((entity.getX()), (entity.getY()), (entity.getZ())).distanceTo(new Vec3(58, 0, 58)) < 8) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = 0.0101;
				_vars.markSyncDirty();
			}
		} else if (world.getBiome(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).is(ResourceLocation.parse("backrooms:level_0_red_rooms"))) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = 0.0102;
				_vars.markSyncDirty();
			}
		} else if (world.getBiome(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).is(ResourceLocation.parse("backrooms:level_0_the_office"))) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = 0.0103;
				_vars.markSyncDirty();
			}
		}
		if ((entity.level().dimension()) == Level.OVERWORLD || (entity.level().dimension()) == Level.NETHER || (entity.level().dimension()) == Level.END) {
			LevelHeight = 384;
			LevelLenght = 60000000;
			LevelTime = 24000;
			LevelSpeed = 8760000;
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = (0.1 + 0.9) * ((LevelSpeed * LevelLenght) / (LevelSpeed * LevelLenght + LevelHeight * LevelTime));
				_vars.markSyncDirty();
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