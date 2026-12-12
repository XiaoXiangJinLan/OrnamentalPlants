package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;

public class WhiteWisteriaPlantBlock extends WisteriaPlantBlock {
    public WhiteWisteriaPlantBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return (GrowingPlantHeadBlock) ModBlocks.WHITE_CHINESE_WISTERIA.get();
    }
}
