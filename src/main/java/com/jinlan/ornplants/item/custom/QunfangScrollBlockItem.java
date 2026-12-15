package com.jinlan.ornplants.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;

public class QunfangScrollBlockItem extends BlockItem {
    public QunfangScrollBlockItem(Block pBlock, Properties pProperties) {
        super(pBlock, pProperties.useBlockDescriptionPrefix());
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.accept(Component.translatable("tooltip.ornamental_plants.qunfang_scroll.tooltip"));
        super.appendHoverText(stack, context, display, tooltipComponents, tooltipFlag);
    }
}
