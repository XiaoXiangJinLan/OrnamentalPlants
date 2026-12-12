package com.jinlan.ornplants.block.foodBlock;

import com.jinlan.ornplants.item.ModItems;
import net.minecraft.world.item.Item;

public class GoldenMeiPlateBlock extends PeachPlateBlock{
    public GoldenMeiPlateBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Item getFruitItem() {
        return ModItems.GOLDEN_MEI.get();
    }
}
