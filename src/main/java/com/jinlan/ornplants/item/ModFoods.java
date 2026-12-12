package com.jinlan.ornplants.item;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties PEELED_BAMBOO_SHOOTS = new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build();
    public static final FoodProperties BAMBOO_SHOOTS_SOUP = stew().build();
    public static final FoodProperties LOTUS_ROOT = new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build();
    public static final FoodProperties LOTUS_ROOT_SOUP = stew().build();
    public static final FoodProperties LOTUS_SEED = new FoodProperties.Builder().nutrition(1).saturationModifier(0.1F).build();
    public static final FoodProperties LOTUS_SEED_SOUP = stew().build();
    public static final FoodProperties CRABAPPLE = new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).build();
    public static final FoodProperties ENCHANTED_GOLDEN_CRABAPPLE = new FoodProperties.Builder().nutrition(2).saturationModifier(1.0F).alwaysEdible().build();
    public static final FoodProperties GOLDEN_CRABAPPLE = new FoodProperties.Builder().nutrition(2).saturationModifier(1.0F).alwaysEdible().build();
    public static final FoodProperties PEACH = new FoodProperties.Builder().nutrition(6).saturationModifier(1.6F).alwaysEdible().build();
    public static final FoodProperties APRICOT = new FoodProperties.Builder().nutrition(6).saturationModifier(1.2F).alwaysEdible().build();
    public static final FoodProperties MEI = new FoodProperties.Builder().nutrition(1).saturationModifier(0.0F).build();
    public static final FoodProperties GOLDEN_MEI = new FoodProperties.Builder().nutrition(4).saturationModifier(1.0F).build();
    public static final FoodProperties MUXUE_GRASS = new FoodProperties.Builder().nutrition(2).saturationModifier(0.4F).build();

    private static FoodProperties.Builder stew() {
        return (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.6F);
    }
}
