package com.jinlan.ornplants.entity.custom;

import com.jinlan.ornplants.item.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class ModChestBoat extends ChestBoat{

    private final ModBoat.Type variant;

    public ModChestBoat(EntityType<? extends ChestBoat> type, Level level, ModBoat.Type variant) {
        super(type, level, chestDropFor(variant));
        this.variant = variant;
    }

    public ModBoat.Type getModVariant() {
        return this.variant;
    }

    private static Supplier<Item> chestDropFor(ModBoat.Type variant) {
        return switch (variant) {
            case RED_MEI -> ModItems.RED_MEI_CHEST_BOAT;
            case WHITE_MEI -> ModItems.WHITE_MEI_CHEST_BOAT;
            case GREEN_CALYX_MEI -> ModItems.GREEN_CALYX_MEI_CHEST_BOAT;
            case DOUBLE_PINK_MEI -> ModItems.DOUBLE_PINK_MEI_CHEST_BOAT;
            case CRABAPPLE -> ModItems.CRABAPPLE_CHEST_BOAT;
            case APRICOT -> ModItems.APRICOT_CHEST_BOAT;
            case PEACH -> ModItems.PEACH_CHEST_BOAT;
            case PEAR -> ModItems.PEAR_CHEST_BOAT;
            case PURPLE_LEAF_PLUM -> ModItems.PURPLE_LEAF_PLUM_CHEST_BOAT;
            case OSMANTHUS -> ModItems.OSMANTHUS_CHEST_BOAT;
            case GINKGO -> ModItems.GINKGO_CHEST_BOAT;
            case SWEETGUM -> ModItems.SWEETGUM_CHEST_BOAT;
            case CHINESE_PARASOL -> ModItems.CHINESE_PARASOL_CHEST_BOAT;
            case CAMPHOR -> ModItems.CAMPHOR_CHEST_BOAT;
            case DOVE_TREE -> ModItems.DOVE_TREE_CHEST_BOAT;
            case CHINABERRY -> ModItems.CHINABERRY_CHEST_BOAT;
            case DESERT_POPLAR -> ModItems.DESERT_POPLAR_CHEST_BOAT;
            case CRAPE_MYRTLE -> ModItems.CRAPE_MYRTLE_CHEST_BOAT;
        };
    }
}