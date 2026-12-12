package com.jinlan.ornplants.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class ChineseParasolWoodenSwordItem extends Item {
    public ChineseParasolWoodenSwordItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.accept(Component.translatable("tooltip.ornamental_plants.chinese_parasol_wooden_sword.tooltip"));
        super.appendHoverText(stack, context, display, tooltipComponents, tooltipFlag);
    }
}
