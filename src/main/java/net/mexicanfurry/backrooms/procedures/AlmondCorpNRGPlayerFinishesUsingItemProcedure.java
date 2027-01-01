package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mexicanfurry.backrooms.init.BackroomsModMobEffects;
import net.mexicanfurry.backrooms.BackroomsMod;

public class AlmondCorpNRGPlayerFinishesUsingItemProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 3));
		BackroomsMod.queueServerWork(6000, () -> {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(BackroomsModMobEffects.ADDICTION, 18000, 1));
		});
		if (entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(BackroomsModMobEffects.ADDICTION)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(BackroomsModMobEffects.ADDICTION);
		}
		if (entity instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(BackroomsModMobEffects.ABSTINENCE)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(BackroomsModMobEffects.ABSTINENCE);
		}
	}
}