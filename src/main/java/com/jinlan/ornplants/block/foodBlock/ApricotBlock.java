package com.jinlan.ornplants.block.foodBlock;

import com.jinlan.ornplants.item.ModItems;
import net.minecraft.world.item.Item;

public class ApricotBlock extends PeachBlock {
    public ApricotBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected Item getFruitItem() {
        return ModItems.CLOUD_APRICOT.get();
    }
}
