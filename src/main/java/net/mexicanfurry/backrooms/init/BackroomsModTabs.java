/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mexicanfurry.backrooms.BackroomsMod;

public class BackroomsModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BackroomsMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_BLOCKS = REGISTRY.register("backrooms_blocks",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.backrooms.backrooms_blocks")).icon(() -> new ItemStack(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_BLOCK.get())).displayItems((parameters, tabData) -> {
				tabData.accept(BackroomsModBlocks.WOOD_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.WOOD_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.WOOD_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_BLOCK_BASE.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_BLOCK_1.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_BLOCK_2.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_WALLPAPER_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_WALLPAPER_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_WALLPAPER_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.WHITE_DRYWALL_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.WHITE_DRYWALL_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.WHITE_DRYWALL_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_CARPET_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_CARPET_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_CARPET_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.VINYL_WOOD_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.VINYL_WOOD_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.VINYL_WOOD_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_CEILING.get().asItem());
				tabData.accept(BackroomsModBlocks.REMOVABLE_CEILING_PANELS.get().asItem());
				tabData.accept(BackroomsModBlocks.VENTILATION.get().asItem());
				tabData.accept(BackroomsModBlocks.VENTILATION_GRILLE.get().asItem());
				tabData.accept(BackroomsModBlocks.FLUORESCENT_LAMP.get().asItem());
				tabData.accept(BackroomsModBlocks.NULL_GLASS.get().asItem());
				tabData.accept(BackroomsModBlocks.THE_TORMENT_STATUE.get().asItem());
				tabData.accept(BackroomsModBlocks.SOMNIUM_MORTUORUM_ORE.get().asItem());
				tabData.accept(BackroomsModBlocks.DEEPSLATE_SOMNIUM_MORTUORUM_ORE.get().asItem());
				tabData.accept(BackroomsModBlocks.SOMNIUM_MORTUORUM_BLOCK.get().asItem());
			}).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_ITEMS = REGISTRY.register("backrooms_items",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.backrooms.backrooms_items")).icon(() -> new ItemStack(BackroomsModItems.LEVEL_0_YELLOW_WALLPAPER_ROLL.get())).displayItems((parameters, tabData) -> {
				tabData.accept(BackroomsModItems.BATTERY.get());
				tabData.accept(BackroomsModItems.FLASHLIGHT_OFF.get());
				tabData.accept(BackroomsModItems.TOOTHBRUSH.get());
				tabData.accept(BackroomsModItems.METALIC_BOTTLE.get());
				tabData.accept(BackroomsModItems.LARGE_GLASS_WATER.get());
				tabData.accept(BackroomsModItems.LEVEL_0_YELLOW_WALLPAPER_ROLL.get());
				tabData.accept(BackroomsModItems.LEVEL_0_MANILA_WALLPAPER_ROLL.get());
				tabData.accept(BackroomsModItems.LEVEL_0_MANILA_WALLPAPER_ROLL_1.get());
				tabData.accept(BackroomsModItems.LEVEL_0_RED_WALLPAPER_ROLL.get());
				tabData.accept(BackroomsModItems.LEVEL_0_YELLOW_WET_CARPET.get());
				tabData.accept(BackroomsModItems.LEVEL_0_RED_CARPET.get());
				tabData.accept(BackroomsModItems.NOT_WATER_BOTTLE.get());
				tabData.accept(BackroomsModItems.NOT_WATER_BUCKET.get());
				tabData.accept(BackroomsModItems.FLUORESCENT_LAMP_SHARD.get());
				tabData.accept(BackroomsModItems.POWDERED_PLASTER.get());
				tabData.accept(BackroomsModItems.PLASTER_PASTE.get());
				tabData.accept(BackroomsModItems.CROSS_NECKLACE.get());
				tabData.accept(BackroomsModItems.LEVEL_0_MUSIC_DISC.get());
				tabData.accept(BackroomsModItems.LEVEL_0_MUSIC_DISC_1.get());
				tabData.accept(BackroomsModItems.LEVEL_0_MANILA_ROOM_MUSIC_DISC.get());
				tabData.accept(BackroomsModItems.LEVEL_0_RED_ROOMS_MUSIC_DISC.get());
				tabData.accept(BackroomsModItems.LEVEL_0_THE_OFFICE_MUSIC_DISC.get());
				tabData.accept(BackroomsModItems.LEVEL_0_THE_TORMENT_MUSIC_DISC.get());
			}).withTabsBefore(BACKROOMS_BLOCKS.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_OBJECTS = REGISTRY.register("backrooms_objects",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.backrooms.backrooms_objects")).icon(() -> new ItemStack(BackroomsModItems.ALMONDS.get())).displayItems((parameters, tabData) -> {
				tabData.accept(BackroomsModItems.ALMONDS.get());
				tabData.accept(BackroomsModItems.GREY_ALMOND_WATER.get());
				tabData.accept(BackroomsModItems.GREEN_ALMOND_WATER.get());
				tabData.accept(BackroomsModItems.RED_ALMOND_WATER.get());
				tabData.accept(BackroomsModItems.BLUE_ALMOND_WATER.get());
				tabData.accept(BackroomsModItems.ALTERED_ALMOND_WATER.get());
				tabData.accept(BackroomsModItems.EXPIRED_ALMOND_WATER.get());
				tabData.accept(BackroomsModItems.ALMOND_WATER_VICTORIAS_KITCHEN.get());
				tabData.accept(BackroomsModItems.ALMOND_WATER_BUCKET.get());
				tabData.accept(BackroomsModItems.ALMOND_ANTIVENOM.get());
				tabData.accept(BackroomsModItems.ALMOND_CAKE_SLICE.get());
				tabData.accept(BackroomsModBlocks.ALMOND_CAKE.get().asItem());
				tabData.accept(BackroomsModItems.WARNYS_ALMOND_CANDY.get());
				tabData.accept(BackroomsModItems.ALMOND_COFFEE.get());
				tabData.accept(BackroomsModItems.ALMOND_CRUSTED_COD_FILET.get());
				tabData.accept(BackroomsModItems.ALMOND_CRUSTED_SALMON_FILET.get());
				tabData.accept(BackroomsModItems.ALMOND_CUPCAKE.get());
				tabData.accept(BackroomsModItems.ALMOND_JELLY.get());
				tabData.accept(BackroomsModItems.ALMOND_SODA.get());
				tabData.accept(BackroomsModItems.ALMOND_TEA.get());
				tabData.accept(BackroomsModItems.ALMOND_TOOTHPASTE.get());
				tabData.accept(BackroomsModItems.ALMOND_WINE.get());
				tabData.accept(BackroomsModItems.ALMOND_RUM.get());
				tabData.accept(BackroomsModItems.ALMOND_CORP_NRG.get());
				tabData.accept(BackroomsModItems.MASKED_INK.get());
				tabData.accept(BackroomsModItems.ALMOND_MILK_BOTTLE.get());
				tabData.accept(BackroomsModItems.ALMOND_MILK_BUCKET.get());
				tabData.accept(BackroomsModBlocks.ALMOND_DEW.get().asItem());
				tabData.accept(BackroomsModItems.ALMOND_DEW_GEL.get());
				tabData.accept(BackroomsModItems.ALOM_WOTOR.get());
				tabData.accept(BackroomsModItems.LEVEL_0_KEY.get());
				tabData.accept(BackroomsModItems.BLUE_SMILER_REPELLENT.get());
				tabData.accept(BackroomsModItems.YELLOW_SMILER_REPELLENT.get());
				tabData.accept(BackroomsModItems.GREEN_SMILER_REPELLENT.get());
				tabData.accept(BackroomsModItems.DEUCLIDATOR.get());
				tabData.accept(BackroomsModItems.SOMNIUM_MORTUORUM_DUST.get());
				tabData.accept(BackroomsModItems.SOMNIUM_MORTUORUM_BOTTLE.get());
				tabData.accept(BackroomsModItems.SOMNIUM_MORTUORUM_BUCKET.get());
				tabData.accept(BackroomsModItems.PERCENTAGE_METER.get());
				tabData.accept(BackroomsModItems.CANDY_BAG.get());
				tabData.accept(BackroomsModItems.SILVER_TONGUES.get());
				tabData.accept(BackroomsModItems.BITING_BULLETS.get());
				tabData.accept(BackroomsModItems.CANDY_GUNS.get());
				tabData.accept(BackroomsModItems.FLAT_STANLEYS.get());
				tabData.accept(BackroomsModItems.HAZARDOUS_WASTE.get());
				tabData.accept(BackroomsModItems.BRAINIACS.get());
				tabData.accept(BackroomsModItems.ALMOND_MINTS.get());
				tabData.accept(BackroomsModItems.GREEK_FIRE_BUCKET.get());
			}).withTabsBefore(BACKROOMS_ITEMS.getId()).build());
}