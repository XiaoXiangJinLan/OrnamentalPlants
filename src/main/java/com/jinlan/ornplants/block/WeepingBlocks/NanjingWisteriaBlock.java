package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import net.minecraft.world.level.block.Block;

public class NanjingWisteriaBlock extends WisteriaBlock {
    public NanjingWisteriaBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Block getBodyBlock() {
        return ModBlocks.NANJING_WISTERIA_PLANT.get();
    }
}
