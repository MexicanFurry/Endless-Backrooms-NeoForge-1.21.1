package net.mexicanfurry.backrooms.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class DeepslateSomniumMortuorumOreBlock extends Block {
	public DeepslateSomniumMortuorumOreBlock() {
		super(BlockBehaviour.Properties.of().strength(1.5f, 1.7230475325f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}