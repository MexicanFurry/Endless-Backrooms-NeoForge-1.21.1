package net.mexicanfurry.backrooms.procedures;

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

public class DeuclidatorRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (getEntityGameType(entity) == GameType.SURVIVAL) {
			if (world instanceof ServerLevel _level) {
				itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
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
		if (entity.isShiftKeyDown()) {
			{
				double _x = x;
				double _y = y;
				double _z = z;
				double _radius = 15;
				double _power = 3;
				net.minecraft.world.phys.Vec3 _centerPos = new net.minecraft.world.phys.Vec3(_x, _y, _z);
				net.minecraft.world.phys.AABB _area = new net.minecraft.world.phys.AABB(_centerPos, _centerPos).inflate(_radius);
				for (net.minecraft.world.entity.Entity _ent : world.getEntitiesOfClass(net.minecraft.world.entity.Entity.class, _area)) {
					if (_ent.position().distanceToSqr(_centerPos) <= _radius * _radius) {
						net.minecraft.world.phys.Vec3 _vec = _centerPos.subtract(_ent.position());
						if (_vec.lengthSqr() > 1.0E-4D) {
							net.minecraft.world.phys.Vec3 _motion = _vec.normalize().scale(_power);
							_ent.setDeltaMovement(_motion);
							_ent.hurtMarked = true;
							if (_ent instanceof net.minecraft.server.level.ServerPlayer _player) {
								_player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket(_ent));
							}
						}
					}
				}
			}
		} else {
			{
				double _x = x;
				double _y = y;
				double _z = z;
				double _radius = 15;
				double _power = 3;
				net.minecraft.world.phys.Vec3 _centerPos = new net.minecraft.world.phys.Vec3(_x, _y, _z);
				net.minecraft.world.phys.AABB _area = new net.minecraft.world.phys.AABB(_centerPos, _centerPos).inflate(_radius);
				for (net.minecraft.world.entity.Entity _ent : world.getEntitiesOfClass(net.minecraft.world.entity.Entity.class, _area)) {
					if (_ent.position().distanceToSqr(_centerPos) <= _radius * _radius) {
						net.minecraft.world.phys.Vec3 _vec = _ent.position().subtract(_centerPos);
						if (_vec.lengthSqr() > 1.0E-4D) {
							net.minecraft.world.phys.Vec3 _motion = _vec.normalize().scale(_power);
							_ent.setDeltaMovement(_motion);
							_ent.hurtMarked = true;
							if (_ent instanceof net.minecraft.server.level.ServerPlayer _player) {
								_player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket(_ent));
							}
						}
					}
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