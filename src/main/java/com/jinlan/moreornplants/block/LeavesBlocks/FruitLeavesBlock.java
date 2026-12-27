package com.jinlan.moreornplants.block.LeavesBlocks;

import com.jinlan.moreornplants.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class FruitLeavesBlock extends ModLeavesBlock implements BonemealableBlock {
    public FruitLeavesBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader pLevel, BlockPos pPos, BlockState pState, boolean pIsClient) {
        BlockPos belowPos = pPos.below();
        return pLevel.isEmptyBlock(belowPos);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    protected Supplier<? extends Block> getFruit() {
        return ModBlocks.IMMORTAL_PEACH;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos belowPos = pos.below();
        if (level.isEmptyBlock(belowPos)) {
            level.setBlock(belowPos, this.getFruit().get().defaultBlockState(), 2);
        }
    }
}
