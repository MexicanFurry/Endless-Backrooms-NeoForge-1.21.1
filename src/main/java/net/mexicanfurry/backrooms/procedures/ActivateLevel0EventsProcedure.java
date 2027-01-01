package net.mexicanfurry.backrooms.procedures;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mexicanfurry.backrooms.network.BackroomsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ActivateLevel0EventsProcedure {
	@SubscribeEvent
	public static void onWorldTick(LevelTickEvent.Post event) {
		execute(event, event.getLevel());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		if ((world instanceof Level _lvl ? _lvl.dimension() : (world instanceof WorldGenLevel _wgl ? _wgl.getLevel().dimension() : Level.OVERWORLD)) == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0"))
				&& world.players().size() > 0) {
			BackroomsModVariables.WorldVariables.get(world).Level0Events = true;
			BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
		} else {
			BackroomsModVariables.WorldVariables.get(world).Level0Events = false;
			BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
		}
	}
}