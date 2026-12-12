package com.jinlan.ornplants.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.MoonPhase;

import java.util.function.Consumer;

public class ZhuiyueSwordItem extends Item {
    public ZhuiyueSwordItem(Properties properties) {
        super(properties);
    }

    @Override
    public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);

        Level level = attacker.level();
        MoonPhase phase = level.environmentAttributes()
                .getValue(EnvironmentAttributes.MOON_PHASE, attacker.blockPosition());
        if (attacker.level().isDarkOutside() && phase == MoonPhase.FULL_MOON) {
            int currentDamage = stack.getDamageValue();
            int newDamage = Math.max(0, currentDamage - 99);
            stack.setDamageValue(newDamage);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.accept(Component.translatable("tooltip.ornamental_plants.zhuiyue_sword.tooltip"));
        super.appendHoverText(stack, context, display, tooltipComponents, tooltipFlag);
    }
}
