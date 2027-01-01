package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mexicanfurry.backrooms.init.BackroomsModMobEffects;
import net.mexicanfurry.backrooms.BackroomsMod;

public class GreenAlmondWaterPlayerFinishesUsingItemProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 1));
		BackroomsMod.queueServerWork(6000, () -> {
			if (Math.random() < 0.1) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(BackroomsModMobEffects.INSOMNIA, 18000, 1));
			}
			if (Math.random() < 0.15) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(BackroomsModMobEffects.ADDICTION, 18000, 1));
			}
		});
		if (entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(BackroomsModMobEffects.ADDICTION)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(BackroomsModMobEffects.ADDICTION);
		}
		if (entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(BackroomsModMobEffects.ABSTINENCE)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(BackroomsModMobEffects.ABSTINENCE);
		}
	}
}