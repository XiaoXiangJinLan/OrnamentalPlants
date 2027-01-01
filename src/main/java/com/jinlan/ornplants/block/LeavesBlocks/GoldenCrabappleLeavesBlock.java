package com.jinlan.ornplants.block.LeavesBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.block.WeepingBlocks.HangingCrabappleBlock;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class GoldenCrabappleLeavesBlock extends UntintedParticleLeavesBlock implements BonemealableBlock {
    public GoldenCrabappleLeavesBlock(float leafParticleChance, ParticleOptions leafParticle, Properties properties) {
        super(leafParticleChance, leafParticle, properties);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);
        if (!level.getBlockState(pos).is(this)) return;

        if (!level.isAreaLoaded(pos, 1)) return;

        if (!state.getValue(BlockStateProperties.PERSISTENT)) {
            BlockPos belowPos = pos.below();
            if (level.isEmptyBlock(belowPos)) {
                int chance = level.getBiome(pos).is(ModTags.Biomes.CRABAPPLE_BEARING) ? 5 : 10;
                if (random.nextInt(chance) == 0) {
                    Direction randomDirection = Direction.Plane.HORIZONTAL.getRandomDirection(random);
                    level.setBlock(belowPos, ModBlocks.HANGING_GOLDEN_CRABAPPLE.get().defaultBlockState()
                            .setValue(HangingCrabappleBlock.FACING, randomDirection),2);
                }
            }
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        BlockPos belowPos = pos.below();
        return level.isEmptyBlock(belowPos);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos belowPos = pos.below();
        if (level.isEmptyBlock(belowPos)) {
            level.setBlock(belowPos, ModBlocks.HANGING_GOLDEN_CRABAPPLE.get().defaultBlockState(), 2);
        }
    }
}
