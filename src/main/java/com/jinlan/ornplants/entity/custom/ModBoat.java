package com.jinlan.ornplants.entity.custom;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.item.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class ModBoat extends Boat{
    private final Type variant;

    public ModBoat(EntityType<? extends Boat> type, Level level, Type variant) {
        super(type, level, variant.boatItem);
        this.variant = variant;
    }

    public Type getModVariant() {
        return this.variant;
    }

    public enum Type {
        RED_MEI("red_mei", ModBlocks.RED_MEI_PLANKS.get(), ModItems.RED_MEI_BOAT),
        WHITE_MEI("white_mei", ModBlocks.WHITE_MEI_PLANKS.get(), ModItems.WHITE_MEI_BOAT),
        GREEN_CALYX_MEI("green_calyx_mei", ModBlocks.GREEN_CALYX_MEI_PLANKS.get(), ModItems.GREEN_CALYX_MEI_BOAT),
        DOUBLE_PINK_MEI("double_pink_mei", ModBlocks.DOUBLE_PINK_MEI_PLANKS.get(), ModItems.DOUBLE_PINK_MEI_BOAT),
        CRABAPPLE("crabapple", ModBlocks.CRABAPPLE_PLANKS.get(), ModItems.CRABAPPLE_BOAT),
        APRICOT("apricot", ModBlocks.APRICOT_PLANKS.get(), ModItems.APRICOT_BOAT),
        PEACH("peach", ModBlocks.PEACH_PLANKS.get(), ModItems.PEACH_BOAT),
        PEAR("pear", ModBlocks.PEAR_PLANKS.get(), ModItems.PEAR_BOAT),
        PURPLE_LEAF_PLUM("purple_leaf_plum", ModBlocks.PURPLE_LEAF_PLUM_PLANKS.get(), ModItems.PURPLE_LEAF_PLUM_BOAT),
        OSMANTHUS("osmanthus", ModBlocks.OSMANTHUS_PLANKS.get(), ModItems.OSMANTHUS_BOAT),
        GINKGO("ginkgo", ModBlocks.GINKGO_PLANKS.get(), ModItems.GINKGO_BOAT),
        SWEETGUM("sweetgum", ModBlocks.SWEETGUM_PLANKS.get(), ModItems.SWEETGUM_BOAT),
        CHINESE_PARASOL("chinese_parasol", ModBlocks.CHINESE_PARASOL_PLANKS.get(), ModItems.CHINESE_PARASOL_BOAT),
        CAMPHOR("camphor", ModBlocks.CAMPHOR_PLANKS.get(), ModItems.CAMPHOR_BOAT),
        DOVE_TREE("dove_tree", ModBlocks.DOVE_TREE_PLANKS.get(), ModItems.DOVE_TREE_BOAT),
        CHINABERRY("chinaberry", ModBlocks.CHINABERRY_PLANKS.get(), ModItems.CHINABERRY_BOAT),
        DESERT_POPLAR("desert_poplar", ModBlocks.DESERT_POPLAR_PLANKS.get(), ModItems.DESERT_POPLAR_BOAT),
        CRAPE_MYRTLE("crape_myrtle", ModBlocks.CRAPE_MYRTLE_PLANKS.get(), ModItems.CRAPE_MYRTLE_BOAT);

        private final String name;
        private final Block planks;
        final Supplier<Item> boatItem;

        Type(String name, Block planks, Supplier<Item> boatItem) {
            this.name = name;
            this.planks = planks;
            this.boatItem = boatItem;
        }

        public String getName() { return this.name; }
        public Block getPlanks() { return this.planks; }
        public Supplier<Item> getBoatItem() { return this.boatItem; }
    }
}