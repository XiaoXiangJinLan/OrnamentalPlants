package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;

public class BlueWisteriaPlantBlock extends WisteriaPlantBlock {
    public BlueWisteriaPlantBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return (GrowingPlantHeadBlock) ModBlocks.BLUE_CHINESE_WISTERIA.get();
    }
}
