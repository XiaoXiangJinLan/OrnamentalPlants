package com.jinlan.ornplants.block.LeavesBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.block.WeepingBlocks.CrabappleBlock;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.NotNull;

public class UprightCrabappleLeavesBlock extends ModUntintedParticleLeavesBlock {
    public UprightCrabappleLeavesBlock(float leafParticleChance, ParticleOptions leafParticle, Properties properties) {
        super(leafParticleChance, leafParticle, properties);
    }

    @Override
    protected boolean isRandomlyTicking(@NotNull BlockState state) {
        return true;
    }

    @Override
    public void randomTick(@NotNull BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
        super.randomTick(state, level, pos, random);
        if (!level.getBlockState(pos).is(this)) return;

        if (!level.isAreaLoaded(pos, 1)) return;

        if (!state.getValue(BlockStateProperties.PERSISTENT)) {
            BlockPos belowPos = pos.below();
            if (level.isEmptyBlock(belowPos)) {
                int chance = level.getBiome(pos).is(ModTags.Biomes.CRABAPPLE_BEARING) ? 10 : 20;
                if (random.nextInt(chance) == 0) {
                    Direction randomDirection = Direction.Plane.HORIZONTAL.getRandomDirection(random);
                    level.setBlock(belowPos, ModBlocks.CRABAPPLE.get().defaultBlockState()
                            .setValue(CrabappleBlock.FACING, randomDirection), 2);
                }
            }
        }
    }
}
