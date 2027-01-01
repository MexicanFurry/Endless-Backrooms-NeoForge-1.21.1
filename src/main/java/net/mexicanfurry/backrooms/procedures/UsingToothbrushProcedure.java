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
public class UsingToothbrushProcedure {
	@SubscribeEvent
	public static void onUseItemStart(LivingEntityUseItemEvent.Start event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == BackroomsModItems.TOOTHBRUSH.get()) {
			for (int _i1 = 0; _i1 < 7; _i1++) {
				BackroomsMod.queueServerWork(4, () -> {
					if (world instanceof Level _level) {
						net.mcreator.backrooms.advancedaudio.AdvancedAudioController.playAt(_level, "backrooms:backrooms.entity.player.brushing_teeth", (float) 1, (float) 1, "backrooms.entity.player.brushing_teeth", (int) (0), false, "PLAYERS", x, y,
								z);
					}
				});
			}
		}
	}
}