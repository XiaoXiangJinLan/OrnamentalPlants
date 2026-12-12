package com.jinlan.ornplants.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.RemoveStatusEffectsConsumeEffect;

import java.util.List;

public class ModConsumables {
    public static final Consumable PEELED_BAMBOO_SHOOTS = defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 300, 0), 0.8F))
            .build();
    public static final Consumable ENCHANTED_GOLDEN_CRABAPPLE = defaultFood()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            List.of(
                                    new MobEffectInstance(MobEffects.REGENERATION, 400, 2),
                                    new MobEffectInstance(MobEffects.RESISTANCE, 3000, 1),
                                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 3000, 0),
                                    new MobEffectInstance(MobEffects.WATER_BREATHING, 3000, 0),
                                    new MobEffectInstance(MobEffects.ABSORPTION, 1800, 4)
                            )
                    )
            )
            .build();
    public static final Consumable GOLDEN_CRABAPPLE = defaultFood()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            List.of(
                                    new MobEffectInstance(MobEffects.REGENERATION, 100, 2),
                                    new MobEffectInstance(MobEffects.WATER_BREATHING, 3000, 0),
                                    new MobEffectInstance(MobEffects.ABSORPTION, 1800, 1)
                            )
                    )
            )
            .build();
    public static final Consumable PEACH = defaultFood()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            List.of(
                                    new MobEffectInstance(MobEffects.JUMP_BOOST, 160, 1),
                                    new MobEffectInstance(MobEffects.SLOW_FALLING, 100, 0),
                                    new MobEffectInstance(MobEffects.ABSORPTION, 6000, 19),
                                    new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 2)
                            )
                    )
            )
            .build();
    public static final Consumable APRICOT = defaultFood()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            List.of(
                                    new MobEffectInstance(MobEffects.JUMP_BOOST, 100, 0),
                                    new MobEffectInstance(MobEffects.SLOW_FALLING, 60, 0),
                                    new MobEffectInstance(MobEffects.ABSORPTION, 3000, 9),
                                    new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 1)
                            )
                    )
            )
            .build();
    public static final Consumable MEI = defaultFood().consumeSeconds(0.8F)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 60, 0), 0.2F))
            .build();
    public static final Consumable GOLDEN_MEI = defaultFood().consumeSeconds(0.8F)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 2400, 0)))
            .build();
    public static final Consumable MUXUE_GRASS = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1800, 0)))
            .onConsume(new RemoveStatusEffectsConsumeEffect(MobEffects.NAUSEA))
            .onConsume(new RemoveStatusEffectsConsumeEffect(MobEffects.BLINDNESS))
            .onConsume(new RemoveStatusEffectsConsumeEffect(MobEffects.WEAKNESS))
            .onConsume(new RemoveStatusEffectsConsumeEffect(MobEffects.POISON))
            .onConsume(new RemoveStatusEffectsConsumeEffect(MobEffects.WITHER))
            .onConsume(new RemoveStatusEffectsConsumeEffect(MobEffects.DARKNESS))
            .build();
    public static Consumable.Builder defaultFood() {
        return Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.EAT).sound(SoundEvents.GENERIC_EAT).hasConsumeParticles(true);
    }

    public static Consumable.Builder defaultDrink() {
        return Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.DRINK).sound(SoundEvents.GENERIC_DRINK).hasConsumeParticles(false);
    }
}
