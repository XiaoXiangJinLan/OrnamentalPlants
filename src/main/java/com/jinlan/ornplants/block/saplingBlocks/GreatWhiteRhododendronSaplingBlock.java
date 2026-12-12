package com.jinlan.ornplants.block.saplingBlocks;

import com.jinlan.ornplants.block.tree.ModTreeGrower;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

public class GreatWhiteRhododendronSaplingBlock extends RedAzaleaSaplingBlock {
    public GreatWhiteRhododendronSaplingBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        ModTreeGrower.GREAT_WHITE_RHODODENDRON_TREE.growTree(level, level.getChunkSource().getGenerator(), pos, state, random);
    }
}
