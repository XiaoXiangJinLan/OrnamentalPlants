package com.jinlan.ornplants.block.FlowerBlocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TriState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.CommonHooks;

public class LotusBlock extends DoublePlantBlock implements SimpleWaterloggedBlock, BonemealableBlock {
    private static final VoxelShape LOWER_SHAPE = Block.box(2.0D, 0.0D, 2.0D, 14.0D, 16.0D, 14.0D);
    private static final VoxelShape UPPER_SHAPE = Block.box(2.0D, 0.0D, 2.0D, 14.0D, 16.0D, 14.0D);
    public static final BooleanProperty ON_FARMLAND = BooleanProperty.create("on_farmland");
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final IntegerProperty AGE = BlockStateProperties.AGE_3;

    public static final MapCodec<LotusBlock> CODEC = simpleCodec(LotusBlock::new);

    public LotusBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(HALF, DoubleBlockHalf.LOWER)
                .setValue(ON_FARMLAND, false)
                .setValue(WATERLOGGED, true)
                .setValue(AGE, 0));
    }

    @Override
    public MapCodec<LotusBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ON_FARMLAND, WATERLOGGED, AGE);
    }

    protected IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return 3;
    }

    public int getAge(BlockState state) {
        return state.getValue(this.getAgeProperty());
    }

    public final boolean isMaxAge(BlockState state) {
        return this.getAge(state) >= this.getMaxAge();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        FluidState fluidState = context.getLevel().getFluidState(context.getClickedPos());
        BlockPos pos = context.getClickedPos();

        if (pos.getY() < context.getLevel().getMaxY() - 1 &&
                fluidState.is(Fluids.WATER) &&
                fluidState.getAmount() == 8 &&
                context.getLevel().getBlockState(pos.above()).canBeReplaced(context)) {
            boolean onFarmland = context.getLevel().getBlockState(pos.below()).getBlock() instanceof FarmlandBlock;
            return this.defaultBlockState()
                    .setValue(HALF, DoubleBlockHalf.LOWER)
                    .setValue(ON_FARMLAND, onFarmland)
                    .setValue(WATERLOGGED, true)
                    .setValue(AGE, 0);
        }
        return null;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = state.getValue(HALF) == DoubleBlockHalf.LOWER ? LOWER_SHAPE : UPPER_SHAPE;
        return shape.move(state.getOffset(pos));
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            BlockState existingState = level.getBlockState(pos);
            return (existingState.getBlock() == this || existingState.getFluidState().is(Fluids.WATER))
                    && this.isExposed(level, pos.above());
        } else {
            // 上半部分：检查下方是否是荷花的下半部分且含水
            BlockState belowState = level.getBlockState(pos.below());
            return belowState.is(this)
                    && belowState.getValue(HALF) == DoubleBlockHalf.LOWER
                    && belowState.getValue(WATERLOGGED)
                    && this.isExposed(level, pos);
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        // 放置上半部分（强制不含水）
        BlockPos abovePos = pos.above();
        BlockState aboveState = this.defaultBlockState()
                .setValue(HALF, DoubleBlockHalf.UPPER)
                .setValue(ON_FARMLAND, state.getValue(ON_FARMLAND))
                .setValue(WATERLOGGED, false)
                .setValue(AGE, state.getValue(AGE));
        level.setBlock(abovePos, aboveState, 3);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!level.isAreaLoaded(pos, 1)) return;
        int age = this.getAge(state);
        if (age < this.getMaxAge()) {
            float growthSpeed = getGrowthSpeed(state, level, pos);
            if (CommonHooks.canCropGrow(level, pos, state, random.nextInt((int)(25.0F / growthSpeed) + 1) == 0)) {
                int newAge = age + 1;
                growPlant(level, pos, state, newAge);
                CommonHooks.fireCropGrowPost(level, pos, state);
            }
        }
    }

    protected float getGrowthSpeed(BlockState blockState, BlockGetter level, BlockPos pos) {
        float f = 1.0F;
        BlockPos blockpos = pos.below();
        BlockState belowState = level.getBlockState(blockpos);
        TriState soilDecision = belowState.canSustainPlant(level, blockpos, Direction.UP, blockState);
        if (soilDecision.isDefault() ? belowState.getBlock() instanceof FarmlandBlock : soilDecision.isTrue()) {
            if (belowState.isFertile(level, pos)) {
                f = 3.0F;
            }
        }
        return f;
    }

    protected void growPlant(ServerLevel level, BlockPos pos, BlockState state, int newAge) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            // 生长下半部分
            BlockState newState = state.setValue(AGE, newAge);
            level.setBlock(pos, newState, 3);

            // 同时生长上半部分
            BlockPos abovePos = pos.above();
            BlockState aboveState = level.getBlockState(abovePos);
            if (aboveState.is(this)) {
                level.setBlock(abovePos, aboveState.setValue(AGE, newAge), 3);
            }

        } else {
            // 如果是上半部分，生长下半部分
            BlockPos belowPos = pos.below();
            BlockState belowState = level.getBlockState(belowPos);
            if (belowState.is(this)) {
                BlockState newBelowState = belowState.setValue(AGE, newAge);
                level.setBlock(belowPos, newBelowState, 3);
                level.setBlock(pos, state.setValue(AGE, newAge), 3);
            }
        }
    }

    // 确保方块被随机刻更新
    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return !this.isMaxAge(state);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return !this.isMaxAge(state);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        int currentAge = this.getAge(state);
        if (currentAge < this.getMaxAge()) {
            int growth = random.nextInt(2) + 1;
            int newAge = Math.min(currentAge + growth, 3);

            growPlant(level, pos, state, newAge);
        }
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

        if (state.getValue(WATERLOGGED)) {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        if (state.getValue(HALF) == DoubleBlockHalf.LOWER && direction == Direction.DOWN) {
            boolean onFarmland = level.getBlockState(pos.below()).getBlock() instanceof FarmlandBlock;
            if (state.getValue(ON_FARMLAND) != onFarmland) {
                state = state.setValue(ON_FARMLAND, onFarmland);
            }
        }

        if (direction == Direction.DOWN && !state.canSurvive(level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }

        return super.updateShape(state, level, ticks, pos, direction, neighbourPos, neighbourState, random);
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    protected boolean isExposed(LevelReader level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        // 如果是荷花，检查是否含水（上半部分不应含水）
        if (state.is(this)) {
            return !state.getValue(WATERLOGGED);
        }
        // 否则必须是空气
        return level.isEmptyBlock(pos);
    }
}
