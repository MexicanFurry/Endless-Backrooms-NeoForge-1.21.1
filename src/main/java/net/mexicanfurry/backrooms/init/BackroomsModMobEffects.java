/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mexicanfurry.backrooms.procedures.AddictionEffectExpiresProcedure;
import net.mexicanfurry.backrooms.procedures.AbstinenceEffectExpiresProcedure;
import net.mexicanfurry.backrooms.potion.*;
import net.mexicanfurry.backrooms.BackroomsMod;

@EventBusSubscriber
public class BackroomsModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, BackroomsMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> HANDS_IN_THE_DARK = REGISTRY.register("hands_in_the_dark", HandsInTheDarkMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> STOMACH_DISCOMFORT = REGISTRY.register("stomach_discomfort", StomachDiscomfortMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ISOLATION = REGISTRY.register("isolation", IsolationMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ETERNAL_TORMENT = REGISTRY.register("eternal_torment", EternalTormentMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ABSTINENCE = REGISTRY.register("abstinence", AbstinenceMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> INSOMNIA = REGISTRY.register("insomnia", InsomniaMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ADDICTION = REGISTRY.register("addiction", AddictionMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SLEEPINESS = REGISTRY.register("sleepiness", SleepinessMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> INDUCE = REGISTRY.register("induce", InduceMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> ACID_THROAT = REGISTRY.register("acid_throat", AcidThroatMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> CHOCOLATE_SHOT = REGISTRY.register("chocolate_shot", ChocolateShotMobEffect::new);

	@SubscribeEvent
	public static void onEffectRemoved(MobEffectEvent.Remove event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	@SubscribeEvent
	public static void onEffectExpired(MobEffectEvent.Expired event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	private static void expireEffects(Entity entity, MobEffectInstance effectInstance) {
		if (effectInstance.getEffect().is(ABSTINENCE)) {
			AbstinenceEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(ADDICTION)) {
			AddictionEffectExpiresProcedure.execute(entity.level(), entity);
		}
	}
}