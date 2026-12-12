package com.jinlan.ornplants.block.BambooBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.item.ModItems;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BambooSaplingBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BambooLeaves;

public class BlackBambooSaplingBlock extends BambooSaplingBlock {
    public BlackBambooSaplingBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        var soilDecision = level.getBlockState(pos.below()).canSustainPlant(level, pos.below(), Direction.UP, state);
        if (!soilDecision.isDefault()) return soilDecision.isTrue();
        return level.getBlockState(pos.below()).is(ModTags.Blocks.BLACK_BAMBOO_PLANTABLE_ON);
    }

    @Override
    protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
        return new ItemStack(ModItems.BLACK_BAMBOO.get());
    }

    @Override
    public BlockState updateShape(
            BlockState state,
            LevelReader level,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction direction,
            BlockPos neighbourPos,
            BlockState neighbourState,
            RandomSource random
    ) {
        if (!state.canSurvive(level, pos)) {
            return Blocks.AIR.defaultBlockState();
        } else {
            if (direction == Direction.UP && neighbourState.is(ModBlocks.BLACK_BAMBOO.get())) {
                return ModBlocks.BLACK_BAMBOO.get().defaultBlockState();
            }
            return super.updateShape(state, level, ticks, pos, direction, neighbourPos, neighbourState, random);
        }
    }

    @Override
    protected void growBamboo(Level level, BlockPos pos) {
        level.setBlock(pos.above(), ModBlocks.BLACK_BAMBOO.get().defaultBlockState().setValue(MottledBambooStalkBlock.LEAVES, BambooLeaves.SMALL), 3);
    }
}