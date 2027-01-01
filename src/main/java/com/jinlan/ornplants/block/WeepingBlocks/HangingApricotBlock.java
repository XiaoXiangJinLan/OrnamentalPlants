package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.CommonHooks;

public class HangingApricotBlock extends HangingPeachBlock {
    public HangingApricotBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);

        int age = this.getAge(state);
        boolean isCorrectBiome = level.getBiome(pos).is(ModTags.Biomes.APRICOT_BEARING);
        if (age < this.getMaxAge()) {
            int growthChance = isCorrectBiome ? 5 : 1;
            boolean shouldGrow = random.nextInt(12) < growthChance;
            if (CommonHooks.canCropGrow(level, pos, state, shouldGrow)) {
                level.setBlock(pos, state.setValue(AGE, age + 1), 3);
                CommonHooks.fireCropGrowPost(level, pos, state);
            }
        }
    }
}
