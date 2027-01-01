package net.mexicanfurry.backrooms.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mexicanfurry.backrooms.procedures.AlmondCakeOnBlockRightclickedProcedure;

import com.google.common.collect.ImmutableMap;

public class AlmondCakeBlock extends Block {
	public static final IntegerProperty EAT_CAKE = IntegerProperty.create("eat_cake", 0, 6);
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public AlmondCakeBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.WOOL).strength(0.5f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(EAT_CAKE, 0));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			if (state.getValue(EAT_CAKE) == 0) {
				return box(1, 0, 1, 15, 8, 15);
			} else if (state.getValue(EAT_CAKE) == 1) {
				return box(3, 0, 1, 15, 8, 15);
			} else if (state.getValue(EAT_CAKE) == 2) {
				return box(5, 0, 1, 15, 8, 15);
			} else if (state.getValue(EAT_CAKE) == 3) {
				return box(7, 0, 1, 15, 8, 15);
			} else if (state.getValue(EAT_CAKE) == 4) {
				return box(9, 0, 1, 15, 8, 15);
			} else if (state.getValue(EAT_CAKE) == 5) {
				return box(11, 0, 1, 15, 8, 15);
			} else if (state.getValue(EAT_CAKE) == 6) {
				return box(13, 0, 1, 15, 8, 15);
			}
			return box(1, 0, 1, 15, 8, 15);
		});
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.get(state);
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(EAT_CAKE);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		return state.setValue(EAT_CAKE, 0);
	}

	@Override
	public InteractionResult useWithoutItem(BlockState blockstate, Level world, BlockPos pos, Player entity, BlockHitResult hit) {
		super.useWithoutItem(blockstate, world, pos, entity, hit);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		double hitX = hit.getLocation().x;
		double hitY = hit.getLocation().y;
		double hitZ = hit.getLocation().z;
		Direction direction = hit.getDirection();
		AlmondCakeOnBlockRightclickedProcedure.execute(world, x, y, z, blockstate, entity);
		return InteractionResult.SUCCESS;
	}
}