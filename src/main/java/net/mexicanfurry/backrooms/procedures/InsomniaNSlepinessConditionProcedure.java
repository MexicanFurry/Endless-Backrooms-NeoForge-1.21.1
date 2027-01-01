package net.mexicanfurry.backrooms.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mexicanfurry.backrooms.init.BackroomsModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class InsomniaNSlepinessConditionProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(BackroomsModMobEffects.INSOMNIA) && entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(BackroomsModMobEffects.SLEEPINESS)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(BackroomsModMobEffects.INSOMNIA);
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(BackroomsModMobEffects.SLEEPINESS);
		}
	}
}