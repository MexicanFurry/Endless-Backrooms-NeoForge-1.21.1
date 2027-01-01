package net.mexicanfurry.backrooms.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerWakeUpEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mexicanfurry.backrooms.init.BackroomsModMobEffects;
import net.mexicanfurry.backrooms.BackroomsMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SleepinessWhileSleepingProcedure {
	@SubscribeEvent
	public static void onEntityEndSleep(PlayerWakeUpEvent event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(BackroomsModMobEffects.SLEEPINESS)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(BackroomsModMobEffects.SLEEPINESS);
			BackroomsMod.queueServerWork(6000, () -> {
				if (Math.random() == 0.25) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(BackroomsModMobEffects.SLEEPINESS, 18000, 1));
				}
			});
		}
	}
}