package net.mexicanfurry.backrooms.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.SoundType;

public class VentilationGrilleBlock extends TrapDoorBlock {
	public VentilationGrilleBlock() {
		super(BlockSetType.STONE, BlockBehaviour.Properties.of().sound(SoundType.METAL).strength(5f, 3f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.BELL));
	}
}