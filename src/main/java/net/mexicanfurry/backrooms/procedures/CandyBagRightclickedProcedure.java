package net.mexicanfurry.backrooms.procedures;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mexicanfurry.backrooms.init.BackroomsModItems;

public class CandyBagRightclickedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (getEntityGameType(entity) == GameType.SURVIVAL) {
			if (entity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(BackroomsModItems.CANDY_BAG.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
			}
		}
		if (entity instanceof Player _player) {
			ItemStack _setstack = new ItemStack(BackroomsModItems.SILVER_TONGUES.get()).copy();
			_setstack.setCount(Mth.nextInt(RandomSource.create(), 0, 5));
			ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
		}
		if (entity instanceof Player _player) {
			ItemStack _setstack = new ItemStack(BackroomsModItems.BITING_BULLETS.get()).copy();
			_setstack.setCount(Mth.nextInt(RandomSource.create(), 0, 5));
			ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
		}
		if (entity instanceof Player _player) {
			ItemStack _setstack = new ItemStack(BackroomsModItems.CANDY_GUNS.get()).copy();
			_setstack.setCount(Mth.nextInt(RandomSource.create(), 0, 5));
			ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
		}
		if (entity instanceof Player _player) {
			ItemStack _setstack = new ItemStack(BackroomsModItems.FLAT_STANLEYS.get()).copy();
			_setstack.setCount(Mth.nextInt(RandomSource.create(), 0, 5));
			ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
		}
		if (entity instanceof Player _player) {
			ItemStack _setstack = new ItemStack(BackroomsModItems.HAZARDOUS_WASTE.get()).copy();
			_setstack.setCount(Mth.nextInt(RandomSource.create(), 0, 5));
			ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
		}
		if (entity instanceof Player _player) {
			ItemStack _setstack = new ItemStack(BackroomsModItems.BRAINIACS.get()).copy();
			_setstack.setCount(Mth.nextInt(RandomSource.create(), 0, 5));
			ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
		}
		if (entity instanceof Player _player) {
			ItemStack _setstack = new ItemStack(BackroomsModItems.ALMOND_MINTS.get()).copy();
			_setstack.setCount(Mth.nextInt(RandomSource.create(), 5, 10));
			ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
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