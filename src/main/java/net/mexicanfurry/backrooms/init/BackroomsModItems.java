/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mexicanfurry.backrooms.item.*;
import net.mexicanfurry.backrooms.BackroomsMod;

@EventBusSubscriber
public class BackroomsModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(BackroomsMod.MODID);
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WALLPAPER_ROLL;
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WET_CARPET;
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WALLPAPER_BLOCK;
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WET_CARPET_BLOCK;
	public static final DeferredItem<Item> WOOD_BLOCK;
	public static final DeferredItem<Item> WOOD_STAIRS;
	public static final DeferredItem<Item> WOOD_SLAB;
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WALLPAPER_STAIRS;
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WALLPAPER_SLAB;
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WET_CARPET_STAIRS;
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WET_CARPET_SLAB;
	public static final DeferredItem<Item> FLUORESCENT_LAMP_SHARD;
	public static final DeferredItem<Item> FLUORESCENT_LAMP;
	public static final DeferredItem<Item> LEVEL_0_CEILING;
	public static final DeferredItem<Item> LEVEL_0_YELLOW_WALLPAPER_BLOCK_BASE;
	public static final DeferredItem<Item> WOOD_BOARDS;
	public static final DeferredItem<Item> FLASHLIGHT_OFF;
	public static final DeferredItem<Item> FLASHLIGHT_ON;
	public static final DeferredItem<Item> BATTERY;
	public static final DeferredItem<Item> FLASHLIGHT_LIGHT;
	public static final DeferredItem<Item> NOT_WATER_BOTTLE;
	public static final DeferredItem<Item> NOT_WATER_BUCKET;
	public static final DeferredItem<Item> LEVEL_0_MANILA_WALLPAPER_BLOCK;
	public static final DeferredItem<Item> LEVEL_0_MANILA_WALLPAPER_STAIRS;
	public static final DeferredItem<Item> LEVEL_0_MANILA_WALLPAPER_SLAB;
	public static final DeferredItem<Item> LEVEL_0_MANILA_WALLPAPER_ROLL;
	public static final DeferredItem<Item> LEVEL_0_MANILA_WALLPAPER_BLOCK_1;
	public static final DeferredItem<Item> LEVEL_0_MANILA_WALLPAPER_BLOCK_2;
	public static final DeferredItem<Item> LEVEL_0_MANILA_WALLPAPER_ROLL_1;
	public static final DeferredItem<Item> LEVEL_0_RED_WALLPAPER_BLOCK;
	public static final DeferredItem<Item> LEVEL_0_RED_CARPET_BLOCK;
	public static final DeferredItem<Item> LEVEL_0_RED_WALLPAPER_ROLL;
	public static final DeferredItem<Item> LEVEL_0_RED_WALLPAPER_STAIRS;
	public static final DeferredItem<Item> LEVEL_0_RED_WALLPAPER_SLAB;
	public static final DeferredItem<Item> LEVEL_0_RED_CARPET_STAIRS;
	public static final DeferredItem<Item> LEVEL_0_RED_CARPET_SLAB;
	public static final DeferredItem<Item> LEVEL_0_RED_CARPET;
	public static final DeferredItem<Item> LEVEL_0_MUSIC_DISC;
	public static final DeferredItem<Item> VINYL_WOOD_BLOCK;
	public static final DeferredItem<Item> VINYL_WOOD_STAIRS;
	public static final DeferredItem<Item> VINYL_WOOD_SLAB;
	public static final DeferredItem<Item> WHITE_DRYWALL_BLOCK;
	public static final DeferredItem<Item> WHITE_DRYWALL_STAIRS;
	public static final DeferredItem<Item> WHITE_DRYWALL_SLAB;
	public static final DeferredItem<Item> REMOVABLE_CEILING_PANELS;
	public static final DeferredItem<Item> LEVEL_0_OFFICE_FLUORESCENT_LAMP;
	public static final DeferredItem<Item> LEVEL_0_MUSIC_DISC_1;
	public static final DeferredItem<Item> POWDERED_PLASTER;
	public static final DeferredItem<Item> PLASTER_PASTE;
	public static final DeferredItem<Item> LEVEL_0_MANILA_ROOM_MUSIC_DISC;
	public static final DeferredItem<Item> LEVEL_0_RED_ROOMS_MUSIC_DISC;
	public static final DeferredItem<Item> LEVEL_0_THE_OFFICE_MUSIC_DISC;
	public static final DeferredItem<Item> THE_TORMENT_STATUE;
	public static final DeferredItem<Item> CROSS_NECKLACE;
	public static final DeferredItem<Item> LEVEL_0_THE_TORMENT_MUSIC_DISC;
	public static final DeferredItem<Item> MEG_LEVEL_0_BOOK;
	public static final DeferredItem<Item> IMBH_BASIC_SURVIVAL_GUIDE;
	public static final DeferredItem<Item> MEG_MANILA_ROOM_BOOK;
	public static final DeferredItem<Item> MEG_RED_ROOMS_BOOK;
	public static final DeferredItem<Item> MEG_THE_TORMENT_BOOK;
	public static final DeferredItem<Item> MEG_OFFICE_BOOK;
	static {
		LEVEL_0_YELLOW_WALLPAPER_ROLL = REGISTRY.register("level_0_yellow_wallpaper_roll", Level0YellowWallpaperRollItem::new);
		LEVEL_0_YELLOW_WET_CARPET = REGISTRY.register("level_0_yellow_wet_carpet", Level0YellowWetCarpetItem::new);
		LEVEL_0_YELLOW_WALLPAPER_BLOCK = block(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_BLOCK);
		LEVEL_0_YELLOW_WET_CARPET_BLOCK = block(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_BLOCK);
		WOOD_BLOCK = block(BackroomsModBlocks.WOOD_BLOCK);
		WOOD_STAIRS = block(BackroomsModBlocks.WOOD_STAIRS);
		WOOD_SLAB = block(BackroomsModBlocks.WOOD_SLAB);
		LEVEL_0_YELLOW_WALLPAPER_STAIRS = block(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_STAIRS);
		LEVEL_0_YELLOW_WALLPAPER_SLAB = block(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_SLAB);
		LEVEL_0_YELLOW_WET_CARPET_STAIRS = block(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_STAIRS);
		LEVEL_0_YELLOW_WET_CARPET_SLAB = block(BackroomsModBlocks.LEVEL_0_YELLOW_WET_CARPET_SLAB);
		FLUORESCENT_LAMP_SHARD = REGISTRY.register("fluorescent_lamp_shard", FluorescentLampShardItem::new);
		FLUORESCENT_LAMP = block(BackroomsModBlocks.FLUORESCENT_LAMP);
		LEVEL_0_CEILING = block(BackroomsModBlocks.LEVEL_0_CEILING);
		LEVEL_0_YELLOW_WALLPAPER_BLOCK_BASE = block(BackroomsModBlocks.LEVEL_0_YELLOW_WALLPAPER_BLOCK_BASE);
		WOOD_BOARDS = block(BackroomsModBlocks.WOOD_BOARDS);
		FLASHLIGHT_OFF = REGISTRY.register("flashlight_off", FlashlightOffItem::new);
		FLASHLIGHT_ON = REGISTRY.register("flashlight_on", FlashlightOnItem::new);
		BATTERY = REGISTRY.register("battery", BatteryItem::new);
		FLASHLIGHT_LIGHT = block(BackroomsModBlocks.FLASHLIGHT_LIGHT, new Item.Properties().rarity(Rarity.RARE));
		NOT_WATER_BOTTLE = REGISTRY.register("not_water_bottle", NotWaterBottleItem::new);
		NOT_WATER_BUCKET = REGISTRY.register("not_water_bucket", NotWaterItem::new);
		LEVEL_0_MANILA_WALLPAPER_BLOCK = block(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_BLOCK);
		LEVEL_0_MANILA_WALLPAPER_STAIRS = block(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_STAIRS);
		LEVEL_0_MANILA_WALLPAPER_SLAB = block(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_SLAB);
		LEVEL_0_MANILA_WALLPAPER_ROLL = REGISTRY.register("level_0_manila_wallpaper_roll", Level0ManilaWallpaperRollItem::new);
		LEVEL_0_MANILA_WALLPAPER_BLOCK_1 = block(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_BLOCK_1);
		LEVEL_0_MANILA_WALLPAPER_BLOCK_2 = block(BackroomsModBlocks.LEVEL_0_MANILA_WALLPAPER_BLOCK_2);
		LEVEL_0_MANILA_WALLPAPER_ROLL_1 = REGISTRY.register("level_0_manila_wallpaper_roll_1", Level0ManilaWallpaperRoll1Item::new);
		LEVEL_0_RED_WALLPAPER_BLOCK = block(BackroomsModBlocks.LEVEL_0_RED_WALLPAPER_BLOCK);
		LEVEL_0_RED_CARPET_BLOCK = block(BackroomsModBlocks.LEVEL_0_RED_CARPET_BLOCK);
		LEVEL_0_RED_WALLPAPER_ROLL = REGISTRY.register("level_0_red_wallpaper_roll", Level0RedWallpaperRollItem::new);
		LEVEL_0_RED_WALLPAPER_STAIRS = block(BackroomsModBlocks.LEVEL_0_RED_WALLPAPER_STAIRS);
		LEVEL_0_RED_WALLPAPER_SLAB = block(BackroomsModBlocks.LEVEL_0_RED_WALLPAPER_SLAB);
		LEVEL_0_RED_CARPET_STAIRS = block(BackroomsModBlocks.LEVEL_0_RED_CARPET_STAIRS);
		LEVEL_0_RED_CARPET_SLAB = block(BackroomsModBlocks.LEVEL_0_RED_CARPET_SLAB);
		LEVEL_0_RED_CARPET = REGISTRY.register("level_0_red_carpet", Level0RedCarpetItem::new);
		LEVEL_0_MUSIC_DISC = REGISTRY.register("level_0_music_disc", Level0MusicDiscItem::new);
		VINYL_WOOD_BLOCK = block(BackroomsModBlocks.VINYL_WOOD_BLOCK);
		VINYL_WOOD_STAIRS = block(BackroomsModBlocks.VINYL_WOOD_STAIRS);
		VINYL_WOOD_SLAB = block(BackroomsModBlocks.VINYL_WOOD_SLAB);
		WHITE_DRYWALL_BLOCK = block(BackroomsModBlocks.WHITE_DRYWALL_BLOCK);
		WHITE_DRYWALL_STAIRS = block(BackroomsModBlocks.WHITE_DRYWALL_STAIRS);
		WHITE_DRYWALL_SLAB = block(BackroomsModBlocks.WHITE_DRYWALL_SLAB);
		REMOVABLE_CEILING_PANELS = block(BackroomsModBlocks.REMOVABLE_CEILING_PANELS);
		LEVEL_0_OFFICE_FLUORESCENT_LAMP = block(BackroomsModBlocks.LEVEL_0_OFFICE_FLUORESCENT_LAMP);
		LEVEL_0_MUSIC_DISC_1 = REGISTRY.register("level_0_music_disc_1", Level0MusicDisc1Item::new);
		POWDERED_PLASTER = REGISTRY.register("powdered_plaster", PowderedPlasterItem::new);
		PLASTER_PASTE = REGISTRY.register("plaster_paste", PlasterPasteItem::new);
		LEVEL_0_MANILA_ROOM_MUSIC_DISC = REGISTRY.register("level_0_manila_room_music_disc", Level0ManilaRoomMusicDiscItem::new);
		LEVEL_0_RED_ROOMS_MUSIC_DISC = REGISTRY.register("level_0_red_rooms_music_disc", Level0RedRoomsMusicDiscItem::new);
		LEVEL_0_THE_OFFICE_MUSIC_DISC = REGISTRY.register("level_0_the_office_music_disc", Level0TheOfficeMusicDiscItem::new);
		THE_TORMENT_STATUE = block(BackroomsModBlocks.THE_TORMENT_STATUE, new Item.Properties().stacksTo(1).rarity(Rarity.RARE));
		CROSS_NECKLACE = REGISTRY.register("cross_necklace", CrossNecklaceItem::new);
		LEVEL_0_THE_TORMENT_MUSIC_DISC = REGISTRY.register("level_0_the_torment_music_disc", Level0TheTormentMusicDiscItem::new);
		MEG_LEVEL_0_BOOK = REGISTRY.register("meg_level_0_book", MEGLevel0BookItem::new);
		IMBH_BASIC_SURVIVAL_GUIDE = REGISTRY.register("imbh_basic_survival_guide", IMBHBasicSurvivalGuideItem::new);
		MEG_MANILA_ROOM_BOOK = REGISTRY.register("meg_manila_room_book", MEGManilaRoomBookItem::new);
		MEG_RED_ROOMS_BOOK = REGISTRY.register("meg_red_rooms_book", MEGRedRoomsBookItem::new);
		MEG_THE_TORMENT_BOOK = REGISTRY.register("meg_the_torment_book", MEGTheTormentBookItem::new);
		MEG_OFFICE_BOOK = REGISTRY.register("meg_office_book", MEGOfficeBookItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), NOT_WATER_BUCKET.get());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}