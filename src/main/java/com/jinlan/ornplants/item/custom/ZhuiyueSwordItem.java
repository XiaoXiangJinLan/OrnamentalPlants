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
        if (!level.isDarkOutside()) {
            return;
        }
        MoonPhase phase = level.environmentAttributes()
                .getValue(EnvironmentAttributes.MOON_PHASE, attacker.blockPosition());
        int repair = switch (phase) {
            case FULL_MOON -> 100;
            case WANING_GIBBOUS, WAXING_GIBBOUS -> 51;
            case THIRD_QUARTER, FIRST_QUARTER -> 11;
            case WANING_CRESCENT, WAXING_CRESCENT -> 1;
            case NEW_MOON -> 0;
        };
        if (repair > 0) {
            int currentDamage = stack.getDamageValue();
            stack.setDamageValue(Math.max(0, currentDamage - repair));
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.accept(Component.translatable("tooltip.ornamental_plants.zhuiyue_sword.tooltip"));
    }
}
