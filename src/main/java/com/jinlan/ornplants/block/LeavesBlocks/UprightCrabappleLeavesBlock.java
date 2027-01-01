package com.jinlan.ornplants.block.LeavesBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.block.WeepingBlocks.HangingCrabappleBlock;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.function.Supplier;

public class UprightCrabappleLeavesBlock extends FruitLeavesBlock {
    public UprightCrabappleLeavesBlock(float leafParticleChance, ParticleOptions leafParticle, Properties properties) {
        super(leafParticleChance, leafParticle, properties);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected Supplier<? extends Block> getFruit() {
        return ModBlocks.HANGING_CRABAPPLE;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);
        if (!level.getBlockState(pos).is(this)) return;

        if (!level.isAreaLoaded(pos, 1)) return;

        if (!state.getValue(BlockStateProperties.PERSISTENT)) {
            BlockPos belowPos = pos.below();
            if (level.isEmptyBlock(belowPos)) {
                int chance = level.getBiome(pos).is(ModTags.Biomes.CRABAPPLE_BEARING) ? 10 : 20;
                if (random.nextInt(chance) == 0) {
                    Direction randomDirection = Direction.Plane.HORIZONTAL.getRandomDirection(random);
                    level.setBlock(belowPos, this.getFruit().get().defaultBlockState()
                            .setValue(HangingCrabappleBlock.FACING, randomDirection), 2);
                }
            }
        }
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos belowPos = pos.below();
        if (level.isEmptyBlock(belowPos)) {
            Direction randomDirection = Direction.Plane.HORIZONTAL.getRandomDirection(random);
            level.setBlock(belowPos, this.getFruit().get().defaultBlockState()
                    .setValue(HangingCrabappleBlock.FACING, randomDirection), 2);
        }
    }
}
