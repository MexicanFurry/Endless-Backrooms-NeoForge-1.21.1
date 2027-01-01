package net.mexicanfurry.backrooms.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class RemovableCeilingPanelsBlock extends Block {
	public RemovableCeilingPanelsBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.SCAFFOLDING).strength(1.5f, 1f));
	}
}