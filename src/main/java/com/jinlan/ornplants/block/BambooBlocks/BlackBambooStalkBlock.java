package com.jinlan.ornplants.block.BambooBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BambooLeaves;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class BlackBambooStalkBlock extends BambooStalkBlock {
    private static final Direction[] HORIZONTAL_DIRS = {
            Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST
    };

    public BlackBambooStalkBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 60;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 60;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        var soilDecision = level.getBlockState(pos.below()).canSustainPlant(level, pos.below(), Direction.UP, state);
        if (!soilDecision.isDefault()) return soilDecision.isTrue();
        return level.getBlockState(pos.below()).is(ModTags.Blocks.BLACK_BAMBOO_PLANTABLE_ON);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        if (!context.getLevel().getFluidState(context.getClickedPos()).isEmpty()) {
            return null;
        }

        BlockState belowState = context.getLevel().getBlockState(context.getClickedPos().below());

        if (belowState.is(ModTags.Blocks.BLACK_BAMBOO_PLANTABLE_ON)) {
            if (belowState.is(ModBlocks.BLACK_BAMBOO_SAPLING.get())) {
                return this.defaultBlockState().setValue(AGE, 0);
            } else if (belowState.is(ModBlocks.BLACK_BAMBOO.get())) {
                int age = belowState.getValue(AGE) > 0 ? 1 : 0;
                return this.defaultBlockState().setValue(AGE, age);
            } else {
                BlockState aboveState = context.getLevel().getBlockState(context.getClickedPos().above());
                return aboveState.is(ModBlocks.BLACK_BAMBOO.get()) ?
                        this.defaultBlockState().setValue(AGE, aboveState.getValue(AGE)) :
                        ModBlocks.BLACK_BAMBOO_SAPLING.get().defaultBlockState();
            }
        }

        return null;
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
            RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            ticks.scheduleTick(pos, this, 1);
        }

        if (direction == Direction.UP && neighbourState.is(ModBlocks.BLACK_BAMBOO.get())
                && neighbourState.getValue(AGE) > state.getValue(AGE)) {
            return state.cycle(AGE);
        }

        return super.updateShape(state, level, ticks, pos, direction, neighbourPos, neighbourState, random);
    }

    @Override
    protected void growBamboo(@NotNull BlockState state, Level level, BlockPos pos, @NotNull RandomSource random, int age) {
        BlockState belowState = level.getBlockState(pos.below());
        BlockPos twoBelowPos = pos.below(2);
        BlockState twoBelowState = level.getBlockState(twoBelowPos);
        BambooLeaves leaves = BambooLeaves.NONE;
        if (age >= 1) {
            if (!belowState.is(ModBlocks.BLACK_BAMBOO) || belowState.getValue(LEAVES) == BambooLeaves.NONE) {
                leaves = BambooLeaves.SMALL;
            } else if (belowState.is(ModBlocks.BLACK_BAMBOO) && belowState.getValue(LEAVES) != BambooLeaves.NONE) {
                leaves = BambooLeaves.LARGE;
                if (twoBelowState.is(ModBlocks.BLACK_BAMBOO)) {
                    level.setBlock(pos.below(), belowState.setValue(LEAVES, BambooLeaves.SMALL), 3);
                    level.setBlock(twoBelowPos, twoBelowState.setValue(LEAVES, BambooLeaves.NONE), 3);
                }
            }
        }

        int i = state.getValue(AGE) != 1 && !twoBelowState.is(ModBlocks.BLACK_BAMBOO) ? 0 : 1;
        int j = (age < 11 || !(random.nextFloat() < 0.25F)) && age != 15 ? 0 : 1;
        level.setBlock(pos.above(), this.defaultBlockState().setValue(AGE, i).setValue(LEAVES, leaves).setValue(STAGE, j), 3);
    }

    @Override
    protected int getHeightAboveUpToMax(@NotNull BlockGetter pLevel, @NotNull BlockPos pPos) {
        int i = 0;
        while (i < 16 && pLevel.getBlockState(pPos.above(i + 1)).is(ModBlocks.BLACK_BAMBOO.get())) {
            i++;
        }
        return i;
    }

    @Override
    protected int getHeightBelowUpToMax(@NotNull BlockGetter pLevel, @NotNull BlockPos pPos) {
        int i= 0;
        while (i < 16 && pLevel.getBlockState(pPos.below(i + 1)).is(ModBlocks.BLACK_BAMBOO.get())) {
            i++;
        }
        return i;
    }

    @Override
    public void randomTick(@NotNull BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
        super.randomTick(state, level, pos, random);
        if (level.getBlockState(pos.below()).getBlock() instanceof BambooStalkBlock) {
            return;
        }
        if (random.nextFloat() >= 0.05F) {
            return;
        }
        Direction chosenDir = null;
        int validCount = 0;
        for (Direction dir : HORIZONTAL_DIRS) {
            BlockPos neighborPos = pos.relative(dir);
            BlockState neighborState = level.getBlockState(neighborPos);
            if (neighborState.getBlock() instanceof BambooStalkBlock) {
                return;
            }
            if (neighborState.isAir() || neighborState.canBeReplaced()) {
                BlockState neighborBelow = level.getBlockState(neighborPos.below());
                if (neighborBelow.is(BlockTags.SUPPORTS_VEGETATION) || neighborBelow.is(BlockTags.SAND) ||
                        neighborBelow.is(Blocks.GRAVEL) || neighborBelow.is(Blocks.SUSPICIOUS_GRAVEL)) {
                    validCount++;
                    if (random.nextInt(validCount) == 0) {
                        chosenDir = dir;
                    }
                }
            }
        }
        if (chosenDir == null) {
            return;
        }
        level.setBlock(pos.relative(chosenDir), ModBlocks.BLACK_BAMBOO_SAPLING.get().defaultBlockState().setValue(BlackBambooSaplingBlock.AGE, 0), 3);
    }
}