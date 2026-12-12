package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import net.minecraft.world.level.block.Block;

public class WhiteWisteriaBlock extends WisteriaBlock {
    public WhiteWisteriaBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Block getBodyBlock() {
        return ModBlocks.WHITE_CHINESE_WISTERIA_PLANT.get();
    }
}
