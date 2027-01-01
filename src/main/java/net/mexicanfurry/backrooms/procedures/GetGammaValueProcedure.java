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

public class GetGammaValueProcedure {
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
				_player.displayClientMessage(Component.literal(("γ = " + entity.getData(BackroomsModVariables.PLAYER_VARIABLES).PercentageMeterGammaValueX)), false);
			if (getEntityGameType(entity) == GameType.SURVIVAL) {
				if (world instanceof ServerLevel _level) {
					new ItemStack(BackroomsModItems.PERCENTAGE_METER.get()).hurtAndBreak(1, _level, null, _stkprov -> {
					});
				}
			}
		});
		if (X > 0) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterGammaValueX = (Math.E - Math.pow(1 + 1 / X, X)) / 9;
				_vars.markSyncDirty();
			}
		} else if (X < -0.01) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterGammaValueX = ((Math.pow(Math.E, X + BackroomsModVariables.MapVariables.get(world).PercentageMeterXiValue)
						- 8 * BackroomsModVariables.MapVariables.get(world).PercentageMeterXiValue * Math.log(Math.abs(X + BackroomsModVariables.MapVariables.get(world).PercentageMeterXiValue))) / (1000 * Math.PI * X))
						* entity.getData(BackroomsModVariables.PLAYER_VARIABLES).PercentageMeterBetaValueX * (1 / (BackroomsModVariables.MapVariables.get(world).PercentageMeterXiValue - 1));
				_vars.markSyncDirty();
			}
		} else if (X == 0) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterGammaValueX = 0.2;
				_vars.markSyncDirty();
			}
		}
		if ((entity.level().dimension()) == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0"))) {
			X = 0;
		} else if ((entity.level().dimension()) == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0")) && new Vec3((entity.getX()), (entity.getY()), (entity.getZ())).distanceTo(new Vec3(58, 0, 58)) < 8) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = 0.201;
				_vars.markSyncDirty();
			}
		} else if (world.getBiome(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).is(ResourceLocation.parse("backrooms:level_0_red_rooms"))) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = 0.202;
				_vars.markSyncDirty();
			}
		} else if (world.getBiome(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).is(ResourceLocation.parse("backrooms:level_0_the_office"))) {
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.PercentageMeterBetaValueX = 0.203;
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
				_vars.PercentageMeterGammaValueX = (0.9 + 0.6) * ((LevelTime * LevelHeight) / (LevelTime * LevelHeight + LevelSpeed * LevelLenght));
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