package com.jinlan.ornplants.block.foodBlock;

import com.jinlan.ornplants.item.ModItems;
import net.minecraft.world.item.Item;

public class ApricotPlateBlock extends PeachPlateBlock{
    public ApricotPlateBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Item getFruitItem() {
        return ModItems.CLOUD_APRICOT.get();
    }
}
