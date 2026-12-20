package com.jinlan.ornplants.item;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.entity.ModEntities;
import com.jinlan.ornplants.item.custom.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(OrnPlants.MODID);

    public static final DeferredItem<Item> RED_MEI_SIGN =
            ITEMS.registerItem("red_mei_sign", p -> new SignItem(ModBlocks.RED_MEI_SIGN.get(), ModBlocks.RED_MEI_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> WHITE_MEI_SIGN =
            ITEMS.registerItem("white_mei_sign", p -> new SignItem(ModBlocks.WHITE_MEI_SIGN.get(), ModBlocks.WHITE_MEI_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> GREEN_CALYX_MEI_SIGN =
            ITEMS.registerItem("green_calyx_mei_sign", p -> new SignItem(ModBlocks.GREEN_CALYX_MEI_SIGN.get(), ModBlocks.GREEN_CALYX_MEI_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> DOUBLE_PINK_MEI_SIGN =
            ITEMS.registerItem("double_pink_mei_sign", p -> new SignItem(ModBlocks.DOUBLE_PINK_MEI_SIGN.get(), ModBlocks.DOUBLE_PINK_MEI_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CRABAPPLE_SIGN =
            ITEMS.registerItem("crabapple_sign", p -> new SignItem(ModBlocks.CRABAPPLE_SIGN.get(), ModBlocks.CRABAPPLE_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> APRICOT_SIGN =
            ITEMS.registerItem("apricot_sign", p -> new SignItem(ModBlocks.APRICOT_SIGN.get(), ModBlocks.APRICOT_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> PEACH_SIGN =
            ITEMS.registerItem("peach_sign", p -> new SignItem(ModBlocks.PEACH_SIGN.get(), ModBlocks.PEACH_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> PEAR_SIGN =
            ITEMS.registerItem("pear_sign", p -> new SignItem(ModBlocks.PEAR_SIGN.get(), ModBlocks.PEAR_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> PURPLE_LEAF_PLUM_SIGN =
            ITEMS.registerItem("purple_leaf_plum_sign", p -> new SignItem(ModBlocks.PURPLE_LEAF_PLUM_SIGN.get(), ModBlocks.PURPLE_LEAF_PLUM_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> OSMANTHUS_SIGN =
            ITEMS.registerItem("osmanthus_sign", p -> new SignItem(ModBlocks.OSMANTHUS_SIGN.get(), ModBlocks.OSMANTHUS_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> GINKGO_SIGN =
            ITEMS.registerItem("ginkgo_sign", p -> new SignItem(ModBlocks.GINKGO_SIGN.get(), ModBlocks.GINKGO_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CHINESE_PARASOL_SIGN =
            ITEMS.registerItem("chinese_parasol_sign", p -> new SignItem(ModBlocks.CHINESE_PARASOL_SIGN.get(), ModBlocks.CHINESE_PARASOL_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> SWEETGUM_SIGN =
            ITEMS.registerItem("sweetgum_sign", p -> new SignItem(ModBlocks.SWEETGUM_SIGN.get(), ModBlocks.SWEETGUM_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CAMPHOR_SIGN =
            ITEMS.registerItem("camphor_sign", p -> new SignItem(ModBlocks.CAMPHOR_SIGN.get(), ModBlocks.CAMPHOR_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> DOVE_TREE_SIGN =
            ITEMS.registerItem("dove_tree_sign", p -> new SignItem(ModBlocks.DOVE_TREE_SIGN.get(), ModBlocks.DOVE_TREE_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CHINABERRY_SIGN =
            ITEMS.registerItem("chinaberry_sign", p -> new SignItem(ModBlocks.CHINABERRY_SIGN.get(), ModBlocks.CHINABERRY_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> DESERT_POPLAR_SIGN =
            ITEMS.registerItem("desert_poplar_sign", p -> new SignItem(ModBlocks.DESERT_POPLAR_SIGN.get(), ModBlocks.DESERT_POPLAR_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CRAPE_MYRTLE_SIGN =
            ITEMS.registerItem("crape_myrtle_sign", p -> new SignItem(ModBlocks.CRAPE_MYRTLE_SIGN.get(), ModBlocks.CRAPE_MYRTLE_WALL_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));

    public static final DeferredItem<Item> RED_MEI_HANGING_SIGN =
            ITEMS.registerItem("red_mei_hanging_sign", p -> new HangingSignItem(ModBlocks.RED_MEI_HANGING_SIGN.get(), ModBlocks.RED_MEI_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> WHITE_MEI_HANGING_SIGN =
            ITEMS.registerItem("white_mei_hanging_sign", p -> new HangingSignItem(ModBlocks.WHITE_MEI_HANGING_SIGN.get(), ModBlocks.WHITE_MEI_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> GREEN_CALYX_MEI_HANGING_SIGN =
            ITEMS.registerItem("green_calyx_mei_hanging_sign", p -> new HangingSignItem(ModBlocks.GREEN_CALYX_MEI_HANGING_SIGN.get(), ModBlocks.GREEN_CALYX_MEI_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> DOUBLE_PINK_MEI_HANGING_SIGN =
            ITEMS.registerItem("double_pink_mei_hanging_sign", p -> new HangingSignItem(ModBlocks.DOUBLE_PINK_MEI_HANGING_SIGN.get(), ModBlocks.DOUBLE_PINK_MEI_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CRABAPPLE_HANGING_SIGN =
            ITEMS.registerItem("crabapple_hanging_sign", p -> new HangingSignItem(ModBlocks.CRABAPPLE_HANGING_SIGN.get(), ModBlocks.CRABAPPLE_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> APRICOT_HANGING_SIGN =
            ITEMS.registerItem("apricot_hanging_sign", p -> new HangingSignItem(ModBlocks.APRICOT_HANGING_SIGN.get(), ModBlocks.APRICOT_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> PEACH_HANGING_SIGN =
            ITEMS.registerItem("peach_hanging_sign", p -> new HangingSignItem(ModBlocks.PEACH_HANGING_SIGN.get(), ModBlocks.PEACH_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> PEAR_HANGING_SIGN =
            ITEMS.registerItem("pear_hanging_sign", p -> new HangingSignItem(ModBlocks.PEAR_HANGING_SIGN.get(), ModBlocks.PEAR_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> PURPLE_LEAF_PLUM_HANGING_SIGN =
            ITEMS.registerItem("purple_leaf_plum_hanging_sign", p -> new HangingSignItem(ModBlocks.PURPLE_LEAF_PLUM_HANGING_SIGN.get(), ModBlocks.PURPLE_LEAF_PLUM_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> OSMANTHUS_HANGING_SIGN =
            ITEMS.registerItem("osmanthus_hanging_sign", p -> new HangingSignItem(ModBlocks.OSMANTHUS_HANGING_SIGN.get(), ModBlocks.OSMANTHUS_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> GINKGO_HANGING_SIGN =
            ITEMS.registerItem("ginkgo_hanging_sign", p -> new HangingSignItem(ModBlocks.GINKGO_HANGING_SIGN.get(), ModBlocks.GINKGO_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CHINESE_PARASOL_HANGING_SIGN =
            ITEMS.registerItem("chinese_parasol_hanging_sign", p -> new HangingSignItem(ModBlocks.CHINESE_PARASOL_HANGING_SIGN.get(), ModBlocks.CHINESE_PARASOL_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> SWEETGUM_HANGING_SIGN =
            ITEMS.registerItem("sweetgum_hanging_sign", p -> new HangingSignItem(ModBlocks.SWEETGUM_HANGING_SIGN.get(), ModBlocks.SWEETGUM_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CAMPHOR_HANGING_SIGN =
            ITEMS.registerItem("camphor_hanging_sign", p -> new HangingSignItem(ModBlocks.CAMPHOR_HANGING_SIGN.get(), ModBlocks.CAMPHOR_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> DOVE_TREE_HANGING_SIGN =
            ITEMS.registerItem("dove_tree_hanging_sign", p -> new HangingSignItem(ModBlocks.DOVE_TREE_HANGING_SIGN.get(), ModBlocks.DOVE_TREE_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CHINABERRY_HANGING_SIGN =
            ITEMS.registerItem("chinaberry_hanging_sign", p -> new HangingSignItem(ModBlocks.CHINABERRY_HANGING_SIGN.get(), ModBlocks.CHINABERRY_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> DESERT_POPLAR_HANGING_SIGN =
            ITEMS.registerItem("desert_poplar_hanging_sign", p -> new HangingSignItem(ModBlocks.DESERT_POPLAR_HANGING_SIGN.get(), ModBlocks.DESERT_POPLAR_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));
    public static final DeferredItem<Item> CRAPE_MYRTLE_HANGING_SIGN =
            ITEMS.registerItem("crape_myrtle_hanging_sign", p -> new HangingSignItem(ModBlocks.CRAPE_MYRTLE_HANGING_SIGN.get(), ModBlocks.CRAPE_MYRTLE_WALL_HANGING_SIGN.get(), p.useBlockDescriptionPrefix().stacksTo(16)));

    public static final DeferredItem<Item> RED_MEI_BOAT =
            ITEMS.registerItem("red_mei_boat", p -> new ModBoatItem(ModEntities.RED_MEI_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> RED_MEI_CHEST_BOAT =
            ITEMS.registerItem("red_mei_chest_boat", p -> new ModBoatItem(ModEntities.RED_MEI_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> WHITE_MEI_BOAT =
            ITEMS.registerItem("white_mei_boat", p -> new ModBoatItem(ModEntities.WHITE_MEI_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> WHITE_MEI_CHEST_BOAT =
            ITEMS.registerItem("white_mei_chest_boat", p -> new ModBoatItem(ModEntities.WHITE_MEI_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> GREEN_CALYX_MEI_BOAT =
            ITEMS.registerItem("green_calyx_mei_boat", p -> new ModBoatItem(ModEntities.GREEN_CALYX_MEI_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> GREEN_CALYX_MEI_CHEST_BOAT =
            ITEMS.registerItem("green_calyx_mei_chest_boat", p -> new ModBoatItem(ModEntities.GREEN_CALYX_MEI_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> DOUBLE_PINK_MEI_BOAT =
            ITEMS.registerItem("double_pink_mei_boat", p -> new ModBoatItem(ModEntities.DOUBLE_PINK_MEI_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> DOUBLE_PINK_MEI_CHEST_BOAT =
            ITEMS.registerItem("double_pink_mei_chest_boat", p -> new ModBoatItem(ModEntities.DOUBLE_PINK_MEI_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CRABAPPLE_BOAT =
            ITEMS.registerItem("crabapple_boat", p -> new ModBoatItem(ModEntities.CRABAPPLE_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CRABAPPLE_CHEST_BOAT =
            ITEMS.registerItem("crabapple_chest_boat", p -> new ModBoatItem(ModEntities.CRABAPPLE_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> APRICOT_BOAT =
            ITEMS.registerItem("apricot_boat", p -> new ModBoatItem(ModEntities.APRICOT_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> APRICOT_CHEST_BOAT =
            ITEMS.registerItem("apricot_chest_boat", p -> new ModBoatItem(ModEntities.APRICOT_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> PEACH_BOAT =
            ITEMS.registerItem("peach_boat", p -> new ModBoatItem(ModEntities.PEACH_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> PEACH_CHEST_BOAT =
            ITEMS.registerItem("peach_chest_boat", p -> new ModBoatItem(ModEntities.PEACH_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> PEAR_BOAT =
            ITEMS.registerItem("pear_boat", p -> new ModBoatItem(ModEntities.PEAR_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> PEAR_CHEST_BOAT =
            ITEMS.registerItem("pear_chest_boat", p -> new ModBoatItem(ModEntities.PEAR_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> PURPLE_LEAF_PLUM_BOAT =
            ITEMS.registerItem("purple_leaf_plum_boat", p -> new ModBoatItem(ModEntities.PURPLE_LEAF_PLUM_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> PURPLE_LEAF_PLUM_CHEST_BOAT =
            ITEMS.registerItem("purple_leaf_plum_chest_boat", p -> new ModBoatItem(ModEntities.PURPLE_LEAF_PLUM_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> OSMANTHUS_BOAT =
            ITEMS.registerItem("osmanthus_boat", p -> new ModBoatItem(ModEntities.OSMANTHUS_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> OSMANTHUS_CHEST_BOAT =
            ITEMS.registerItem("osmanthus_chest_boat", p -> new ModBoatItem(ModEntities.OSMANTHUS_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> GINKGO_BOAT =
            ITEMS.registerItem("ginkgo_boat", p -> new ModBoatItem(ModEntities.GINKGO_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> GINKGO_CHEST_BOAT =
            ITEMS.registerItem("ginkgo_chest_boat", p -> new ModBoatItem(ModEntities.GINKGO_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> SWEETGUM_BOAT =
            ITEMS.registerItem("sweetgum_boat", p -> new ModBoatItem(ModEntities.SWEETGUM_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> SWEETGUM_CHEST_BOAT =
            ITEMS.registerItem("sweetgum_chest_boat", p -> new ModBoatItem(ModEntities.SWEETGUM_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CHINESE_PARASOL_BOAT =
            ITEMS.registerItem("chinese_parasol_boat", p -> new ModBoatItem(ModEntities.CHINESE_PARASOL_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CHINESE_PARASOL_CHEST_BOAT =
            ITEMS.registerItem("chinese_parasol_chest_boat", p -> new ModBoatItem(ModEntities.CHINESE_PARASOL_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CAMPHOR_BOAT =
            ITEMS.registerItem("camphor_boat", p -> new ModBoatItem(ModEntities.CAMPHOR_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CAMPHOR_CHEST_BOAT =
            ITEMS.registerItem("camphor_chest_boat", p -> new ModBoatItem(ModEntities.CAMPHOR_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> DOVE_TREE_BOAT =
            ITEMS.registerItem("dove_tree_boat", p -> new ModBoatItem(ModEntities.DOVE_TREE_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> DOVE_TREE_CHEST_BOAT =
            ITEMS.registerItem("dove_tree_chest_boat", p -> new ModBoatItem(ModEntities.DOVE_TREE_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CHINABERRY_BOAT =
            ITEMS.registerItem("chinaberry_boat", p -> new ModBoatItem(ModEntities.CHINABERRY_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CHINABERRY_CHEST_BOAT =
            ITEMS.registerItem("chinaberry_chest_boat", p -> new ModBoatItem(ModEntities.CHINABERRY_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> DESERT_POPLAR_BOAT =
            ITEMS.registerItem("desert_poplar_boat", p -> new ModBoatItem(ModEntities.DESERT_POPLAR_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> DESERT_POPLAR_CHEST_BOAT =
            ITEMS.registerItem("desert_poplar_chest_boat", p -> new ModBoatItem(ModEntities.DESERT_POPLAR_CHEST_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CRAPE_MYRTLE_BOAT =
            ITEMS.registerItem("crape_myrtle_boat", p -> new ModBoatItem(ModEntities.CRAPE_MYRTLE_BOAT.get(), p.stacksTo(1)));
    public static final DeferredItem<Item> CRAPE_MYRTLE_CHEST_BOAT =
            ITEMS.registerItem("crape_myrtle_chest_boat", p -> new ModBoatItem(ModEntities.CRAPE_MYRTLE_CHEST_BOAT.get(), p.stacksTo(1)));

    public static final DeferredItem<Item> ZIYING_FOX_SPAWN_EGG =
            ITEMS.registerItem("ziying_fox_spawn_egg", p -> new SpawnEggItem(p.spawnEgg(ModEntities.ZIYING_FOX.get())));
    public static final DeferredItem<Item> SUYU_FOX_SPAWN_EGG =
            ITEMS.registerItem("suyu_fox_spawn_egg", p -> new SpawnEggItem(p.spawnEgg(ModEntities.SUYU_FOX.get())));
    public static final DeferredItem<Item> BAIHUA_CAT_SPAWN_EGG =
            ITEMS.registerItem("baihua_cat_spawn_egg", p -> new SpawnEggItem(p.spawnEgg(ModEntities.BAIHUA_CAT.get())));

    public static final DeferredItem<Item> ZIYING_BEAD =
            ITEMS.registerItem("ziying_bead", p -> new ZiyingBeadItem(p.rarity(Rarity.RARE)));
    public static final DeferredItem<Item> SUYU_BEAD =
            ITEMS.registerItem("suyu_bead", p -> new SuyuBeadItem(p.rarity(Rarity.RARE)));
    public static final DeferredItem<Item> ZIYU_YUANYANG_BEAD =
            ITEMS.registerItem("ziyu_yuanyang_bead", p -> new ZiyuBeadItem(p.rarity(Rarity.RARE).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));

    public static final DeferredItem<Item> CRAPE_MYRTLE_LOG =
            ITEMS.registerItem("crape_myrtle_log", p -> new CrapeMyrtleLogBlockItem(ModBlocks.CRAPE_MYRTLE_LOG.get(), p));
    public static final DeferredItem<Item> CRAPE_MYRTLE_WOOD =
            ITEMS.registerItem("crape_myrtle_wood", p -> new CrapeMyrtleLogBlockItem(ModBlocks.CRAPE_MYRTLE_WOOD.get(), p));

    public static final DeferredItem<Item> ORNAMENTAL_PEACH_PETALS =
            ITEMS.registerItem("ornamental_peach_petals", p -> new ModPlaceOnWaterBlockItem(ModBlocks.ORNAMENTAL_PEACH_PETALS.get(), p.useBlockDescriptionPrefix()));
    public static final DeferredItem<Item> WILD_PEACH_PETALS =
            ITEMS.registerItem("wild_peach_petals", p -> new ModPlaceOnWaterBlockItem(ModBlocks.WILD_PEACH_PETALS.get(), p.useBlockDescriptionPrefix()));
    public static final DeferredItem<Item> CHINESE_PARASOL_LEAF_0 =
            ITEMS.registerItem("chinese_parasol_leaf_0", p -> new PlaceOnWaterBlockItem(ModBlocks.CHINESE_PARASOL_LEAF_0.get(), p.useBlockDescriptionPrefix()));
    public static final DeferredItem<Item> CHINESE_PARASOL_LEAF_1 =
            ITEMS.registerItem("chinese_parasol_leaf_1", p -> new PlaceOnWaterBlockItem(ModBlocks.CHINESE_PARASOL_LEAF_1.get(), p.useBlockDescriptionPrefix()));
    public static final DeferredItem<Item> SWEETGUM_LEAF_0 =
            ITEMS.registerItem("sweetgum_leaf_0", p -> new PlaceOnWaterBlockItem(ModBlocks.SWEETGUM_LEAF_0.get(), p.useBlockDescriptionPrefix()));
    public static final DeferredItem<Item> SWEETGUM_LEAF_1 =
            ITEMS.registerItem("sweetgum_leaf_1", p -> new PlaceOnWaterBlockItem(ModBlocks.SWEETGUM_LEAF_1.get(), p.useBlockDescriptionPrefix()));
    public static final DeferredItem<Item> GINKGO_LEAF =
            ITEMS.registerItem("ginkgo_leaf", p -> new ModPlaceOnWaterBlockItem(ModBlocks.GINKGO_LEAF.get(), p.useBlockDescriptionPrefix()));

    public static final DeferredItem<Item> BAMBOO_STICK =
            ITEMS.registerItem("bamboo_stick", p -> new BambooStickItem(ModBlocks.BAMBOO_STICK.get(), p));
    public static final DeferredItem<Item> PEACH_WOODEN_SWORD =
            ITEMS.registerItem("peach_wooden_sword", p -> new PeachWoodenSwordItem(p.sword(ModToolMaterial.PEACH, 3.0F, -2.4F)));
    public static final DeferredItem<Item> CAMPHOR_WOODEN_SWORD =
            ITEMS.registerItem("camphor_wooden_sword", p -> new CamphorWoodenSwordItem(p.sword(ModToolMaterial.CAMPHOR, 3.0F, -2.4F)));
    public static final DeferredItem<Item> CHINESE_PARASOL_WOODEN_SWORD =
            ITEMS.registerItem("chinese_parasol_wooden_sword", p -> new ChineseParasolWoodenSwordItem(p.sword(ModToolMaterial.CHINESE_PARASOL, 3.0F, -2.4F)));
    public static final DeferredItem<Item> ZIYING_SWORD =
            ITEMS.registerItem("ziying_sword", p -> new ZiyingSwordItem(ModToolMaterial.ZIYING, 3.0F, -2.4F, 1.0F, p));
    public static final DeferredItem<Item> ZIYING_SPEAR =
            ITEMS.registerItem("ziying_spear", p -> new Item(p.spear(ModToolMaterial.ZIYING, 0.95F, 1.075F, 0.6F, 3.5F, 11.0F, 7.75F, 5.1F, 11.25F, 4.6F)));
    public static final DeferredItem<Item> ZIYING_AXE =
            ITEMS.registerItem("ziying_axe", p -> new AxeItem(ModToolMaterial.ZIYING, 6.0F, -3.0F, p));
    public static final DeferredItem<Item> ZIYING_PICKAXE =
            ITEMS.registerItem("ziying_pickaxe", p -> new Item(p.pickaxe(ModToolMaterial.ZIYING, 1.0F, -2.8F)));
    public static final DeferredItem<Item> ZIYING_HOE =
            ITEMS.registerItem("ziying_hoe", p -> new HoeItem(ModToolMaterial.ZIYING, -2.0F, -1.0F, p));
    public static final DeferredItem<Item> ZIYING_SHOVEL =
            ITEMS.registerItem("ziying_shovel", p -> new ShovelItem(ModToolMaterial.ZIYING, 1.5F, -3.0F, p));
    public static final DeferredItem<Item> SUYU_SWORD =
            ITEMS.registerItem("suyu_sword", p -> new SuyuSwordItem(ModToolMaterial.SUYU, 3.0F, -1.6F, 1.0F, p));
    public static final DeferredItem<Item> SUYU_SPEAR =
            ITEMS.registerItem("suyu_spear", p -> new Item(p.spear(ModToolMaterial.SUYU, 0.95F, 0.95F, 0.6F, 4.0F, 11.0F, 9.75F, 5.1F, 13.75F, 4.6F)));
    public static final DeferredItem<Item> SUYU_AXE =
            ITEMS.registerItem("suyu_axe", p -> new AxeItem(ModToolMaterial.SUYU, 6.0F, -2.6F, p));
    public static final DeferredItem<Item> SUYU_PICKAXE =
            ITEMS.registerItem("suyu_pickaxe", p -> new Item(p.pickaxe(ModToolMaterial.SUYU, 1.0F, -2.0F)));
    public static final DeferredItem<Item> SUYU_HOE =
            ITEMS.registerItem("suyu_hoe", p -> new HoeItem(ModToolMaterial.SUYU, -2.0F, -0.8F, p));
    public static final DeferredItem<Item> SUYU_SHOVEL =
            ITEMS.registerItem("suyu_shovel", p -> new ShovelItem(ModToolMaterial.SUYU, 1.5F, -2.6F, p));
    public static final DeferredItem<Item> ZIYU_YUANYANG_SWORD =
            ITEMS.registerItem("ziyu_yuanyang_sword", p -> new ZiyuSwordItem(ModToolMaterial.ZIYU_YUANYANG, 3.0F, -2.4F, 1.0F, p));
    public static final DeferredItem<Item> ZIYU_YUANYANG_SPEAR =
            ITEMS.registerItem("ziyu_yuanyang_spear", p -> new Item(p.spear(ModToolMaterial.ZIYU_YUANYANG, 0.95F, 1.025F, 0.6F, 3.75F, 11.0F, 8.75F, 5.1F, 12.5F, 4.6F)));
    public static final DeferredItem<Item> ZIYU_YUANYANG_AXE =
            ITEMS.registerItem("ziyu_yuanyang_axe", p -> new AxeItem(ModToolMaterial.ZIYU_YUANYANG, 6.0F, -3.0F, p));
    public static final DeferredItem<Item> ZIYU_YUANYANG_PICKAXE =
            ITEMS.registerItem("ziyu_yuanyang_pickaxe", p -> new Item(p.pickaxe(ModToolMaterial.ZIYU_YUANYANG, 1.0F, -2.8F)));
    public static final DeferredItem<Item> ZIYU_YUANYANG_HOE =
            ITEMS.registerItem("ziyu_yuanyang_hoe", p -> new HoeItem(ModToolMaterial.ZIYU_YUANYANG, -2.0F, -1.0F, p));
    public static final DeferredItem<Item> ZIYU_YUANYANG_SHOVEL =
            ITEMS.registerItem("ziyu_yuanyang_shovel", p -> new ShovelItem(ModToolMaterial.ZIYU_YUANYANG, 1.5F, -3.0F, p));
    public static final DeferredItem<Item> ZHUIYUE_SWORD =
            ITEMS.registerItem("zhuiyue_sword", p -> new ZhuiyueSwordItem(p.sword(ModToolMaterial.ZHUIYUE, 3.0F, -2.4F)));
    public static final DeferredItem<Item> CAIYUN_SWORD =
            ITEMS.registerItem("caiyun_sword", p -> new CaiyunSwordItem(p.sword(ModToolMaterial.CAIYUN, 3.0F, -2.4F)));
    public static final DeferredItem<Item> BAIHUA_SWORD =
            ITEMS.registerItem("baihua_sword", p -> new BaihuaSwordItem(p.sword(ModToolMaterial.BAIHUA, 3.0F, -2.0F)));

    public static final DeferredItem<Item> MOTTLED_BAMBOO =
            ITEMS.registerItem("mottled_bamboo", p -> new ModBambooBlockItem(ModBlocks.MOTTLED_BAMBOO.get(), p));
    public static final DeferredItem<Item> BLACK_BAMBOO =
            ITEMS.registerItem("black_bamboo", p -> new ModBambooBlockItem(ModBlocks.BLACK_BAMBOO.get(), p));
    public static final DeferredItem<Item> PEELED_BAMBOO_SHOOTS =
            ITEMS.registerItem("peeled_bamboo_shoots", p -> new Item(p.food(ModFoods.PEELED_BAMBOO_SHOOTS, ModConsumables.PEELED_BAMBOO_SHOOTS)));
    public static final DeferredItem<Item> BAMBOO_SHOOTS_SOUP =
            ITEMS.registerItem("bamboo_shoots_soup", p -> new FoodBlockItem(ModBlocks.BAMBOO_SHOOTS_SOUP.get(), p.food(ModFoods.BAMBOO_SHOOTS_SOUP).usingConvertsTo(Items.BOWL)));

    public static final DeferredItem<Item> LOTUS =
            ITEMS.registerItem("lotus", p -> new PlaceInWaterBlockItem(ModBlocks.LOTUS.get(), p));
    public static final DeferredItem<Item> WHITE_LOTUS =
            ITEMS.registerItem("white_lotus", p -> new PlaceInWaterBlockItem(ModBlocks.WHITE_LOTUS.get(), p));
    public static final DeferredItem<Item> RED_LOTUS =
            ITEMS.registerItem("red_lotus", p -> new PlaceInWaterBlockItem(ModBlocks.RED_LOTUS.get(), p));
    public static final DeferredItem<Item> BLACK_LOTUS =
            ITEMS.registerItem("black_lotus", p -> new PlaceInWaterBlockItem(ModBlocks.BLACK_LOTUS.get(), p));
    public static final DeferredItem<Item> GREEN_LOTUS =
            ITEMS.registerItem("green_lotus", p -> new PlaceInWaterBlockItem(ModBlocks.GREEN_LOTUS.get(), p));
    public static final DeferredItem<Item> LOTUS_LEAF =
            ITEMS.registerItem("lotus_leaf", p -> new PlaceInWaterBlockItem(ModBlocks.LOTUS_LEAF.get(), p));
    public static final DeferredItem<Item> LOTUS_ROOT =
            ITEMS.registerItem("lotus_root", p -> new Item(p.food(ModFoods.LOTUS_ROOT)));
    public static final DeferredItem<Item> LOTUS_ROOT_SOUP =
            ITEMS.registerItem("lotus_root_soup", p -> new FoodBlockItem(ModBlocks.LOTUS_ROOT_SOUP.get(), p.food(ModFoods.LOTUS_ROOT_SOUP).usingConvertsTo(Items.BOWL)));
    public static final DeferredItem<Item> LOTUS_SEED =
            ITEMS.registerItem("lotus_seed", p -> new Item(p.food(ModFoods.LOTUS_SEED)));
    public static final DeferredItem<Item> LOTUS_SEED_POD =
            ITEMS.registerSimpleItem("lotus_seed_pod");
    public static final DeferredItem<Item> LOTUS_SEED_SOUP =
            ITEMS.registerItem("lotus_seed_soup", p -> new FoodBlockItem(ModBlocks.LOTUS_SEED_SOUP.get(), p.food(ModFoods.LOTUS_SEED_SOUP).usingConvertsTo(Items.BOWL)));

    public static final DeferredItem<Item> MUXUE_GRASS_BALE =
            ITEMS.registerSimpleItem("muxue_grass_bale");
    public static final DeferredItem<Item> MUXUE_SOUP =
            ITEMS.registerItem("muxue_soup", p -> new FoodBlockItem(ModBlocks.MUXUE_SOUP.get(), p.food(ModFoods.MUXUE_GRASS, ModConsumables.MUXUE_GRASS).usingConvertsTo(Items.BOWL)));

    public static final DeferredItem<Item> CRABAPPLE =
            ITEMS.registerItem("crabapple", p -> new FoodBlockItem(ModBlocks.CRABAPPLE.get(), p.food(ModFoods.CRABAPPLE)));
    public static final DeferredItem<Item> GOLDEN_CRABAPPLE =
            ITEMS.registerItem("golden_crabapple", p -> new FoodBlockItem(ModBlocks.GOLDEN_CRABAPPLE.get(), p.rarity(Rarity.RARE).food(ModFoods.GOLDEN_CRABAPPLE, ModConsumables.GOLDEN_CRABAPPLE)));
    public static final DeferredItem<Item> ENCHANTED_GOLDEN_CRABAPPLE =
            ITEMS.registerItem("enchanted_golden_crabapple", p -> new Item(p.rarity(Rarity.EPIC).food(ModFoods.ENCHANTED_GOLDEN_CRABAPPLE, ModConsumables.ENCHANTED_GOLDEN_CRABAPPLE).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));
    public static final DeferredItem<Item> CLOUD_APRICOT =
            ITEMS.registerItem("cloud_apricot", p -> new CloudApricotItem(ModBlocks.CLOUD_APRICOT.get(), p.rarity(Rarity.RARE).food(ModFoods.APRICOT, ModConsumables.APRICOT)));
    public static final DeferredItem<Item> IMMORTAL_PEACH =
            ITEMS.registerItem("immortal_peach", p -> new ImmortalPeachItem(ModBlocks.IMMORTAL_PEACH.get(), p.rarity(Rarity.RARE).food(ModFoods.PEACH, ModConsumables.PEACH)));
    public static final DeferredItem<Item> MEI =
            ITEMS.registerItem("mei", p -> new FoodBlockItem(ModBlocks.MEI.get(), p.food(ModFoods.MEI, ModConsumables.MEI)));
    public static final DeferredItem<Item> GOLDEN_MEI =
            ITEMS.registerItem("golden_mei", p -> new FoodBlockItem(ModBlocks.GOLDEN_MEI.get(), p.food(ModFoods.GOLDEN_MEI, ModConsumables.GOLDEN_MEI)));

    public static final DeferredItem<Item> MEI_XIANGNANG =
            ITEMS.registerItem("mei_xiangnang", p -> new MeiXiangnangItem(ModBlocks.MEI_XIANGNANG.get(), p, 300, 1));
    public static final DeferredItem<Item> OSMANTHUS_XIANGNANG =
            ITEMS.registerItem("osmanthus_xiangnang", p -> new XiangnangItem(ModBlocks.OSMANTHUS_XIANGNANG.get(), p, 600, 1));
    public static final DeferredItem<Item> CYMBIDIUM_XIANGNANG =
            ITEMS.registerItem("cymbidium_xiangnang", p -> new XiangnangItem(ModBlocks.CYMBIDIUM_XIANGNANG.get(), p, 300, 2));
    public static final DeferredItem<Item> WINTERSWEET_XIANGNANG =
            ITEMS.registerItem("wintersweet_xiangnang", p -> new XiangnangItem(ModBlocks.WINTERSWEET_XIANGNANG.get(), p, 300, 1));
    public static final DeferredItem<Item> LILAC_XIANGNANG =
            ITEMS.registerItem("lilac_xiangnang", p -> new XiangnangItem(ModBlocks.LILAC_XIANGNANG.get(), p, 300, 1));
    public static final DeferredItem<Item> CHINESE_ROSE_XIANGNANG =
            ITEMS.registerItem("chinese_rose_xiangnang", p -> new XiangnangItem(ModBlocks.CHINESE_ROSE_XIANGNANG.get(), p, 300, 1));
    public static final DeferredItem<Item> RUGOSA_ROSE_XIANGNANG =
            ITEMS.registerItem("rugosa_rose_xiangnang", p -> new XiangnangItem(ModBlocks.RUGOSA_ROSE_XIANGNANG.get(), p, 300, 1));
    public static final DeferredItem<Item> APRICOT_XIANGNANG =
            ITEMS.registerItem("apricot_xiangnang", p -> new XiangnangItem(ModBlocks.APRICOT_XIANGNANG.get(), p, 300, 0));
    public static final DeferredItem<Item> PEACH_XIANGNANG =
            ITEMS.registerItem("peach_xiangnang", p -> new XiangnangItem(ModBlocks.PEACH_XIANGNANG.get(), p, 300, 0));
    public static final DeferredItem<Item> PEAR_XIANGNANG =
            ITEMS.registerItem("pear_xiangnang", p -> new XiangnangItem(ModBlocks.PEAR_XIANGNANG.get(), p, 300, 0));
    public static final DeferredItem<Item> LOTUS_XIANGNANG =
            ITEMS.registerItem("lotus_xiangnang", p -> new XiangnangItem(ModBlocks.LOTUS_XIANGNANG.get(), p, 300, 0));

    public static final DeferredItem<Item> QUNFANG_SCROLL =
            ITEMS.registerItem("qunfang_scroll", p -> new QunfangScrollBlockItem(ModBlocks.QUNFANG_SCROLL.get(), p.rarity(Rarity.UNCOMMON)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
