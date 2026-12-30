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
	public static final DeferredItem<Item> ALMONDS;
	public static final DeferredItem<Item> METALIC_BOTTLE;
	public static final DeferredItem<Item> GREY_ALMOND_WATER;
	public static final DeferredItem<Item> GREEN_ALMOND_WATER;
	public static final DeferredItem<Item> RED_ALMOND_WATER;
	public static final DeferredItem<Item> BLUE_ALMOND_WATER;
	public static final DeferredItem<Item> ALTERED_ALMOND_WATER;
	public static final DeferredItem<Item> EXPIRED_ALMOND_WATER;
	public static final DeferredItem<Item> LARGE_GLASS_WATER;
	public static final DeferredItem<Item> ALMOND_WATER_VICTORIAS_KITCHEN;
	public static final DeferredItem<Item> ALMOND_WATER_BUCKET;
	public static final DeferredItem<Item> ALMOND_CAKE_SLICE;
	public static final DeferredItem<Item> ALMOND_CAKE;
	public static final DeferredItem<Item> ALMOND_COFFEE;
	public static final DeferredItem<Item> ALMOND_ANTIVENOM;
	public static final DeferredItem<Item> WARNYS_ALMOND_CANDY;
	public static final DeferredItem<Item> ALMOND_CRUSTED_COD_FILET;
	public static final DeferredItem<Item> ALMOND_CRUSTED_SALMON_FILET;
	public static final DeferredItem<Item> ALMOND_CUPCAKE;
	public static final DeferredItem<Item> ALMOND_JELLY;
	public static final DeferredItem<Item> ALMOND_SODA;
	public static final DeferredItem<Item> ALMOND_TEA;
	public static final DeferredItem<Item> ALMOND_TOOTHPASTE;
	public static final DeferredItem<Item> ALMOND_WINE;
	public static final DeferredItem<Item> ALMOND_RUM;
	public static final DeferredItem<Item> ALMOND_CORP_NRG;
	public static final DeferredItem<Item> MASKED_INK;
	public static final DeferredItem<Item> ALMOND_MILK_BUCKET;
	public static final DeferredItem<Item> ALMOND_MILK_BOTTLE;
	public static final DeferredItem<Item> ALMOND_DEW;
	public static final DeferredItem<Item> ALMOND_DEW_GEL;
	public static final DeferredItem<Item> TOOTHBRUSH;
	public static final DeferredItem<Item> ALOM_WOTOR;
	public static final DeferredItem<Item> LEVEL_0_KEY;
	public static final DeferredItem<Item> VENTILATION;
	public static final DeferredItem<Item> VENTILATION_GRILLE;
	public static final DeferredItem<Item> NULL_GLASS;
	public static final DeferredItem<Item> PERCENTAGE_METER;
	public static final DeferredItem<Item> SOMNIUM_MORTUORUM_DUST;
	public static final DeferredItem<Item> SOMNIUM_MORTUORUM_ORE;
	public static final DeferredItem<Item> SOMNIUM_MORTUORUM_BLOCK;
	public static final DeferredItem<Item> DEEPSLATE_SOMNIUM_MORTUORUM_ORE;
	public static final DeferredItem<Item> SOMNIUM_MORTUORUM_BOTTLE;
	public static final DeferredItem<Item> SOMNIUM_MORTUORUM_BUCKET;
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
		ALMONDS = REGISTRY.register("almonds", AlmondsItem::new);
		METALIC_BOTTLE = REGISTRY.register("metalic_bottle", MetalicBottleItem::new);
		GREY_ALMOND_WATER = REGISTRY.register("grey_almond_water", GreyAlmondWaterItem::new);
		GREEN_ALMOND_WATER = REGISTRY.register("green_almond_water", GreenAlmondWaterItem::new);
		RED_ALMOND_WATER = REGISTRY.register("red_almond_water", RedAlmondWaterItem::new);
		BLUE_ALMOND_WATER = REGISTRY.register("blue_almond_water", BlueAlmondWaterItem::new);
		ALTERED_ALMOND_WATER = REGISTRY.register("altered_almond_water", AlteredAlmondWaterItem::new);
		EXPIRED_ALMOND_WATER = REGISTRY.register("expired_almond_water", ExpiredAlmondWaterItem::new);
		LARGE_GLASS_WATER = REGISTRY.register("large_glass_water", LargeGlassWaterItem::new);
		ALMOND_WATER_VICTORIAS_KITCHEN = REGISTRY.register("almond_water_victorias_kitchen", AlmondWaterVictoriasKitchenItem::new);
		ALMOND_WATER_BUCKET = REGISTRY.register("almond_water_bucket", AlmondWaterItem::new);
		ALMOND_CAKE_SLICE = REGISTRY.register("almond_cake_slice", AlmondCakeSliceItem::new);
		ALMOND_CAKE = block(BackroomsModBlocks.ALMOND_CAKE);
		ALMOND_COFFEE = REGISTRY.register("almond_coffee", AlmondCoffeeItem::new);
		ALMOND_ANTIVENOM = REGISTRY.register("almond_antivenom", AlmondAntivenomItem::new);
		WARNYS_ALMOND_CANDY = REGISTRY.register("warnys_almond_candy", WarnysAlmondCandyItem::new);
		ALMOND_CRUSTED_COD_FILET = REGISTRY.register("almond_crusted_cod_filet", AlmondCrustedCodFiletItem::new);
		ALMOND_CRUSTED_SALMON_FILET = REGISTRY.register("almond_crusted_salmon_filet", AlmondCrustedSalmonFiletItem::new);
		ALMOND_CUPCAKE = REGISTRY.register("almond_cupcake", AlmondCupcakeItem::new);
		ALMOND_JELLY = REGISTRY.register("almond_jelly", AlmondJellyItem::new);
		ALMOND_SODA = REGISTRY.register("almond_soda", AlmondSodaItem::new);
		ALMOND_TEA = REGISTRY.register("almond_tea", AlmondTeaItem::new);
		ALMOND_TOOTHPASTE = REGISTRY.register("almond_toothpaste", AlmondToothpasteItem::new);
		ALMOND_WINE = REGISTRY.register("almond_wine", AlmondWineItem::new);
		ALMOND_RUM = REGISTRY.register("almond_rum", AlmondRumItem::new);
		ALMOND_CORP_NRG = REGISTRY.register("almond_corp_nrg", AlmondCorpNRGItem::new);
		MASKED_INK = REGISTRY.register("masked_ink", MaskedInkItem::new);
		ALMOND_MILK_BUCKET = REGISTRY.register("almond_milk_bucket", AlmondMilkItem::new);
		ALMOND_MILK_BOTTLE = REGISTRY.register("almond_milk_bottle", AlmondMilkBottleItem::new);
		ALMOND_DEW = block(BackroomsModBlocks.ALMOND_DEW);
		ALMOND_DEW_GEL = REGISTRY.register("almond_dew_gel", AlmondDewGelItem::new);
		TOOTHBRUSH = REGISTRY.register("toothbrush", ToothbrushItem::new);
		ALOM_WOTOR = REGISTRY.register("alom_wotor", AlomWotorItem::new);
		LEVEL_0_KEY = REGISTRY.register("level_0_key", Level0KeyItem::new);
		VENTILATION = block(BackroomsModBlocks.VENTILATION);
		VENTILATION_GRILLE = block(BackroomsModBlocks.VENTILATION_GRILLE);
		NULL_GLASS = block(BackroomsModBlocks.NULL_GLASS);
		PERCENTAGE_METER = REGISTRY.register("percentage_meter", PercentageMeterItem::new);
		SOMNIUM_MORTUORUM_DUST = REGISTRY.register("somnium_mortuorum_dust", SomniumMortuorumDustItem::new);
		SOMNIUM_MORTUORUM_ORE = block(BackroomsModBlocks.SOMNIUM_MORTUORUM_ORE);
		SOMNIUM_MORTUORUM_BLOCK = block(BackroomsModBlocks.SOMNIUM_MORTUORUM_BLOCK);
		DEEPSLATE_SOMNIUM_MORTUORUM_ORE = block(BackroomsModBlocks.DEEPSLATE_SOMNIUM_MORTUORUM_ORE);
		SOMNIUM_MORTUORUM_BOTTLE = REGISTRY.register("somnium_mortuorum_bottle", SomniumMortuorumBottleItem::new);
		SOMNIUM_MORTUORUM_BUCKET = REGISTRY.register("somnium_mortuorum_bucket", SomniumMortuorumItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), NOT_WATER_BUCKET.get());
		event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), ALMOND_WATER_BUCKET.get());
		event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), ALMOND_MILK_BUCKET.get());
		event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), SOMNIUM_MORTUORUM_BUCKET.get());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}