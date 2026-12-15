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

public class MeiXiangnangItem extends BlockItem {
    private final int effectDuration;
    private final int effectAmplifier;

    public MeiXiangnangItem(Block block, Properties properties, int effectDuration, int effectAmplifier) {
        super(block, properties.useBlockDescriptionPrefix());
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
                    MobEffectInstance currentEffect = livingEntity.getEffect(MobEffects.REGENERATION);
                    MobEffectInstance currentEffect2 = livingEntity.getEffect(MobEffects.STRENGTH);
                    MobEffectInstance currentEffect3 = livingEntity.getEffect(MobEffects.RESISTANCE);
                    MobEffectInstance currentEffect4 = livingEntity.getEffect(MobEffects.HASTE);

                    if (currentEffect == null || currentEffect.getDuration() < 260 ||
                            currentEffect2 == null || currentEffect2.getDuration() < 260 ||
                            currentEffect3 == null || currentEffect3.getDuration() < 260 ||
                            currentEffect4 == null || currentEffect4.getDuration() < 260) {
                        livingEntity.addEffect(new MobEffectInstance(
                                MobEffects.REGENERATION, effectDuration, effectAmplifier));
                        livingEntity.addEffect(new MobEffectInstance(
                                MobEffects.STRENGTH, effectDuration, 0));
                        livingEntity.addEffect(new MobEffectInstance(
                                MobEffects.RESISTANCE, effectDuration, 0));
                        livingEntity.addEffect(new MobEffectInstance(
                                MobEffects.HASTE, effectDuration, 0));
                    }
                }
            }
        }
    }
}
