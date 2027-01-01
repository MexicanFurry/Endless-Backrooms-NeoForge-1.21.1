package net.mexicanfurry.backrooms.procedures;

import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mexicanfurry.backrooms.init.BackroomsModItems;
import net.mexicanfurry.backrooms.BackroomsMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class StopUsingToothbrushProcedure {
	@SubscribeEvent
	public static void onUseItemStop(LivingEntityUseItemEvent.Stop event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity());
		}
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		BackroomsMod.queueServerWork(4, () -> {
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == BackroomsModItems.TOOTHBRUSH.get() && (world instanceof net.minecraft.world.level.Level)
					&& net.mcreator.backrooms.advancedaudio.AdvancedAudioController.isPlaying((net.minecraft.world.level.Level) world, "backrooms.entity.player.brushing_teeth")) {
				if (world instanceof Level _level) {
					net.mcreator.backrooms.advancedaudio.AdvancedAudioController.stop(_level, "backrooms.entity.player.brushing_teeth");
				}
			}
		});
	}
}