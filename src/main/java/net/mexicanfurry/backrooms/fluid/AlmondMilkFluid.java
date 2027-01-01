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

public abstract class AlmondMilkFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> BackroomsModFluidTypes.ALMOND_MILK_TYPE.get(), () -> BackroomsModFluids.ALMOND_MILK.get(), () -> BackroomsModFluids.FLOWING_ALMOND_MILK.get())
			.explosionResistance(100f).bucket(() -> BackroomsModItems.ALMOND_MILK_BUCKET.get()).block(() -> (LiquidBlock) BackroomsModBlocks.ALMOND_MILK.get());

	private AlmondMilkFluid() {
		super(PROPERTIES);
	}

	public static class Source extends AlmondMilkFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends AlmondMilkFluid {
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