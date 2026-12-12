package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import net.minecraft.world.level.block.Block;

public class BlueWisteriaBlock extends WisteriaBlock {
    public BlueWisteriaBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Block getBodyBlock() {
        return ModBlocks.BLUE_CHINESE_WISTERIA_PLANT.get();
    }
}
