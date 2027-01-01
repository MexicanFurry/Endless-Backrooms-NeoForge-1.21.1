package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.level.block.Blocks;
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
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mexicanfurry.backrooms.BackroomsMod;

public class DeuclidatorRightclickedOnBlockProcedure {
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
			if (world instanceof net.minecraft.server.level.ServerLevel _level) {
				net.minecraft.core.BlockPos _pos = net.minecraft.core.BlockPos.containing(((Number) x).doubleValue(), ((Number) y).doubleValue(), ((Number) z).doubleValue());
				double _dmg = 10;
				boolean _drop = true;
				int _rec = (int) 5;
				net.mexicanfurry.backrooms.world.BlockDamageHandler.applyDamage(_level, _pos, _dmg, _rec, _drop);
			}
		} else if (entity.isSprinting()) {
			if (world instanceof net.minecraft.server.level.ServerLevel _level) {
				Object _rawX = (double) x;
				Object _rawY = (double) y;
				Object _rawZ = (double) z;
				double _cx = net.minecraft.util.Mth.floor(_rawX instanceof Number _n ? _n.doubleValue() : Double.parseDouble(String.valueOf(_rawX)));
				double _cy = net.minecraft.util.Mth.floor(_rawY instanceof Number _n ? _n.doubleValue() : Double.parseDouble(String.valueOf(_rawY)));
				double _cz = net.minecraft.util.Mth.floor(_rawZ instanceof Number _n ? _n.doubleValue() : Double.parseDouble(String.valueOf(_rawZ)));
				int _r = (int) 3;
				double _p = 1;
				boolean _grav = true;
				net.minecraft.core.BlockPos _center = net.minecraft.core.BlockPos.containing(_cx, _cy, _cz);
				for (int _dx = -_r; _dx <= _r; _dx++) {
					for (int _dy = -_r; _dy <= _r; _dy++) {
						for (int _dz = -_r; _dz <= _r; _dz++) {
							if (_dx * _dx + _dy * _dy + _dz * _dz <= _r * _r) {
								net.minecraft.core.BlockPos _pos = _center.offset(_dx, _dy, _dz);
								net.minecraft.world.level.block.state.BlockState _state = _level.getBlockState(_pos);
								if (!_state.isAir() && _state.getDestroySpeed(_level, _pos) >= 0) {
									double _vx = _pos.getX() + 0.5d - _cx;
									double _vy = _pos.getY() + 0.5d - _cy;
									double _vz = _pos.getZ() + 0.5d - _cz;
									double _dist = Math.sqrt(_vx * _vx + _vy * _vy + _vz * _vz);
									if (_dist > 0) {
										_vx = (_vx / _dist) * _p;
										_vy = (_vy / _dist) * _p + 0.2d;
										_vz = (_vz / _dist) * _p;
									}
									net.minecraft.world.entity.item.FallingBlockEntity _falling = net.minecraft.world.entity.item.FallingBlockEntity.fall(_level, _pos, _state);
									if (_falling != null) {
										_level.setBlock(_pos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
										_falling.setDeltaMovement(new net.minecraft.world.phys.Vec3(_vx, _vy, _vz));
										_falling.hurtMarked = true;
										if (!_grav) {
											_falling.setNoGravity(true);
											final net.minecraft.core.BlockPos _startPos = _pos;
											final net.minecraft.world.entity.item.FallingBlockEntity _fEntity = _falling;
											_level.getServer().submit(() -> {
												if (_fEntity.isAlive() && _fEntity.distanceToSqr(_startPos.getX(), _startPos.getY(), _startPos.getZ()) > 4096) {
													_fEntity.discard();
												}
											});
										}
									}
								}
							}
						}
					}
				}
			}
		} else if (entity.isOnFire()) {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.WATER.defaultBlockState(), 3);
		} else {
			if (world instanceof net.minecraft.server.level.ServerLevel _level) {
				net.minecraft.core.BlockPos _pos = BlockPos.containing(x, y, z);
				if (true) {
					net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> _targetDim = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0"));
					net.minecraft.resources.ResourceLocation _soundId = net.minecraft.resources.ResourceLocation.parse("backrooms:backrooms.neutral.glitch");
					net.minecraft.sounds.SoundEvent _soundEvt = net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.get(_soundId);
					net.minecraft.resources.ResourceLocation _partId = net.minecraft.resources.ResourceLocation.parse("glow");
					net.minecraft.core.particles.ParticleOptions _partOpt = (net.minecraft.core.particles.ParticleOptions) net.minecraft.core.registries.BuiltInRegistries.PARTICLE_TYPE.get(_partId);
					int _ticks = (int) ((double) 3 * 20);
					int _offsetY = (int) (double) 1;
					net.mexicanfurry.backrooms.world.TeleportBlockHandler.registerPortal(_level, _level.dimension(), _pos, _targetDim, (double) x, (double) y, (double) z, _soundEvt, _partOpt, _ticks, _offsetY, "ALL");
				} else {
					net.mexicanfurry.backrooms.world.TeleportBlockHandler.unregisterPortal(_level, _level.dimension(), _pos);
				}
			}
			BackroomsMod.queueServerWork(200, () -> {
				if (world instanceof net.minecraft.server.level.ServerLevel _level) {
					net.minecraft.core.BlockPos _pos = BlockPos.containing(x, y, z);
					if (false) {
						net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> _targetDim = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0"));
						net.minecraft.resources.ResourceLocation _soundId = net.minecraft.resources.ResourceLocation.parse("backrooms:backrooms.neutral.glitch");
						net.minecraft.sounds.SoundEvent _soundEvt = net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.get(_soundId);
						net.minecraft.resources.ResourceLocation _partId = net.minecraft.resources.ResourceLocation.parse("glow");
						net.minecraft.core.particles.ParticleOptions _partOpt = (net.minecraft.core.particles.ParticleOptions) net.minecraft.core.registries.BuiltInRegistries.PARTICLE_TYPE.get(_partId);
						int _ticks = (int) ((double) 3 * 20);
						int _offsetY = (int) (double) 1;
						net.mexicanfurry.backrooms.world.TeleportBlockHandler.registerPortal(_level, _level.dimension(), _pos, _targetDim, (double) x, (double) y, (double) z, _soundEvt, _partOpt, _ticks, _offsetY, "ALL");
					} else {
						net.mexicanfurry.backrooms.world.TeleportBlockHandler.unregisterPortal(_level, _level.dimension(), _pos);
					}
				}
			});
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