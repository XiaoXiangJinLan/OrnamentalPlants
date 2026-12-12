package com.jinlan.ornplants.item.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

public class XiangnangItem extends BlockItem {
    private final int effectDuration; // 效果持续时间（tick）
    private final int effectAmplifier; // 效果等级（0为基础等级）

    public XiangnangItem(Block block, Properties properties, int effectDuration, int effectAmplifier) {
        super(block, properties);
        this.effectDuration = effectDuration;
        this.effectAmplifier = effectAmplifier;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, @Nullable EquipmentSlot slot) {
        super.inventoryTick(stack, level, entity, slot);

        if (entity instanceof LivingEntity livingEntity) {
            boolean isHeld = (slot == EquipmentSlot.MAINHAND || slot == EquipmentSlot.OFFHAND);

            if (entity instanceof Player player) {
                if (!player.isSpectator() && isHeld) {
                    // 给予生命恢复效果，设置为持续效果，duration > 0 会每 tick 刷新
                    MobEffectInstance currentEffect = livingEntity.getEffect(MobEffects.REGENERATION);

                    // 如果还没有效果，或者效果剩余时间少于13秒，则添加新效果
                    if (currentEffect == null || currentEffect.getDuration() < 260) {
                        livingEntity.addEffect(new MobEffectInstance(
                                MobEffects.REGENERATION, effectDuration, effectAmplifier));
                    }
                }
            }
        }
    }
}
