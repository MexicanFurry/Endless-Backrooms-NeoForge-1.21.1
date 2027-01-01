package net.mexicanfurry.backrooms.procedures;

import net.neoforged.fml.ModList;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

public class RestoreTheManilaRoomProcedure {
	public static void execute(LevelAccessor world) {
		if (ModList.get().isLoaded("refurbished_furniture")) {
			if (world instanceof ServerLevel _origLevel) {
				LevelAccessor _switchworld3 = _origLevel.getServer().getLevel(ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0")));
				if (_switchworld3 != null) {
					worldSwitch3(_switchworld3);
				}
			}
		} else if (ModList.get().isLoaded("pfm")) {
			if (world instanceof ServerLevel _origLevel) {
				LevelAccessor _switchworld7 = _origLevel.getServer().getLevel(ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0")));
				if (_switchworld7 != null) {
					worldSwitch7(_switchworld7);
				}
			}
		} else if (ModList.get().isLoaded("refurbished_furniture") && ModList.get().isLoaded("pfm")) {
			if (world instanceof ServerLevel _origLevel) {
				LevelAccessor _switchworld13 = _origLevel.getServer().getLevel(ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0")));
				if (_switchworld13 != null) {
					worldSwitch13(_switchworld13);
				}
			}
		} else if (!(ModList.get().isLoaded("refurbished_furniture") && ModList.get().isLoaded("pfm"))) {
			if (world instanceof ServerLevel _origLevel) {
				LevelAccessor _switchworld19 = _origLevel.getServer().getLevel(ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0")));
				if (_switchworld19 != null) {
					worldSwitch19(_switchworld19);
				}
			}
		}
	}

	private static void worldSwitch3(LevelAccessor world) {
		if (world instanceof ServerLevel _serverworld) {
			StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_themanilaroom"));
			if (template != null) {
				template.placeInWorld(_serverworld, new BlockPos(50, -2, 50), new BlockPos(50, -2, 50), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
			}
		}
	}

	private static void worldSwitch7(LevelAccessor world) {
		if (world instanceof ServerLevel _serverworld) {
			StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_themanilaroom1"));
			if (template != null) {
				template.placeInWorld(_serverworld, new BlockPos(50, -2, 50), new BlockPos(50, -2, 50), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
			}
		}
	}

	private static void worldSwitch13(LevelAccessor world) {
		if (world instanceof ServerLevel _serverworld) {
			StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_themanilaroom"));
			if (template != null) {
				template.placeInWorld(_serverworld, new BlockPos(50, -2, 50), new BlockPos(50, -2, 50), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
			}
		}
	}

	private static void worldSwitch19(LevelAccessor world) {
		if (world instanceof ServerLevel _serverworld) {
			StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_themanilaroom"));
			if (template != null) {
				template.placeInWorld(_serverworld, new BlockPos(50, -2, 50), new BlockPos(50, -2, 50), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
			}
		}
	}
}