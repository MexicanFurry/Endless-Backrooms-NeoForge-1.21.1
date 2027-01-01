package net.mexicanfurry.backrooms.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mexicanfurry.backrooms.procedures.SomniumMortuorumDustPlayerFinishesUsingItemProcedure;
import net.mexicanfurry.backrooms.init.BackroomsModFluids;

public class SomniumMortuorumBlock extends LiquidBlock {
	public SomniumMortuorumBlock() {
		super(BackroomsModFluids.SOMNIUM_MORTUORUM.get(), BlockBehaviour.Properties.of().mapColor(MapColor.FIRE).strength(100f).noCollission().noLootTable().liquid().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable());
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
		return true;
	}

	@Override
	public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity) {
		super.entityInside(blockstate, world, pos, entity);
		SomniumMortuorumDustPlayerFinishesUsingItemProcedure.execute(entity);
	}
}