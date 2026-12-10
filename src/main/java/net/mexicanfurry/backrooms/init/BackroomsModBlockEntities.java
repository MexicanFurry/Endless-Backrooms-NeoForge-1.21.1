/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mexicanfurry.backrooms.block.entity.TheTormentStatueBlockEntity;
import net.mexicanfurry.backrooms.block.entity.FlashlightLightBlockEntity;
import net.mexicanfurry.backrooms.BackroomsMod;

@EventBusSubscriber
public class BackroomsModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, BackroomsMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FlashlightLightBlockEntity>> FLASHLIGHT_LIGHT = register("flashlight_light", BackroomsModBlocks.FLASHLIGHT_LIGHT, FlashlightLightBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TheTormentStatueBlockEntity>> THE_TORMENT_STATUE = register("the_torment_statue", BackroomsModBlocks.THE_TORMENT_STATUE, TheTormentStatueBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, FLASHLIGHT_LIGHT.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, THE_TORMENT_STATUE.get(), SidedInvWrapper::new);
	}
}