package net.mexicanfurry.backrooms.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mexicanfurry.backrooms.procedures.AddictionOnEffectActiveTickProcedure;
import net.mexicanfurry.backrooms.procedures.AddictionEffectStartedappliedProcedure;

public class AddictionMobEffect extends MobEffect {
	public AddictionMobEffect() {
		super(MobEffectCategory.NEUTRAL, -7717088);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		AddictionEffectStartedappliedProcedure.execute(entity.level(), entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		AddictionOnEffectActiveTickProcedure.execute(entity);
		return super.applyEffectTick(entity, amplifier);
	}
}