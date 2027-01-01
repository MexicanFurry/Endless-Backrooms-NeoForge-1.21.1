package net.mexicanfurry.backrooms.procedures;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mexicanfurry.backrooms.init.BackroomsModItems;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DeuclidatorHitEntityProcedure {
	private static class BckEvent extends Event implements ICancellableEvent {
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent setupEvent) {
		fr.bck_inc.bck.api.event.BCKGameEvents.ENTITY_ATTACK.control(context -> {
			BckEvent event = new BckEvent();
			execute(event, context.target().level(), context.target(), context.player());
			if (event.isCanceled())
				context.cancel();
		});
	}

	public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
		execute(null, world, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == BackroomsModItems.DEUCLIDATOR.get()) {
			if (getEntityGameType(entity) == GameType.SURVIVAL) {
				if (world instanceof ServerLevel _level) {
					new ItemStack(BackroomsModItems.DEUCLIDATOR.get()).hurtAndBreak(1, _level, null, _stkprov -> {
					});
				}
				if (Math.random() < 0.25) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 600, 1));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 600, 1));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600, 1));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 600, 1));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 600, 1));
				}
			}
			if (entity instanceof net.minecraft.world.entity.Entity _targetEnt && sourceentity instanceof net.minecraft.world.entity.Entity _sourceEnt) {
				double _power = 5;
				net.minecraft.world.phys.Vec3 _pushDir = _sourceEnt.getLookAngle().normalize();
				net.minecraft.world.phys.Vec3 _motion = _pushDir.scale(_power);
				_targetEnt.setDeltaMovement(_motion);
				_targetEnt.hurtMarked = true;
				if (_targetEnt instanceof net.minecraft.server.level.ServerPlayer _player) {
					_player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket(_targetEnt));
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