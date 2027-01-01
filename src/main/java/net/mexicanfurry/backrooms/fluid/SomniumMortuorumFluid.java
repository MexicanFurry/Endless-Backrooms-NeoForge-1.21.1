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

public abstract class SomniumMortuorumFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> BackroomsModFluidTypes.SOMNIUM_MORTUORUM_TYPE.get(), () -> BackroomsModFluids.SOMNIUM_MORTUORUM.get(),
			() -> BackroomsModFluids.FLOWING_SOMNIUM_MORTUORUM.get()).explosionResistance(100f).tickRate(25).levelDecreasePerBlock(2).slopeFindDistance(5).bucket(() -> BackroomsModItems.SOMNIUM_MORTUORUM_BUCKET.get())
			.block(() -> (LiquidBlock) BackroomsModBlocks.SOMNIUM_MORTUORUM.get());

	private SomniumMortuorumFluid() {
		super(PROPERTIES);
	}

	public static class Source extends SomniumMortuorumFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends SomniumMortuorumFluid {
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