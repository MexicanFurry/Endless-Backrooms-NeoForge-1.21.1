/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

import net.mexicanfurry.backrooms.fluid.types.SomniumMortuorumFluidType;
import net.mexicanfurry.backrooms.fluid.types.NotWaterFluidType;
import net.mexicanfurry.backrooms.fluid.types.GreekFireFluidType;
import net.mexicanfurry.backrooms.fluid.types.AlmondWaterFluidType;
import net.mexicanfurry.backrooms.fluid.types.AlmondMilkFluidType;
import net.mexicanfurry.backrooms.BackroomsMod;

public class BackroomsModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, BackroomsMod.MODID);
	public static final DeferredHolder<FluidType, FluidType> NOT_WATER_TYPE = REGISTRY.register("not_water", NotWaterFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> ALMOND_WATER_TYPE = REGISTRY.register("almond_water", AlmondWaterFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> ALMOND_MILK_TYPE = REGISTRY.register("almond_milk", AlmondMilkFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> SOMNIUM_MORTUORUM_TYPE = REGISTRY.register("somnium_mortuorum", SomniumMortuorumFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> GREEK_FIRE_TYPE = REGISTRY.register("greek_fire", GreekFireFluidType::new);
}