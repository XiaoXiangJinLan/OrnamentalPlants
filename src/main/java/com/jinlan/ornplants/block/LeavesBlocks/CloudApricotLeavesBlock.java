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

public class CloudApricotLeavesBlock extends FruitLeavesBlock {
    public CloudApricotLeavesBlock(float leafParticleChance, ParticleOptions leafParticle, Properties properties) {
        super(leafParticleChance, leafParticle, properties);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected Supplier<? extends Block> getFruit() {
        return ModBlocks.HANGING_CLOUD_APRICOT;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);
        if (!level.getBlockState(pos).is(this)) return;

        if (!level.isAreaLoaded(pos, 1)) return;

        if (!state.getValue(BlockStateProperties.PERSISTENT)) {
            BlockPos belowPos = pos.below();
            if (level.isEmptyBlock(belowPos)) {
                int chance = level.getBiome(pos).is(ModTags.Biomes.APRICOT_BEARING) ? 12 : 60;
                if (random.nextInt(chance) == 0) {
                    level.setBlock(belowPos, this.getFruit().get().defaultBlockState(), 2);
                }
            }
        }
    }
}
