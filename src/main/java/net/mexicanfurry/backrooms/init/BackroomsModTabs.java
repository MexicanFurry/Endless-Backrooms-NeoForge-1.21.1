/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mexicanfurry.backrooms.BackroomsMod;

@EventBusSubscriber
public class BackroomsModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BackroomsMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_BLOCKS = REGISTRY.register("backrooms_blocks",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.backrooms.backrooms_blocks")).icon(() -> new ItemStack(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_BLOCK.get())).displayItems((parameters, tabData) -> {
				tabData.accept(BackroomsModBlocks.WOOD_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.WOOD_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.WOOD_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.WOOD_BOARDS.get().asItem());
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
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_CARPET_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_CARPET_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_RED_CARPET_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.VINYL_WOOD_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.VINYL_WOOD_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.VINYL_WOOD_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.WHITE_DRYWALL_BLOCK.get().asItem());
				tabData.accept(BackroomsModBlocks.WHITE_DRYWALL_STAIRS.get().asItem());
				tabData.accept(BackroomsModBlocks.WHITE_DRYWALL_SLAB.get().asItem());
				tabData.accept(BackroomsModBlocks.LEVEL_0_CEILING.get().asItem());
				tabData.accept(BackroomsModBlocks.REMOVABLE_CEILING_PANELS.get().asItem());
				tabData.accept(BackroomsModBlocks.FLUORESCENT_LAMP.get().asItem());
				tabData.accept(BackroomsModBlocks.THE_TORMENT_STATUE.get().asItem());
			}).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_ITEMS = REGISTRY.register("backrooms_items",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.backrooms.backrooms_items")).icon(() -> new ItemStack(BackroomsModItems.LEVEL_0_YELLOW_WALLPAPER_ROLL.get())).displayItems((parameters, tabData) -> {
				tabData.accept(BackroomsModBlocks.WOOD_BOARDS.get().asItem());
				tabData.accept(BackroomsModItems.FLUORESCENT_LAMP_SHARD.get());
				tabData.accept(BackroomsModItems.LEVEL_0_YELLOW_WALLPAPER_ROLL.get());
				tabData.accept(BackroomsModItems.LEVEL_0_MANILA_WALLPAPER_ROLL.get());
				tabData.accept(BackroomsModItems.LEVEL_0_MANILA_WALLPAPER_ROLL_1.get());
				tabData.accept(BackroomsModItems.LEVEL_0_RED_WALLPAPER_ROLL.get());
				tabData.accept(BackroomsModItems.LEVEL_0_YELLOW_WET_CARPET.get());
				tabData.accept(BackroomsModItems.LEVEL_0_RED_CARPET.get());
				tabData.accept(BackroomsModItems.NOT_WATER_BOTTLE.get());
				tabData.accept(BackroomsModItems.NOT_WATER_BUCKET.get());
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
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_ALL_ARCHIVES = REGISTRY.register("backrooms_all_archives",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.backrooms.backrooms_all_archives")).icon(() -> new ItemStack(Blocks.CHISELED_BOOKSHELF)).displayItems((parameters, tabData) -> {
				tabData.accept(BackroomsModItems.MEG_LEVEL_0_BOOK.get());
				tabData.accept(BackroomsModItems.MEG_MANILA_ROOM_BOOK.get());
				tabData.accept(BackroomsModItems.MEG_RED_ROOMS_BOOK.get());
				tabData.accept(BackroomsModItems.MEG_THE_TORMENT_BOOK.get());
				tabData.accept(BackroomsModItems.MEG_OFFICE_BOOK.get());
				tabData.accept(BackroomsModItems.IMBH_BASIC_SURVIVAL_GUIDE.get());
			}).withTabsBefore(BACKROOMS_ITEMS.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_ALL_ORIGINALS = REGISTRY.register("backrooms_all_originals",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.backrooms.backrooms_all_originals")).icon(() -> new ItemStack(Items.BOOK)).displayItems((parameters, tabData) -> {
				tabData.accept(BackroomsModItems.MEG_LEVEL_0_BOOK.get());
				tabData.accept(BackroomsModItems.MEG_MANILA_ROOM_BOOK.get());
				tabData.accept(BackroomsModItems.MEG_RED_ROOMS_BOOK.get());
				tabData.accept(BackroomsModItems.MEG_THE_TORMENT_BOOK.get());
				tabData.accept(BackroomsModItems.MEG_OFFICE_BOOK.get());
			}).withTabsBefore(BACKROOMS_ALL_ARCHIVES.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BACKROOMS_ALL_COPIES = REGISTRY.register("backrooms_all_copies",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.backrooms.backrooms_all_copies")).icon(() -> new ItemStack(Items.WRITABLE_BOOK)).displayItems((parameters, tabData) -> {
				tabData.accept(BackroomsModItems.IMBH_BASIC_SURVIVAL_GUIDE.get());
			}).withTabsBefore(BACKROOMS_ALL_ORIGINALS.getId()).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(BackroomsModBlocks.WOOD_BLOCK.get().asItem());
			tabData.accept(BackroomsModBlocks.WOOD_STAIRS.get().asItem());
			tabData.accept(BackroomsModBlocks.WOOD_SLAB.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(BackroomsModItems.FLASHLIGHT_OFF.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(BackroomsModBlocks.WOOD_BOARDS.get().asItem());
			tabData.accept(BackroomsModBlocks.FLUORESCENT_LAMP.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(BackroomsModBlocks.WOOD_BOARDS.get().asItem());
			tabData.accept(BackroomsModItems.FLUORESCENT_LAMP_SHARD.get());
			tabData.accept(BackroomsModItems.BATTERY.get());
		}
	}
}