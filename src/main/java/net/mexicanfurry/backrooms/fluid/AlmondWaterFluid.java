package net.mexicanfurry.backrooms.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mexicanfurry.backrooms.init.BackroomsModItems;
import net.mexicanfurry.backrooms.init.BackroomsModFluids;
import net.mexicanfurry.backrooms.init.BackroomsModFluidTypes;
import net.mexicanfurry.backrooms.init.BackroomsModBlocks;

public abstract class AlmondWaterFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> BackroomsModFluidTypes.ALMOND_WATER_TYPE.get(), () -> BackroomsModFluids.ALMOND_WATER.get(), () -> BackroomsModFluids.FLOWING_ALMOND_WATER.get())
			.explosionResistance(100f).tickRate(6).bucket(() -> BackroomsModItems.ALMOND_WATER_BUCKET.get()).block(() -> (LiquidBlock) BackroomsModBlocks.ALMOND_WATER.get());

	private AlmondWaterFluid() {
		super(PROPERTIES);
	}

	public static class Source extends AlmondWaterFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends AlmondWaterFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}