/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mexicanfurry.backrooms.fluid.SomniumMortuorumFluid;
import net.mexicanfurry.backrooms.fluid.NotWaterFluid;
import net.mexicanfurry.backrooms.fluid.GreekFireFluid;
import net.mexicanfurry.backrooms.fluid.AlmondWaterFluid;
import net.mexicanfurry.backrooms.fluid.AlmondMilkFluid;
import net.mexicanfurry.backrooms.BackroomsMod;

public class BackroomsModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, BackroomsMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> NOT_WATER = REGISTRY.register("not_water", NotWaterFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_NOT_WATER = REGISTRY.register("flowing_not_water", NotWaterFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> ALMOND_WATER = REGISTRY.register("almond_water", AlmondWaterFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_ALMOND_WATER = REGISTRY.register("flowing_almond_water", AlmondWaterFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> ALMOND_MILK = REGISTRY.register("almond_milk", AlmondMilkFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_ALMOND_MILK = REGISTRY.register("flowing_almond_milk", AlmondMilkFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> SOMNIUM_MORTUORUM = REGISTRY.register("somnium_mortuorum", SomniumMortuorumFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SOMNIUM_MORTUORUM = REGISTRY.register("flowing_somnium_mortuorum", SomniumMortuorumFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> GREEK_FIRE = REGISTRY.register("greek_fire", GreekFireFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_GREEK_FIRE = REGISTRY.register("flowing_greek_fire", GreekFireFluid.Flowing::new);

	@EventBusSubscriber(Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(NOT_WATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_NOT_WATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(ALMOND_WATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_ALMOND_WATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(ALMOND_MILK.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_ALMOND_MILK.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(SOMNIUM_MORTUORUM.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_SOMNIUM_MORTUORUM.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(GREEK_FIRE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_GREEK_FIRE.get(), RenderType.translucent());
		}
	}
}