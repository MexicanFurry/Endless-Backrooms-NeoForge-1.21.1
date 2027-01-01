package net.mexicanfurry.backrooms.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mexicanfurry.backrooms.procedures.AbstinenceOnEffectActiveTickProcedure;
import net.mexicanfurry.backrooms.procedures.AbstinenceEffectStartedappliedProcedure;

public class AbstinenceMobEffect extends MobEffect {
	public AbstinenceMobEffect() {
		super(MobEffectCategory.HARMFUL, -52429);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		AbstinenceEffectStartedappliedProcedure.execute(entity.level(), entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		AbstinenceOnEffectActiveTickProcedure.execute(entity);
		return super.applyEffectTick(entity, amplifier);
	}
}