package net.mexicanfurry.backrooms.procedures;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mexicanfurry.backrooms.init.BackroomsModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class InduceOnEffectActiveTickProcedure {
	private static class BckEvent extends Event implements ICancellableEvent {
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent setupEvent) {
		fr.bck_inc.bck.api.event.BCKGameEvents.ENTITY_ATTACK.control(context -> {
			BckEvent event = new BckEvent();
			execute(event, context.target().level(), context.target(), context.player());
			if (event.isCanceled())
				context.cancel();
		});
	}

	public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
		execute(null, world, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (sourceentity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(BackroomsModMobEffects.INDUCE)) {// Advanced Procedures MCreator Plugin Created by GotorFI
			if (world instanceof net.minecraft.server.level.ServerLevel _followLevel1 && entity instanceof net.minecraft.world.entity.Mob _followMob1) {
				net.mexicanfurry.backrooms.ai.EntityBehaviorManager.setFollow(_followLevel1, _followMob1, sourceentity, (double) (0), (double) (1.2), (double) (25), "TARGET_DEAD", Boolean.parseBoolean("TRUE"), Boolean.parseBoolean("FALSE"),
						(boolean) (false));
			}
		} else {// Advanced Procedures MCreator Plugin Created by GotorFI
			if (entity != null) {
				if (entity instanceof net.minecraft.world.entity.Mob _mobClear2) {
					String _selectedTask2 = "FOLLOW_TARGET";
					if ("ALL".equals(_selectedTask2) || "BLOCK_SEARCH".equals(_selectedTask2)) {
						for (net.minecraft.world.entity.ai.goal.WrappedGoal _wrapped2 : new java.util.ArrayList<>(_mobClear2.goalSelector.getAvailableGoals())) {
							if (_wrapped2.getGoal() instanceof net.mexicanfurry.backrooms.ai.MoveToBlockGoal _goal2) {
								_mobClear2.goalSelector.removeGoal(_goal2);
							}
						}
						net.minecraft.nbt.CompoundTag _pd2 = _mobClear2.getPersistentData();
						_pd2.remove("backrooms_block_lock");
						_pd2.remove("backrooms_target_block_x");
						_pd2.remove("backrooms_target_block_y");
						_pd2.remove("backrooms_target_block_z");
					}
					if ("ALL".equals(_selectedTask2) || "STRUCTURE_SEARCH".equals(_selectedTask2)) {
						for (net.minecraft.world.entity.ai.goal.WrappedGoal _wrapped2 : new java.util.ArrayList<>(_mobClear2.goalSelector.getAvailableGoals())) {
							if (_wrapped2.getGoal() instanceof net.mexicanfurry.backrooms.ai.MoveToStructureGoal _goal2) {
								_mobClear2.goalSelector.removeGoal(_goal2);
							}
						}
					}
					if ("ALL".equals(_selectedTask2) || "ORBIT_MOVEMENT".equals(_selectedTask2)) {
						for (net.minecraft.world.entity.ai.goal.WrappedGoal _wrapped2 : new java.util.ArrayList<>(_mobClear2.goalSelector.getAvailableGoals())) {
							if (_wrapped2.getGoal() instanceof net.mexicanfurry.backrooms.ai.OrbitPositionGoal _goal2) {
								_mobClear2.goalSelector.removeGoal(_goal2);
							}
						}
						net.minecraft.nbt.CompoundTag _pd2 = _mobClear2.getPersistentData();
						_pd2.remove("backrooms_orbit_center_x");
						_pd2.remove("backrooms_orbit_center_y");
						_pd2.remove("backrooms_orbit_center_z");
					}
					if ("ALL".equals(_selectedTask2) || "OVERRIDE_MOVEMENT".equals(_selectedTask2)) {
						_mobClear2.getPersistentData().putBoolean("backrooms_abandon_override_movement", true);
						for (net.minecraft.world.entity.ai.goal.WrappedGoal _wrapped2 : new java.util.ArrayList<>(_mobClear2.goalSelector.getAvailableGoals())) {
							if (_wrapped2.getGoal() instanceof net.mexicanfurry.backrooms.ai.OverrideMovementGoal _goal2) {
								_mobClear2.goalSelector.removeGoal(_goal2);
							}
						}
					}
					if ("ALL".equals(_selectedTask2) || "FOLLOW_TARGET".equals(_selectedTask2) || "FLEE_BEHAVIOR".equals(_selectedTask2)) {
						if (world instanceof net.minecraft.server.level.ServerLevel _clearLevel2) {
							if ("ALL".equals(_selectedTask2)) {
								net.mexicanfurry.backrooms.ai.EntityBehaviorManager.clearAll(_clearLevel2, _mobClear2);
							} else if ("FOLLOW_TARGET".equals(_selectedTask2)) {
								net.mexicanfurry.backrooms.ai.EntityBehaviorManager.clearFollow(_clearLevel2, _mobClear2);
							} else {
								net.mexicanfurry.backrooms.ai.EntityBehaviorManager.clearFlee(_clearLevel2, _mobClear2);
							}
						}
					}
					if ("ALL".equals(_selectedTask2) || "SEMI_AQUATIC".equals(_selectedTask2)) {
						if (world instanceof net.minecraft.server.level.ServerLevel _clearLevel2) {
							net.mexicanfurry.backrooms.ai.SemiAquaticManager.configure(_clearLevel2, _mobClear2, false, 0.0D, 1.0D, false);
						}
					}
					if ("ALL".equals(_selectedTask2) || "ATTACK_TARGET".equals(_selectedTask2)) {
						_mobClear2.setTarget(null);
					}
					if ("ALL".equals(_selectedTask2)) {
						_mobClear2.getPersistentData().putBoolean("backrooms_abandon_block_task", true);
						_mobClear2.getPersistentData().putBoolean("backrooms_abandon_override_movement", true);
						_mobClear2.getNavigation().stop();
					}
				}
				if (("ALL".equals("FOLLOW_TARGET") || "BODY_ORIENTATION".equals("FOLLOW_TARGET")) && world instanceof net.minecraft.server.level.ServerLevel _clearLevel2 && entity instanceof net.minecraft.world.entity.LivingEntity _livingClear2) {
					net.mexicanfurry.backrooms.ai.EntityFacingManager.configure(_clearLevel2, _livingClear2, "HEAD_FIRST", 0, 1.0F, false);
				}
			}
		}
	}
}