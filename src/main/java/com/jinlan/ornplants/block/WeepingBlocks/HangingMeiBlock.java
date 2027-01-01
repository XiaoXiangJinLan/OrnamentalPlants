package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.neoforged.neoforge.common.CommonHooks;
import org.jetbrains.annotations.Nullable;

public class HangingMeiBlock extends HangingPeachBlock {
    public static final BooleanProperty PINK = BooleanProperty.create("pink");
    public HangingMeiBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(PINK, false)
                .setValue(WATERLOGGED, false));
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);

        int age = this.getAge(state);
        boolean isCorrectBiome = level.getBiome(pos).is(ModTags.Biomes.MEI_BEARING);
        if (age < this.getMaxAge()) {
            int growthChance = isCorrectBiome ? 3 : 1;
            boolean shouldGrow = random.nextInt(5) < growthChance;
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
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(PINK);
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
        boolean isPink = isPinkMeiLeaves(aboveState);

        if (state.getValue(PINK) != isPink) {
            level.setBlock(pos, state.setValue(PINK, isPink), 3);
        }
    }

    private boolean isPinkMeiLeaves(BlockState state) {
        return state.is(ModBlocks.PINK_MEI_LEAVES);
    }
}
