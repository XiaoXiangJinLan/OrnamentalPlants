package com.jinlan.ornplants.item.custom;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class ModRangeSwordItem extends Item {
    public static final Identifier BASE_ENTITY_INTERACTION_RANGE_ID =
            Identifier.withDefaultNamespace("base_entity_interaction_range");

    public ModRangeSwordItem(ToolMaterial material,
                             float attackDamageBaseline,
                             float attackSpeedBaseline,
                             float attackRangeBonus,
                             Properties properties) {
        super(properties
                .sword(material, attackDamageBaseline, attackSpeedBaseline)
                .attributes(createRangeAttributes(material, attackDamageBaseline, attackSpeedBaseline, attackRangeBonus)));
    }

    public static ItemAttributeModifiers createRangeAttributes(ToolMaterial material,
                                                               float attackDamageBaseline,
                                                               float attackSpeedBaseline,
                                                               float attackRangeBonus) {
        return ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(
                                BASE_ATTACK_DAMAGE_ID,
                                attackDamageBaseline + material.attackDamageBonus(),
                                AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(
                        Attributes.ATTACK_SPEED,
                        new AttributeModifier(
                                BASE_ATTACK_SPEED_ID,
                                attackSpeedBaseline,
                                AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(
                        Attributes.ENTITY_INTERACTION_RANGE,
                        new AttributeModifier(
                                BASE_ENTITY_INTERACTION_RANGE_ID,
                                attackRangeBonus,
                                AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
    }
}