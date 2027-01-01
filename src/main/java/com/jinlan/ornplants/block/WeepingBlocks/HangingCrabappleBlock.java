package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.neoforged.neoforge.common.CommonHooks;

import javax.annotation.Nullable;

public class HangingCrabappleBlock extends HangingPeachBlock {
    public static final BooleanProperty WHITE = BooleanProperty.create("white");
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public HangingCrabappleBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(WHITE, false)
                .setValue(FACING, Direction.NORTH)
                .setValue(WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(WHITE, FACING);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state != null) {
            return state.setValue(FACING, context.getHorizontalDirection().getOpposite());
        }
        return null;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);

        int age = this.getAge(state);
        if (age < this.getMaxAge()) {
            int chance = level.getBiome(pos).is(ModTags.Biomes.CRABAPPLE_BEARING) ? 20 : 40;
            boolean shouldGrow = random.nextInt(chance) == 0;
            if (CommonHooks.canCropGrow(level, pos, state, shouldGrow)) {
                level.setBlock(pos, state.setValue(AGE, age + 1), 3);
                CommonHooks.fireCropGrowPost(level, pos, state);
            }
        }
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState state1, boolean isMoving) {
        super.onPlace(state, level, pos, state1, isMoving);
        updateState(level, pos, state);
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        super.neighborChanged(state, level, pos, block, orientation, movedByPiston);
        updateState(level, pos, state);
    }

    private void updateState(Level level, BlockPos pos, BlockState state) {
        BlockPos abovePos = pos.above();
        BlockState aboveState = level.getBlockState(abovePos);
        boolean isWhite = isWhiteCrabappleLeaves(aboveState);

        if (state.getValue(WHITE) != isWhite) {
            level.setBlock(pos, state.setValue(WHITE, isWhite), 3);
        }
    }

    private boolean isWhiteCrabappleLeaves(BlockState state) {
        return state.is(ModBlocks.WHITE_CRABAPPLE_LEAVES);
    }
}
