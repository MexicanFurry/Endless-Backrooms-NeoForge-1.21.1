package net.mexicanfurry.backrooms.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

import net.mexicanfurry.backrooms.network.BackroomsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SpawnTheRedRoomsExitProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity().level());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		if (BackroomsModVariables.WorldVariables.get(world).areTheRedRoomsExitPresent == false) {
			if (world instanceof ServerLevel _origLevel) {
				LevelAccessor _switchworld3 = _origLevel.getServer().getLevel(ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:the_red_rooms")));
				if (_switchworld3 != null) {
					worldSwitch3(_switchworld3);
				}
			}
			BackroomsModVariables.WorldVariables.get(world).areTheRedRoomsExitPresent = true;
			BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
		}
	}

	private static void worldSwitch3(LevelAccessor world) {
		if (world instanceof ServerLevel _serverworld) {
			StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_redroom5"));
			if (template != null) {
				template.placeInWorld(_serverworld, new BlockPos(Mth.nextInt(RandomSource.create(), -10000, 10000), -2, Mth.nextInt(RandomSource.create(), -10000, 10000)),
						new BlockPos(Mth.nextInt(RandomSource.create(), -10000, 10000), -2, Mth.nextInt(RandomSource.create(), -10000, 10000)), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
						_serverworld.random, 3);
			}
		}
	}
}