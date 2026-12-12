package com.jinlan.ornplants.block.foodBlock;

import com.jinlan.ornplants.item.ModItems;
import net.minecraft.world.item.Item;

public class MeiPlateBlock extends PeachPlateBlock{
    public MeiPlateBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Item getFruitItem() {
        return ModItems.MEI.get();
    }
}
