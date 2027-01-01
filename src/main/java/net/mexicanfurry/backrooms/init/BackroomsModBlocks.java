/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mexicanfurry.backrooms.block.*;
import net.mexicanfurry.backrooms.BackroomsMod;

public class BackroomsModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(BackroomsMod.MODID);
	public static final DeferredBlock<Block> LEVEL_0_YELLOW_WALLPAPER_BLOCK;
	public static final DeferredBlock<Block> LEVEL_0_YELLOW_WET_CARPET_BLOCK;
	public static final DeferredBlock<Block> WOOD_BLOCK;
	public static final DeferredBlock<Block> WOOD_STAIRS;
	public static final DeferredBlock<Block> WOOD_SLAB;
	public static final DeferredBlock<Block> LEVEL_0_YELLOW_WALLPAPER_STAIRS;
	public static final DeferredBlock<Block> LEVEL_0_YELLOW_WALLPAPER_SLAB;
	public static final DeferredBlock<Block> LEVEL_0_YELLOW_WET_CARPET_STAIRS;
	public static final DeferredBlock<Block> LEVEL_0_YELLOW_WET_CARPET_SLAB;
	public static final DeferredBlock<Block> FLUORESCENT_LAMP;
	public static final DeferredBlock<Block> LEVEL_0_FLUORESCENT_LAMP;
	public static final DeferredBlock<Block> LEVEL_0_CEILING;
	public static final DeferredBlock<Block> LEVEL_0_YELLOW_WALLPAPER_BLOCK_BASE;
	public static final DeferredBlock<Block> FLASHLIGHT_LIGHT;
	public static final DeferredBlock<Block> NOT_WATER;
	public static final DeferredBlock<Block> LEVEL_0_MANILA_WALLPAPER_BLOCK;
	public static final DeferredBlock<Block> LEVEL_0_MANILA_WALLPAPER_STAIRS;
	public static final DeferredBlock<Block> LEVEL_0_MANILA_WALLPAPER_SLAB;
	public static final DeferredBlock<Block> LEVEL_0_MANILA_WALLPAPER_BLOCK_1;
	public static final DeferredBlock<Block> LEVEL_0_MANILA_WALLPAPER_BLOCK_2;
	public static final DeferredBlock<Block> LEVEL_0_MANILA_ROOM_FLUORESCENT_LAMP;
	public static final DeferredBlock<Block> LEVEL_0_RED_WALLPAPER_BLOCK;
	public static final DeferredBlock<Block> LEVEL_0_RED_CARPET_BLOCK;
	public static final DeferredBlock<Block> LEVEL_0_RED_WALLPAPER_STAIRS;
	public static final DeferredBlock<Block> LEVEL_0_RED_WALLPAPER_SLAB;
	public static final DeferredBlock<Block> LEVEL_0_RED_CARPET_STAIRS;
	public static final DeferredBlock<Block> LEVEL_0_RED_CARPET_SLAB;
	public static final DeferredBlock<Block> LEVEL_0_RED_ROOMS_FLUORESCENT_LAMP;
	public static final DeferredBlock<Block> VINYL_WOOD_BLOCK;
	public static final DeferredBlock<Block> VINYL_WOOD_STAIRS;
	public static final DeferredBlock<Block> VINYL_WOOD_SLAB;
	public static final DeferredBlock<Block> WHITE_DRYWALL_BLOCK;
	public static final DeferredBlock<Block> WHITE_DRYWALL_STAIRS;
	public static final DeferredBlock<Block> WHITE_DRYWALL_SLAB;
	public static final DeferredBlock<Block> REMOVABLE_CEILING_PANELS;
	public static final DeferredBlock<Block> LEVEL_0_OFFICE_FLUORESCENT_LAMP;
	public static final DeferredBlock<Block> THE_TORMENT_STATUE;
	public static final DeferredBlock<Block> ALMOND_WATER;
	public static final DeferredBlock<Block> ALMOND_CAKE;
	public static final DeferredBlock<Block> ALMOND_MILK;
	public static final DeferredBlock<Block> ALMOND_DEW;
	public static final DeferredBlock<Block> VENTILATION;
	public static final DeferredBlock<Block> VENTILATION_GRILLE;
	public static final DeferredBlock<Block> NULL_GLASS;
	public static final DeferredBlock<Block> SOMNIUM_MORTUORUM_ORE;
	public static final DeferredBlock<Block> SOMNIUM_MORTUORUM_BLOCK;
	public static final DeferredBlock<Block> DEEPSLATE_SOMNIUM_MORTUORUM_ORE;
	public static final DeferredBlock<Block> SOMNIUM_MORTUORUM;
	public static final DeferredBlock<Block> GREEK_FIRE;
	static {
		LEVEL_0_YELLOW_WALLPAPER_BLOCK = REGISTRY.register("level_0_yellow_wallpaper_block", Level0YellowWallpaperBlockBlock::new);
		LEVEL_0_YELLOW_WET_CARPET_BLOCK = REGISTRY.register("level_0_yellow_wet_carpet_block", Level0YellowWetCarpetBlockBlock::new);
		WOOD_BLOCK = REGISTRY.register("wood_block", WoodenBlockBlock::new);
		WOOD_STAIRS = REGISTRY.register("wood_stairs", WoodenStairsBlock::new);
		WOOD_SLAB = REGISTRY.register("wood_slab", WoodenSlabBlock::new);
		LEVEL_0_YELLOW_WALLPAPER_STAIRS = REGISTRY.register("level_0_yellow_wallpaper_stairs", Level0YellowWallpaperStairsBlock::new);
		LEVEL_0_YELLOW_WALLPAPER_SLAB = REGISTRY.register("level_0_yellow_wallpaper_slab", Level0YellowWallpaperSlabBlock::new);
		LEVEL_0_YELLOW_WET_CARPET_STAIRS = REGISTRY.register("level_0_yellow_wet_carpet_stairs", Level0YellowWetCarpetStairsBlock::new);
		LEVEL_0_YELLOW_WET_CARPET_SLAB = REGISTRY.register("level_0_yellow_wet_carpet_slab", Level0YellowWetCarpetSlabBlock::new);
		FLUORESCENT_LAMP = REGISTRY.register("fluorescent_lamp", FluorescentLampBlock::new);
		LEVEL_0_FLUORESCENT_LAMP = REGISTRY.register("level_0_fluorescent_lamp", Level0FluorescentLampBlock::new);
		LEVEL_0_CEILING = REGISTRY.register("level_0_ceiling", Level0CeilingBlock::new);
		LEVEL_0_YELLOW_WALLPAPER_BLOCK_BASE = REGISTRY.register("level_0_yellow_wallpaper_block_base", Level0YellowWallpaperBlockBaseBlock::new);
		FLASHLIGHT_LIGHT = REGISTRY.register("flashlight_light", FlashlightLightBlock::new);
		NOT_WATER = REGISTRY.register("not_water", NotWaterBlock::new);
		LEVEL_0_MANILA_WALLPAPER_BLOCK = REGISTRY.register("level_0_manila_wallpaper_block", Level0ManilaWallpaperBlockBlock::new);
		LEVEL_0_MANILA_WALLPAPER_STAIRS = REGISTRY.register("level_0_manila_wallpaper_stairs", Level0ManilaWallpaperStairsBlock::new);
		LEVEL_0_MANILA_WALLPAPER_SLAB = REGISTRY.register("level_0_manila_wallpaper_slab", Level0ManilaWallpaperSlabBlock::new);
		LEVEL_0_MANILA_WALLPAPER_BLOCK_1 = REGISTRY.register("level_0_manila_wallpaper_block_1", Level0ManilaWallpaperBlock1Block::new);
		LEVEL_0_MANILA_WALLPAPER_BLOCK_2 = REGISTRY.register("level_0_manila_wallpaper_block_2", Level0ManilaWallpaperBlock2Block::new);
		LEVEL_0_MANILA_ROOM_FLUORESCENT_LAMP = REGISTRY.register("level_0_manila_room_fluorescent_lamp", Level0ManilaRoomFluorescentLampBlock::new);
		LEVEL_0_RED_WALLPAPER_BLOCK = REGISTRY.register("level_0_red_wallpaper_block", Level0RedWallpaperBlockBlock::new);
		LEVEL_0_RED_CARPET_BLOCK = REGISTRY.register("level_0_red_carpet_block", Level0RedCarpetBlockBlock::new);
		LEVEL_0_RED_WALLPAPER_STAIRS = REGISTRY.register("level_0_red_wallpaper_stairs", Level0RedWallpaperStairsBlock::new);
		LEVEL_0_RED_WALLPAPER_SLAB = REGISTRY.register("level_0_red_wallpaper_slab", Level0RedWallpaperSlabBlock::new);
		LEVEL_0_RED_CARPET_STAIRS = REGISTRY.register("level_0_red_carpet_stairs", Level0RedCarpetStairsBlock::new);
		LEVEL_0_RED_CARPET_SLAB = REGISTRY.register("level_0_red_carpet_slab", Level0RedCarpetSlabBlock::new);
		LEVEL_0_RED_ROOMS_FLUORESCENT_LAMP = REGISTRY.register("level_0_red_rooms_fluorescent_lamp", Level0RedRoomsFluorescentLampBlock::new);
		VINYL_WOOD_BLOCK = REGISTRY.register("vinyl_wood_block", VinylWoodBlockBlock::new);
		VINYL_WOOD_STAIRS = REGISTRY.register("vinyl_wood_stairs", VinylWoodStairsBlock::new);
		VINYL_WOOD_SLAB = REGISTRY.register("vinyl_wood_slab", VinylWoodSlabBlock::new);
		WHITE_DRYWALL_BLOCK = REGISTRY.register("white_drywall_block", WhiteDrywallBlockBlock::new);
		WHITE_DRYWALL_STAIRS = REGISTRY.register("white_drywall_stairs", WhiteDrywallStairsBlock::new);
		WHITE_DRYWALL_SLAB = REGISTRY.register("white_drywall_slab", WhiteDrywallSlabBlock::new);
		REMOVABLE_CEILING_PANELS = REGISTRY.register("removable_ceiling_panels", RemovableCeilingPanelsBlock::new);
		LEVEL_0_OFFICE_FLUORESCENT_LAMP = REGISTRY.register("level_0_office_fluorescent_lamp", Level0OfficeFluorescentLampBlock::new);
		THE_TORMENT_STATUE = REGISTRY.register("the_torment_statue", TheTormentStatueBlock::new);
		ALMOND_WATER = REGISTRY.register("almond_water", AlmondWaterBlock::new);
		ALMOND_CAKE = REGISTRY.register("almond_cake", AlmondCakeBlock::new);
		ALMOND_MILK = REGISTRY.register("almond_milk", AlmondMilkBlock::new);
		ALMOND_DEW = REGISTRY.register("almond_dew", AlmondDewBlock::new);
		VENTILATION = REGISTRY.register("ventilation", VentilationBlock::new);
		VENTILATION_GRILLE = REGISTRY.register("ventilation_grille", VentilationGrilleBlock::new);
		NULL_GLASS = REGISTRY.register("null_glass", NullGlassBlock::new);
		SOMNIUM_MORTUORUM_ORE = REGISTRY.register("somnium_mortuorum_ore", SomniumMortuorumOreBlock::new);
		SOMNIUM_MORTUORUM_BLOCK = REGISTRY.register("somnium_mortuorum_block", SomniumMortuorumBlockBlock::new);
		DEEPSLATE_SOMNIUM_MORTUORUM_ORE = REGISTRY.register("deepslate_somnium_mortuorum_ore", DeepslateSomniumMortuorumOreBlock::new);
		SOMNIUM_MORTUORUM = REGISTRY.register("somnium_mortuorum", SomniumMortuorumBlock::new);
		GREEK_FIRE = REGISTRY.register("greek_fire", GreekFireBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}