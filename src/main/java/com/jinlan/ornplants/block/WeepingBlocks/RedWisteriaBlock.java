package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import net.minecraft.world.level.block.Block;

public class RedWisteriaBlock extends WisteriaBlock {
    public RedWisteriaBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Block getBodyBlock() {
        return ModBlocks.RED_CHINESE_WISTERIA_PLANT.get();
    }
}
