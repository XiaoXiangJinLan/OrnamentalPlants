package com.jinlan.ornplants.block.LeavesBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.function.Supplier;

public class PinkMeiLeavesBlock extends FruitLeavesBlock {
    public PinkMeiLeavesBlock(float leafParticleChance, ParticleOptions leafParticle, Properties properties) {
        super(leafParticleChance, leafParticle, properties);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected Supplier<? extends Block> getFruit() {
        return ModBlocks.HANGING_MEI;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);
        if (!level.getBlockState(pos).is(this)) return;

        if (!level.isAreaLoaded(pos, 1)) return;

        int distance = state.getValue(BlockStateProperties.DISTANCE);
        if (!state.getValue(BlockStateProperties.PERSISTENT) && (distance == 3 || distance == 5)) {
            BlockPos belowPos = pos.below();
            if (level.isEmptyBlock(belowPos)) {
                int chance = level.getBiome(pos).is(ModTags.Biomes.MEI_BEARING) ? 5 : 10;
                if (random.nextInt(chance) == 0) {
                    level.setBlock(belowPos, this.getFruit().get().defaultBlockState(), 2);
                }
            }
        }
    }
}
