package com.jinlan.ornplants.block.WeepingBlocks;

import com.jinlan.ornplants.block.ModBlocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;

public class VersicolorWeepingMeiPlantBlock extends WeepingMeiPlantBlock {
    public VersicolorWeepingMeiPlantBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return (GrowingPlantHeadBlock) ModBlocks.VERSICOLOR_WEEPING_MEI.get();
    }
}
