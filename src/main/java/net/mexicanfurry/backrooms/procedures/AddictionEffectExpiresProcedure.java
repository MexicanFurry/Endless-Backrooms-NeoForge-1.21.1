package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mexicanfurry.backrooms.init.BackroomsModMobEffects;
import net.mexicanfurry.backrooms.BackroomsMod;

public class AddictionEffectExpiresProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		BackroomsMod.queueServerWork(18000, () -> {
			if (Math.random() < 0.25) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(BackroomsModMobEffects.ABSTINENCE, 18000, 1));
			}
			if (Math.random() < 0.15) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(BackroomsModMobEffects.INSOMNIA, 18000, 1));
			}
		});
	}
}