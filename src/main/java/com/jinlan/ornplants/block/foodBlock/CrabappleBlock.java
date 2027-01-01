package com.jinlan.ornplants.block.foodBlock;

import com.jinlan.ornplants.item.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class CrabappleBlock extends FruitBlock {
    public static final IntegerProperty COUNTS = IntegerProperty.create("counts", 1, 3);
    public CrabappleBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(COUNTS, 1));
    }

    @Override
    protected IntegerProperty getCountProperty() {
        return COUNTS;
    }

    @Override
    protected Item getFruitItem() {
        return ModItems.CRABAPPLE.get();
    }

    @Override
    protected int getMaxCount() {
        return 3;
    }

    @Override
    protected int getMinCount() {
        return 1;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(COUNTS);
    }
}
