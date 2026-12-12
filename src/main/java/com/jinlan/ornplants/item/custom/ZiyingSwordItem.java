package com.jinlan.ornplants.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class ZiyingSwordItem extends ModRangeSwordItem{
    public ZiyingSwordItem(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline, float attackRangeBonus, Properties properties) {
        super(material, attackDamageBaseline, attackSpeedBaseline, attackRangeBonus, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.accept(Component.translatable("tooltip.ornamental_plants.ziying_sword.tooltip"));
        super.appendHoverText(stack, context, display, tooltipComponents, tooltipFlag);
    }
}
