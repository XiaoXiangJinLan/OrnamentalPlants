package com.jinlan.ornplants.block.foodBlock;

import com.jinlan.ornplants.item.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class PeachBlock extends FruitBlock {
    public static final IntegerProperty COUNTS = IntegerProperty.create("counts", 1, 4);
    public PeachBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(COUNTS, 1));
    }

    @Override
    protected IntegerProperty getCountProperty() {
        return COUNTS;
    }

    @Override
    protected Item getFruitItem() {
        return ModItems.IMMORTAL_PEACH.get();
    }

    @Override
    protected int getMaxCount() {
        return 4;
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
