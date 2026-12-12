package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

public class PinkWeepingMeiBlock extends WeepingMeiBlock {
    public PinkWeepingMeiBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull Block getBodyBlock() {
        return ModBlocks.PINK_WEEPING_MEI_PLANT.get();
    }
}