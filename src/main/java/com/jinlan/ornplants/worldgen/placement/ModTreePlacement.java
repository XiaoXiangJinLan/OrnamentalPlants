package com.jinlan.ornplants.worldgen.placement;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.worldgen.features.ModTreeFeatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModTreePlacement {
    public static final ResourceKey<PlacedFeature> ANCIENT_RED_MEI_SNOW_PLACED = registerKey("ancient_red_mei_snow_placed");
    public static final ResourceKey<PlacedFeature> RED_MEI_PLACED = registerKey("red_mei_placed");
    public static final ResourceKey<PlacedFeature> RED_MEI_RED_PLACED = registerKey("red_mei_red_placed");
    public static final ResourceKey<PlacedFeature> WHITE_MEI_PLACED = registerKey("white_mei_placed");
    public static final ResourceKey<PlacedFeature> PINK_MEI_PLACED = registerKey("pink_mei_placed");
    public static final ResourceKey<PlacedFeature> GOLDEN_MEI_PLACED = registerKey("golden_mei_placed");
    public static final ResourceKey<PlacedFeature> GOLDEN_MEI_GOLD_PLACED = registerKey("golden_mei_gold_placed");
    public static final ResourceKey<PlacedFeature> DOUBLE_PINK_MEI_PLACED = registerKey("double_pink_mei_placed");
    public static final ResourceKey<PlacedFeature> FLAVESCENS_MEI_PLACED = registerKey("flavescens_mei_placed");
    public static final ResourceKey<PlacedFeature> GREEN_CALYX_MEI_PLACED = registerKey("green_calyx_mei_placed");
    public static final ResourceKey<PlacedFeature> PINK_WEEPING_MEI_PLACED = registerKey("pink_weeping_mei_placed");
    public static final ResourceKey<PlacedFeature> GREEN_WEEPING_MEI_PLACED = registerKey("green_weeping_mei_placed");
    public static final ResourceKey<PlacedFeature> VERSICOLOR_WEEPING_MEI_PLACED = registerKey("versicolor_weeping_mei_placed");
    public static final ResourceKey<PlacedFeature> DOUBLE_WHITE_MEI_SNOW = registerKey("double_white_mei_snow");
    public static final ResourceKey<PlacedFeature> WHITE_MEI_SNOW = registerKey("white_mei_snow");
    public static final ResourceKey<PlacedFeature> WHITE_WEEPING_MEI_SNOW = registerKey("white_weeping_mei_snow");
    public static final ResourceKey<PlacedFeature> GREEN_WEEPING_MEI_SNOW = registerKey("green_weeping_mei_snow");
    public static final ResourceKey<PlacedFeature> SNOW_RED_MEI_PLACED = registerKey("snow_red_mei_placed");
    public static final ResourceKey<PlacedFeature> SNOW_WHITE_MEI_PLACED = registerKey("snow_white_mei_placed");
    public static final ResourceKey<PlacedFeature> SNOW_PINK_MEI_PLACED = registerKey("snow_pink_mei_placed");
    public static final ResourceKey<PlacedFeature> SNOW_DOUBLE_PINK_MEI_PLACED = registerKey("snow_double_pink_mei_placed");
    public static final ResourceKey<PlacedFeature> SNOW_DOUBLE_WHITE_MEI_PLACED = registerKey("snow_double_white_mei_placed");
    public static final ResourceKey<PlacedFeature> SNOW_GREEN_CALYX_MEI_PLACED = registerKey("snow_green_calyx_mei_placed");
    public static final ResourceKey<PlacedFeature> SNOW_FLAVESCENS_MEI_PLACED = registerKey("snow_flavescens_mei_placed");
    public static final ResourceKey<PlacedFeature> SNOW_VERSICOLOR_MEI_PLACED = registerKey("snow_versicolor_mei_placed");
    public static final ResourceKey<PlacedFeature> UPRIGHT_CRABAPPLE_PLACED = registerKey("upright_crabapple_placed");
    public static final ResourceKey<PlacedFeature> UPRIGHT_CRABAPPLE_GROVE = registerKey("upright_crabapple_grove");
    public static final ResourceKey<PlacedFeature> UPRIGHT_CRABAPPLE_PENGLAI = registerKey("upright_crabapple_penglai");
    public static final ResourceKey<PlacedFeature> WHITE_CRABAPPLE_PLACED = registerKey("white_crabapple_placed");
    public static final ResourceKey<PlacedFeature> GOLDEN_CRABAPPLE_PLACED = registerKey("golden_crabapple_placed");
    public static final ResourceKey<PlacedFeature> GOLDEN_CRABAPPLE_FIELDS = registerKey("golden_crabapple_fields");
    public static final ResourceKey<PlacedFeature> GOLDEN_CRABAPPLE_GOLD_PLACED = registerKey("golden_crabapple_gold_placed");
    public static final ResourceKey<PlacedFeature> WEEPING_CRABAPPLE_PLACED = registerKey("weeping_crabapple_placed");
    public static final ResourceKey<PlacedFeature> WEEPING_CRABAPPLE_PEONY = registerKey("weeping_crabapple_peony");
    public static final ResourceKey<PlacedFeature> WEEPING_CRABAPPLE_FIELDS = registerKey("weeping_crabapple_fields");
    public static final ResourceKey<PlacedFeature> WEEPING_CRABAPPLE_GROVE = registerKey("weeping_crabapple_grove");
    public static final ResourceKey<PlacedFeature> WEEPING_CRABAPPLE_PENGLAI = registerKey("weeping_crabapple_penglai");
    public static final ResourceKey<PlacedFeature> PINK_APRICOT_PLACED = registerKey("pink_apricot_placed");
    public static final ResourceKey<PlacedFeature> PINK_APRICOT_FIELDS = registerKey("pink_apricot_fields");
    public static final ResourceKey<PlacedFeature> WHITE_APRICOT_PLACED = registerKey("white_apricot_placed");
    public static final ResourceKey<PlacedFeature> CLOUD_APRICOT_PLACED = registerKey("cloud_apricot_placed");
    public static final ResourceKey<PlacedFeature> PINK_APRICOT_PLATEAU_1 = registerKey("pink_apricot_plateau_1");
    public static final ResourceKey<PlacedFeature> WHITE_APRICOT_PLATEAU_1 = registerKey("white_apricot_plateau_1");
    public static final ResourceKey<PlacedFeature> PINK_APRICOT_PLATEAU_2 = registerKey("pink_apricot_plateau_2");
    public static final ResourceKey<PlacedFeature> WHITE_APRICOT_PLATEAU_2 = registerKey("white_apricot_plateau_2");
    public static final ResourceKey<PlacedFeature> ORNAMENTAL_PEACH_PLACED = registerKey("ornamental_peach_placed");
    public static final ResourceKey<PlacedFeature> ORNAMENTAL_PEACH_RED_PLACED = registerKey("ornamental_peach_red_placed");
    public static final ResourceKey<PlacedFeature> ORNAMENTAL_PEACH_GROVE_PLACED = registerKey("ornamental_peach_grove_placed");
    public static final ResourceKey<PlacedFeature> ORNAMENTAL_PEACH_FIELDS = registerKey("ornamental_peach_fields");
    public static final ResourceKey<PlacedFeature> WILD_PEACH_PLACED = registerKey("wild_peach_placed");
    public static final ResourceKey<PlacedFeature> ANCIENT_WILD_PEACH_PLACED = registerKey("ancient_wild_peach_placed");
    public static final ResourceKey<PlacedFeature> WHITE_PEACH_PLACED = registerKey("white_peach_placed");
    public static final ResourceKey<PlacedFeature> IMMORTAL_PEACH_PLACED = registerKey("immortal_peach_placed");
    public static final ResourceKey<PlacedFeature> PEAR_PLACED = registerKey("pear_placed");
    public static final ResourceKey<PlacedFeature> PEAR_FIELDS = registerKey("pear_fields");
    public static final ResourceKey<PlacedFeature> PEAR_WOODS = registerKey("pear_woods");
    public static final ResourceKey<PlacedFeature> FLOWERING_PURPLE_LEAF_PLUM_PLACED = registerKey("flowering_purple_leaf_plum_placed");
    public static final ResourceKey<PlacedFeature> FLOWERING_PURPLE_LEAF_PLUM_FIELDS = registerKey("flowering_purple_leaf_plum_fields");
    public static final ResourceKey<PlacedFeature> PURPLE_LEAF_PLUM_PLACED = registerKey("purple_leaf_plum_placed");
    public static final ResourceKey<PlacedFeature> FLOWERING_PURPLE_LEAF_PLUM_CLOUD_PLACED = registerKey("flowering_purple_leaf_plum_cloud_placed");
    public static final ResourceKey<PlacedFeature> PURPLE_LEAF_PLUM_CLOUD_PLACED = registerKey("purple_leaf_plum_cloud_placed");
    public static final ResourceKey<PlacedFeature> GOLDEN_OSMANTHUS_PLACED = registerKey("golden_osmanthus_placed");
    public static final ResourceKey<PlacedFeature> ORANGE_OSMANTHUS_PLACED = registerKey("orange_osmanthus_placed");
    public static final ResourceKey<PlacedFeature> ORANGE_OSMANTHUS_FIELDS = registerKey("orange_osmanthus_fields");
    public static final ResourceKey<PlacedFeature> WHITE_OSMANTHUS_PLACED = registerKey("white_osmanthus_placed");
    public static final ResourceKey<PlacedFeature> ANCIENT_GOLDEN_OSMANTHUS_PLACED = registerKey("ancient_golden_osmanthus_placed");
    public static final ResourceKey<PlacedFeature> ANCIENT_ORANGE_OSMANTHUS_PLACED = registerKey("ancient_orange_osmanthus_placed");
    public static final ResourceKey<PlacedFeature> ANCIENT_WHITE_OSMANTHUS_PLACED = registerKey("ancient_white_osmanthus_placed");
    public static final ResourceKey<PlacedFeature> ANCIENT_WHITE_OSMANTHUS_PLAIN = registerKey("ancient_white_osmanthus_plain");
    public static final ResourceKey<PlacedFeature> GOLDEN_GINKGO_PLACED = registerKey("golden_ginkgo_placed");
    public static final ResourceKey<PlacedFeature> GOLDEN_GINKGO_FOREST = registerKey("golden_ginkgo_forest");
    public static final ResourceKey<PlacedFeature> GREEN_GINKGO_PLACED = registerKey("green_ginkgo_placed");
    public static final ResourceKey<PlacedFeature> ANCIENT_GREEN_GINKGO_LONGEVITY = registerKey("ancient_green_ginkgo_longevity");
    public static final ResourceKey<PlacedFeature> YELLOW_CHINESE_PARASOL_PLACED = registerKey("yellow_chinese_parasol_placed");
    public static final ResourceKey<PlacedFeature> YELLOW_CHINESE_PARASOL_PLACED2 = registerKey("yellow_chinese_parasol_placed2");
    public static final ResourceKey<PlacedFeature> GREEN_CHINESE_PARASOL_PLACED = registerKey("green_chinese_parasol_placed");
    public static final ResourceKey<PlacedFeature> GREEN_CHINESE_PARASOL_PLACED2 = registerKey("green_chinese_parasol_placed2");
    public static final ResourceKey<PlacedFeature> SWEETGUM_PLACED = registerKey("sweetgum_placed");
    public static final ResourceKey<PlacedFeature> SWEETGUM_ROSE_PLACED = registerKey("sweetgum_rose_placed");
    public static final ResourceKey<PlacedFeature> CAMPHOR_PLACED = registerKey("camphor_placed");
    public static final ResourceKey<PlacedFeature> CAMPHOR_PEACH_PLACED = registerKey("camphor_peach_placed");
    public static final ResourceKey<PlacedFeature> CAMPHOR_YUNMENG_PLACED = registerKey("camphor_yunmeng_placed");
    public static final ResourceKey<PlacedFeature> CAMPHOR_VALLEY_PLACED = registerKey("camphor_valley_placed");
    public static final ResourceKey<PlacedFeature> CAMPHOR_PLAIN_PLACED = registerKey("camphor_plain_placed");
    public static final ResourceKey<PlacedFeature> CAMPHOR_WOODS_PLACED = registerKey("camphor_woods_placed");
    public static final ResourceKey<PlacedFeature> CAMPHOR_ROSE_PLACED = registerKey("camphor_rose_placed");
    public static final ResourceKey<PlacedFeature> SMALL_CAMPHOR_WOODS_PLACED = registerKey("small_camphor_woods_placed");
    public static final ResourceKey<PlacedFeature> ANCIENT_CAMPHOR_PLACED = registerKey("ancient_camphor_placed");
    public static final ResourceKey<PlacedFeature> ANCIENT_CAMPHOR_LONGEVITY = registerKey("ancient_camphor_longevity");
    public static final ResourceKey<PlacedFeature> DOVE_TREE_PLACED = registerKey("dove_tree_placed");
    public static final ResourceKey<PlacedFeature> DOVE_TREE_TIANFU = registerKey("dove_tree_tianfu");
    public static final ResourceKey<PlacedFeature> CHINABERRY_PLACED = registerKey("chinaberry_placed");
    public static final ResourceKey<PlacedFeature> CHINABERRY_FIELDS = registerKey("chinaberry_fields");
    public static final ResourceKey<PlacedFeature> CHINABERRY_WOODS_PLACED = registerKey("chinaberry_woods_placed");
    public static final ResourceKey<PlacedFeature> CHINABERRY_SMALL_PLACED = registerKey("chinaberry_small_placed");
    public static final ResourceKey<PlacedFeature> CHINABERRY_PLAIN_PLACED = registerKey("chinaberry_plain_placed");
    public static final ResourceKey<PlacedFeature> DESERT_POPLAR_0_PLACED = registerKey("desert_poplar_0_placed");
    public static final ResourceKey<PlacedFeature> DESERT_POPLAR_1_PLACED = registerKey("desert_poplar_1_placed");
    public static final ResourceKey<PlacedFeature> DESERT_POPLAR_2_PLACED = registerKey("desert_poplar_2_placed");
    public static final ResourceKey<PlacedFeature> DESERT_POPLAR_3_PLACED = registerKey("desert_poplar_3_placed");
    public static final ResourceKey<PlacedFeature> DESERT_POPLAR_4_PLACED = registerKey("desert_poplar_4_placed");
    public static final ResourceKey<PlacedFeature> AZALEA_TREE_PLACED = registerKey("azalea_tree_placed");
    public static final ResourceKey<PlacedFeature> RED_AZALEA_TREE_PLACED = registerKey("red_azalea_tree_placed");
    public static final ResourceKey<PlacedFeature> MAYING_RHODODENDRON_TREE_PLACED = registerKey("maying_rhododendron_tree_placed");
    public static final ResourceKey<PlacedFeature> DEWDROP_RHODODENDRON_TREE_PLACED = registerKey("dewdrop_rhododendron_tree_placed");
    public static final ResourceKey<PlacedFeature> CHARMING_RHODODENDRON_TREE_PLACED = registerKey("charming_rhododendron_tree_placed");
    public static final ResourceKey<PlacedFeature> GREAT_WHITE_RHODODENDRON_TREE_PLACED = registerKey("great_white_rhododendron_tree_placed");
    public static final ResourceKey<PlacedFeature> PURPLE_RHODODENDRON_TREE_PLACED = registerKey("purple_rhododendron_tree_placed");
    public static final ResourceKey<PlacedFeature> PINK_RHODODENDRON_TREE_PLACED = registerKey("pink_rhododendron_tree_placed");
    public static final ResourceKey<PlacedFeature> CHINESE_AZALEA_TREE_PLACED = registerKey("chinese_azalea_tree_placed");
    public static final ResourceKey<PlacedFeature> CAMELLIA_TREE_PLACED = registerKey("camellia_tree_placed");
    public static final ResourceKey<PlacedFeature> WHITE_CAMELLIA_TREE_PLACED = registerKey("white_camellia_tree_placed");
    public static final ResourceKey<PlacedFeature> PINK_CAMELLIA_TREE_PLACED = registerKey("pink_camellia_tree_placed");
    public static final ResourceKey<PlacedFeature> CRAPE_MYRTLE_TREE_GARDEN = registerKey("crape_myrtle_tree_garden");
    public static final ResourceKey<PlacedFeature> RED_CRAPE_MYRTLE_TREE_GARDEN = registerKey("red_crape_myrtle_tree_garden");
    public static final ResourceKey<PlacedFeature> PINK_CRAPE_MYRTLE_TREE_GARDEN = registerKey("pink_crape_myrtle_tree_garden");
    public static final ResourceKey<PlacedFeature> WHITE_CRAPE_MYRTLE_TREE_GARDEN = registerKey("white_crape_myrtle_tree_garden");
    public static final ResourceKey<PlacedFeature> WISTERIA_TREE_PLACED = registerKey("wisteria_tree_placed");
    public static final ResourceKey<PlacedFeature> WISTERIA_TREE_FIELDS = registerKey("wisteria_tree_fields");
    public static final ResourceKey<PlacedFeature> WISTERIA_TREE_VALLEY = registerKey("wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> PURPLE_WISTERIA_TREE_VALLEY = registerKey("purple_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> WHITE_WISTERIA_TREE_VALLEY = registerKey("white_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> RED_WISTERIA_TREE_VALLEY = registerKey("red_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> BLUE_WISTERIA_TREE_VALLEY = registerKey("blue_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> TALL_WISTERIA_TREE_VALLEY = registerKey("tall_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> TALL_PURPLE_WISTERIA_TREE_VALLEY = registerKey("tall_purple_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> TALL_WHITE_WISTERIA_TREE_VALLEY = registerKey("tall_white_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> TALL_RED_WISTERIA_TREE_VALLEY = registerKey("tall_red_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> TALL_BLUE_WISTERIA_TREE_VALLEY = registerKey("tall_blue_wisteria_tree_valley");
    public static final ResourceKey<PlacedFeature> TALL_WISTERIA_TREE_VALLEY_2 = registerKey("tall_wisteria_tree_valley_2");
    public static final ResourceKey<PlacedFeature> TALL_PURPLE_WISTERIA_TREE_VALLEY_2 = registerKey("tall_purple_wisteria_tree_valley_2");
    public static final ResourceKey<PlacedFeature> TALL_WHITE_WISTERIA_TREE_VALLEY_2 = registerKey("tall_white_wisteria_tree_valley_2");
    public static final ResourceKey<PlacedFeature> TALL_RED_WISTERIA_TREE_VALLEY_2 = registerKey("tall_red_wisteria_tree_valley_2");
    public static final ResourceKey<PlacedFeature> TALL_BLUE_WISTERIA_TREE_VALLEY_2 = registerKey("tall_blue_wisteria_tree_valley_2");
    public static final ResourceKey<PlacedFeature> TAIWAN_CHERRY_PLACED =registerKey("taiwan_cherry_placed");
    public static final ResourceKey<PlacedFeature> TAIWAN_CHERRY_FIELDS =registerKey("taiwan_cherry_fields");
    public static final ResourceKey<PlacedFeature> MEGA_PINE_LONGEVITY = registerKey("mega_pine_longevity");
    //village
    public static final ResourceKey<PlacedFeature> WEEPING_MEI = registerKey("weeping_mei");
    public static final ResourceKey<PlacedFeature> PINK_APRICOT = registerKey("pink_apricot");
    public static final ResourceKey<PlacedFeature> WHITE_APRICOT = registerKey("white_apricot");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, ANCIENT_RED_MEI_SNOW_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_RED_MEI_WITH_SNOW),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05F, 1), ModBlocks.RED_MEI_SAPLING.get()));
        register(context, RED_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.RED_MEI_WITH_SNOW),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.RED_MEI_SAPLING.get()));

        register(context, WHITE_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.WHITE_MEI_SAPLING.get()));
        register(context, PINK_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.PINK_MEI_SAPLING.get()));

        register(context, DOUBLE_PINK_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DOUBLE_PINK_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1F, 1), ModBlocks.DOUBLE_PINK_MEI_SAPLING.get()));
        register(context, CAMPHOR_YUNMENG_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CAMPHOR_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.2F, 2), ModBlocks.DOUBLE_PINK_MEI_SAPLING.get()));

        register(context, GREEN_CALYX_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GREEN_CALYX_MEI_WITH_SNOW),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.GREEN_CALYX_MEI_SAPLING.get()));
        register(context, FLAVESCENS_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.FLAVESCENS_MEI_WITH_SNOW),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1F, 1), ModBlocks.FLAVESCENS_MEI_SAPLING.get()));

        register(context, PINK_WEEPING_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_WEEPING_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5F, 1), ModBlocks.PINK_WEEPING_MEI_SAPLING.get()));
        register(context, GREEN_WEEPING_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GREEN_WEEPING_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.GREEN_WEEPING_MEI_SAPLING.get()));
        register(context, VERSICOLOR_WEEPING_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.VERSICOLOR_WEEPING_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.VERSICOLOR_WEEPING_MEI_SAPLING.get()));
        register(context, UPRIGHT_CRABAPPLE_PENGLAI, configuredFeatures.getOrThrow(ModTreeFeatures.UPRIGHT_CRABAPPLE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.UPRIGHT_CRABAPPLE_SAPLING.get()));
        register(context, WEEPING_CRABAPPLE_PENGLAI, configuredFeatures.getOrThrow(ModTreeFeatures.WEEPING_CRABAPPLE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.WEEPING_CRABAPPLE_SAPLING.get()));
        register(context, CLOUD_APRICOT_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CLOUD_APRICOT),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CLOUD_APRICOT_SAPLING.get()));
        register(context, IMMORTAL_PEACH_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.IMMORTAL_PEACH),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.IMMORTAL_PEACH_SAPLING.get()));

        register(context, DOUBLE_WHITE_MEI_SNOW, configuredFeatures.getOrThrow(ModTreeFeatures.DOUBLE_WHITE_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.DOUBLE_WHITE_MEI_SAPLING.get()));
        register(context, WHITE_MEI_SNOW, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.GREEN_CALYX_MEI_SAPLING.get()));
        register(context, WHITE_WEEPING_MEI_SNOW, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_WEEPING_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.2f, 1), ModBlocks.WHITE_WEEPING_MEI_SAPLING.get()));
        register(context, GREEN_WEEPING_MEI_SNOW, configuredFeatures.getOrThrow(ModTreeFeatures.GREEN_WEEPING_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.2f, 1), ModBlocks.GREEN_WEEPING_MEI_SAPLING.get()));

        register(context, SNOW_RED_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.RED_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.RED_MEI_SAPLING.get()));
        register(context, SNOW_WHITE_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 0), ModBlocks.WHITE_MEI_SAPLING.get()));
        register(context, SNOW_PINK_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 0), ModBlocks.PINK_MEI_SAPLING.get()));
        register(context, SNOW_DOUBLE_PINK_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DOUBLE_PINK_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 0), ModBlocks.DOUBLE_PINK_MEI_SAPLING.get()));
        register(context, SNOW_DOUBLE_WHITE_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DOUBLE_WHITE_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 0), ModBlocks.DOUBLE_WHITE_MEI_SAPLING.get()));
        register(context, SNOW_GREEN_CALYX_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GREEN_CALYX_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.GREEN_CALYX_MEI_SAPLING.get()));
        register(context, SNOW_FLAVESCENS_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.FLAVESCENS_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.FLAVESCENS_MEI_SAPLING.get()));
        register(context, SNOW_VERSICOLOR_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.VERSICOLOR_MEI_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.VERSICOLOR_MEI_SAPLING.get()));
        register(context, GOLDEN_MEI_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GOLDEN_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 1), ModBlocks.GOLDEN_MEI_SAPLING.get()));

        register(context, GOLDEN_CRABAPPLE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GOLDEN_CRABAPPLE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.GOLDEN_CRABAPPLE_SAPLING.get()));
        register(context, WEEPING_CRABAPPLE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WEEPING_CRABAPPLE_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.WEEPING_CRABAPPLE_SAPLING.get()));
        register(context, PINK_APRICOT_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_APRICOT_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.PINK_APRICOT_SAPLING.get()));
        register(context, ORNAMENTAL_PEACH_GROVE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ORNAMENTAL_PEACH_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.ORNAMENTAL_PEACH_SAPLING.get()));
        register(context, PEAR_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PEAR_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.PEAR_SAPLING.get()));
        register(context, FLOWERING_PURPLE_LEAF_PLUM_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.FLOWERING_PURPLE_LEAF_PLUM_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0 ,0.25F, 1), ModBlocks.FLOWERING_PURPLE_LEAF_PLUM_SAPLING.get()));
        register(context, ORANGE_OSMANTHUS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ORANGE_OSMANTHUS_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.ORANGE_OSMANTHUS_SAPLING.get()));
        register(context, CHINABERRY_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CHINABERRY_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CHINABERRY_SAPLING.get()));
        register(context, WISTERIA_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PURPLE_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TAIWAN_CHERRY_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.TAIWAN_CHERRY_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.TAIWAN_CHERRY_SAPLING.get()));
        register(context, GOLDEN_CRABAPPLE_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.GOLDEN_CRABAPPLE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.01f, 1), ModBlocks.GOLDEN_CRABAPPLE_SAPLING.get()));
        register(context, WEEPING_CRABAPPLE_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.WEEPING_CRABAPPLE_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025f, 1), ModBlocks.WEEPING_CRABAPPLE_SAPLING.get()));
        register(context, PINK_APRICOT_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_APRICOT_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025f, 1), ModBlocks.PINK_APRICOT_SAPLING.get()));
        register(context, ORNAMENTAL_PEACH_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.ORNAMENTAL_PEACH_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025f, 1), ModBlocks.ORNAMENTAL_PEACH_SAPLING.get()));
        register(context, PEAR_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.PEAR_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025f, 1), ModBlocks.PEAR_SAPLING.get()));
        register(context, FLOWERING_PURPLE_LEAF_PLUM_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.FLOWERING_PURPLE_LEAF_PLUM_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0 ,0.025F, 1), ModBlocks.FLOWERING_PURPLE_LEAF_PLUM_SAPLING.get()));
        register(context, ORANGE_OSMANTHUS_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.ORANGE_OSMANTHUS_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025f, 1), ModBlocks.ORANGE_OSMANTHUS_SAPLING.get()));
        register(context, CHINABERRY_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.CHINABERRY_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025f, 1), ModBlocks.CHINABERRY_SAPLING.get()));
        register(context, WISTERIA_TREE_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.PURPLE_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TAIWAN_CHERRY_FIELDS, configuredFeatures.getOrThrow(ModTreeFeatures.TAIWAN_CHERRY_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.025f, 1), ModBlocks.TAIWAN_CHERRY_SAPLING.get()));

        register(context, UPRIGHT_CRABAPPLE_GROVE, configuredFeatures.getOrThrow(ModTreeFeatures.UPRIGHT_CRABAPPLE_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.05f, 1), ModBlocks.UPRIGHT_CRABAPPLE_SAPLING.get()));
        register(context, WEEPING_CRABAPPLE_GROVE, configuredFeatures.getOrThrow(ModTreeFeatures.WEEPING_CRABAPPLE_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.05f, 1), ModBlocks.WEEPING_CRABAPPLE_SAPLING.get()));
        
        register(context, WILD_PEACH_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WILD_PEACH_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 1), ModBlocks.WILD_PEACH_SAPLING.get()));
        register(context, ORNAMENTAL_PEACH_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ORNAMENTAL_PEACH_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 1), ModBlocks.ORNAMENTAL_PEACH_SAPLING.get()));
        register(context, WHITE_PEACH_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_PEACH_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 1), ModBlocks.WHITE_PEACH_SAPLING.get()));
        register(context, CAMPHOR_PEACH_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CAMPHOR),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2F, 1), ModBlocks.CAMPHOR_SAPLING.get()));
        register(context, ANCIENT_WILD_PEACH_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_WILD_PEACH),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05F, 1), ModBlocks.CAMPHOR_SAPLING.get()));

        register(context, GOLDEN_GINKGO_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GOLDEN_GINKGO_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.1f, 1), ModBlocks.GOLDEN_GINKGO_SAPLING.get()));
        register(context, YELLOW_CHINESE_PARASOL_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.YELLOW_CHINESE_PARASOL_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.YELLOW_CHINESE_PARASOL_SAPLING.get()));
        register(context, SWEETGUM_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.SWEETGUM_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.SWEETGUM_SAPLING.get()));
        register(context, GOLDEN_OSMANTHUS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GOLDEN_OSMANTHUS_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.2f, 1), ModBlocks.GOLDEN_OSMANTHUS_SAPLING.get()));
        register(context, PURPLE_LEAF_PLUM_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PURPLE_LEAF_PLUM_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2 ,0.1F, 1), ModBlocks.PURPLE_LEAF_PLUM_SAPLING.get()));

        register(context, YELLOW_CHINESE_PARASOL_PLACED2, configuredFeatures.getOrThrow(ModTreeFeatures.YELLOW_CHINESE_PARASOL_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.2f, 1), ModBlocks.YELLOW_CHINESE_PARASOL_SAPLING.get()));
        register(context, GREEN_CHINESE_PARASOL_PLACED2, configuredFeatures.getOrThrow(ModTreeFeatures.GREEN_CHINESE_PARASOL),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.2f, 1), ModBlocks.GREEN_CHINESE_PARASOL_SAPLING.get()));

        register(context, CAMPHOR_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CAMPHOR_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.1F, 1), ModBlocks.CAMPHOR_SAPLING.get()));
        register(context, ANCIENT_CAMPHOR_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_CAMPHOR),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1F, 1), ModBlocks.CAMPHOR_SAPLING.get()));
        register(context, GREEN_CHINESE_PARASOL_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GREEN_CHINESE_PARASOL),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.GREEN_CHINESE_PARASOL_SAPLING.get()));
        register(context, GREEN_GINKGO_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GREEN_GINKGO),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1f, 1), ModBlocks.GREEN_GINKGO_SAPLING.get()));
        register(context, DOVE_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DOVE_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 1), ModBlocks.DOVE_TREE_SAPLING.get()));

        register(context, ANCIENT_CAMPHOR_LONGEVITY, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_CAMPHOR),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.05F, 1), ModBlocks.CAMPHOR_SAPLING.get()));
        register(context, ANCIENT_GREEN_GINKGO_LONGEVITY, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_GREEN_GINKGO),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.05F, 1), ModBlocks.CAMPHOR_SAPLING.get()));
        register(context, MEGA_PINE_LONGEVITY, configuredFeatures.getOrThrow(TreeFeatures.MEGA_PINE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.05F, 1), ModBlocks.CAMPHOR_SAPLING.get()));

        register(context, CAMELLIA_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CAMELLIA_TREE_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 1), ModBlocks.CAMELLIA.get()));
        register(context, WHITE_CAMELLIA_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_CAMELLIA_TREE_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 1), ModBlocks.WHITE_CAMELLIA.get()));
        register(context, PINK_CAMELLIA_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_CAMELLIA_TREE_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 1), ModBlocks.PINK_CAMELLIA.get()));
        register(context, WHITE_APRICOT_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_APRICOT_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.WHITE_APRICOT_SAPLING.get()));
        register(context, CAMPHOR_VALLEY_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CAMPHOR_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.CAMPHOR_SAPLING.get()));

        register(context, WHITE_OSMANTHUS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_OSMANTHUS_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 1), ModBlocks.WHITE_OSMANTHUS_SAPLING.get()));
        register(context, ANCIENT_GOLDEN_OSMANTHUS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_GOLDEN_OSMANTHUS),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.WHITE_OSMANTHUS_SAPLING.get()));
        register(context, ANCIENT_ORANGE_OSMANTHUS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_ORANGE_OSMANTHUS),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.WHITE_OSMANTHUS_SAPLING.get()));
        register(context, ANCIENT_WHITE_OSMANTHUS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_WHITE_OSMANTHUS),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.WHITE_OSMANTHUS_SAPLING.get()));

        register(context, AZALEA_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.FLOWERING_AZALEA_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 1), Blocks.AZALEA));
        register(context, RED_AZALEA_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.RED_AZALEA_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.RED_AZALEA.get()));
        register(context, MAYING_RHODODENDRON_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.MAYING_RHODODENDRON_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.MAYING_RHODODENDRON.get()));
        register(context, DEWDROP_RHODODENDRON_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DEWDROP_RHODODENDRON_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.DEWDROP_RHODODENDRON.get()));
        register(context, CHARMING_RHODODENDRON_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CHARMING_RHODODENDRON_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 1), ModBlocks.CHARMING_RHODODENDRON.get()));
        register(context, GREAT_WHITE_RHODODENDRON_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GREAT_WHITE_RHODODENDRON_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.GREAT_WHITE_RHODODENDRON.get()));
        register(context, PURPLE_RHODODENDRON_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PURPLE_RHODODENDRON_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.PURPLE_RHODODENDRON.get()));
        register(context, PINK_RHODODENDRON_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_RHODODENDRON_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.PINK_RHODODENDRON.get()));
        register(context, CHINESE_AZALEA_TREE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CHINESE_AZALEA_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.CHINESE_AZALEA.get()));

        register(context, RED_MEI_RED_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.RED_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.RED_MEI_SAPLING.get()));
        register(context, ORNAMENTAL_PEACH_RED_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.ORNAMENTAL_PEACH),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.ORNAMENTAL_PEACH_SAPLING.get()));

        register(context, WEEPING_CRABAPPLE_PEONY, configuredFeatures.getOrThrow(ModTreeFeatures.WEEPING_CRABAPPLE_BEES_1),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 1), ModBlocks.UPRIGHT_CRABAPPLE_SAPLING.get()));

        register(context, UPRIGHT_CRABAPPLE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.UPRIGHT_CRABAPPLE_BEES_1),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.01f, 1), ModBlocks.UPRIGHT_CRABAPPLE_SAPLING.get()));
        register(context, WHITE_CRABAPPLE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_CRABAPPLE_BEES_1),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.02f, 1), ModBlocks.WHITE_CRABAPPLE_SAPLING.get()));

        register(context, DESERT_POPLAR_0_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DESERT_POPLAR_0),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 3), ModBlocks.DESERT_POPLAR_SAPLING.get()));
        register(context, DESERT_POPLAR_1_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DESERT_POPLAR_1),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 5), ModBlocks.DESERT_POPLAR_SAPLING.get()));
        register(context, DESERT_POPLAR_2_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DESERT_POPLAR_2),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 5), ModBlocks.DESERT_POPLAR_SAPLING.get()));
        register(context, DESERT_POPLAR_3_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DESERT_POPLAR_3),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 3), ModBlocks.DESERT_POPLAR_SAPLING.get()));
        register(context, DESERT_POPLAR_4_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.DESERT_POPLAR_3),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 2), ModBlocks.DESERT_POPLAR_SAPLING.get()));

        register(context, GOLDEN_MEI_GOLD_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GOLDEN_MEI),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 2), ModBlocks.DESERT_POPLAR_SAPLING.get()));
        register(context, GOLDEN_CRABAPPLE_GOLD_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.GOLDEN_CRABAPPLE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 2), ModBlocks.DESERT_POPLAR_SAPLING.get()));

        register(context, SWEETGUM_ROSE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.SWEETGUM_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(4, 0.1f, 1), ModBlocks.SWEETGUM_SAPLING.get()));
        register(context, CAMPHOR_ROSE_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.NEW_CAMPHOR_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(2, 0.1F, 1), ModBlocks.CAMPHOR_SAPLING.get()));

        register(context, CRAPE_MYRTLE_TREE_GARDEN, configuredFeatures.getOrThrow(ModTreeFeatures.CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, RED_CRAPE_MYRTLE_TREE_GARDEN, configuredFeatures.getOrThrow(ModTreeFeatures.RED_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.RED_CRAPE_MYRTLE_SAPLING.get()));
        register(context, PINK_CRAPE_MYRTLE_TREE_GARDEN, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.PINK_CRAPE_MYRTLE_SAPLING.get()));
        register(context, WHITE_CRAPE_MYRTLE_TREE_GARDEN, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.WHITE_CRAPE_MYRTLE_SAPLING.get()));

        register(context, WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, PURPLE_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.PURPLE_WISTERIA_TREE_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 0), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, RED_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.RED_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 0), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, WHITE_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.5f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, BLUE_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.BLUE_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.5f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_PURPLE_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_PURPLE_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_RED_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_RED_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_WHITE_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_WHITE_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 0), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_BLUE_WISTERIA_TREE_VALLEY, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_BLUE_WISTERIA_TREE),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.5f, 0), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_WISTERIA_TREE_VALLEY_2, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_WISTERIA_TREE_2),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_PURPLE_WISTERIA_TREE_VALLEY_2, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_PURPLE_WISTERIA_TREE_2),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_RED_WISTERIA_TREE_VALLEY_2, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_RED_WISTERIA_TREE_2),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.25f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_WHITE_WISTERIA_TREE_VALLEY_2, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_WHITE_WISTERIA_TREE_2),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));
        register(context, TALL_BLUE_WISTERIA_TREE_VALLEY_2, configuredFeatures.getOrThrow(ModTreeFeatures.TALL_BLUE_WISTERIA_TREE_2),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.5f, 1), ModBlocks.CRAPE_MYRTLE_SAPLING.get()));

        register(context, CHINABERRY_WOODS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CHINABERRY_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.2f, 1), ModBlocks.CHINABERRY_SAPLING.get()));
        register(context, CHINABERRY_SMALL_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CHINABERRY_SMALL),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(4, 0.2f, 1), ModBlocks.CHINABERRY_SAPLING.get()));
        register(context, CAMPHOR_WOODS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CAMPHOR_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 1), ModBlocks.CAMPHOR_SAPLING.get()));
        register(context, SMALL_CAMPHOR_WOODS_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.SMALL_CAMPHOR),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.1f, 1), ModBlocks.CAMPHOR_SAPLING.get()));

        register(context, PEAR_WOODS, configuredFeatures.getOrThrow(ModTreeFeatures.PEAR_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(3, 0.1f, 1), ModBlocks.PEAR_SAPLING.get()));

        register(context, CAMPHOR_PLAIN_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CAMPHOR_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 5), ModBlocks.CAMPHOR_SAPLING.get()));
        register(context, CHINABERRY_PLAIN_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.CHINABERRY_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 4), ModBlocks.CHINABERRY_SAPLING.get()));
        register(context, ANCIENT_WHITE_OSMANTHUS_PLAIN, configuredFeatures.getOrThrow(ModTreeFeatures.ANCIENT_WHITE_OSMANTHUS),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 3), ModBlocks.CHINABERRY_SAPLING.get()));

        register(context, DOVE_TREE_TIANFU, configuredFeatures.getOrThrow(ModTreeFeatures.DOVE_TREE_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 5), ModBlocks.DOVE_TREE_SAPLING.get()));

        register(context, FLOWERING_PURPLE_LEAF_PLUM_CLOUD_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.FLOWERING_PURPLE_LEAF_PLUM_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(5 ,0.1F, 1), ModBlocks.FLOWERING_PURPLE_LEAF_PLUM_SAPLING.get()));
        register(context, PURPLE_LEAF_PLUM_CLOUD_PLACED, configuredFeatures.getOrThrow(ModTreeFeatures.PURPLE_LEAF_PLUM_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(5 ,0.1F, 1), ModBlocks.PURPLE_LEAF_PLUM_SAPLING.get()));

        register(context, GOLDEN_GINKGO_FOREST, configuredFeatures.getOrThrow(ModTreeFeatures.GOLDEN_GINKGO_WITH_FALLEN_LOG),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(12, 0.2f, 1), ModBlocks.GOLDEN_GINKGO_SAPLING.get()));

        register(context, PINK_APRICOT_PLATEAU_1, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_APRICOT_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 1), ModBlocks.PINK_APRICOT_SAPLING.get()));
        register(context, WHITE_APRICOT_PLATEAU_1, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_APRICOT_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 1), ModBlocks.WHITE_APRICOT_SAPLING.get()));
        register(context, PINK_APRICOT_PLATEAU_2, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_APRICOT_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 2), ModBlocks.PINK_APRICOT_SAPLING.get()));
        register(context, WHITE_APRICOT_PLATEAU_2, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_APRICOT_BEES),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.2f, 2), ModBlocks.WHITE_APRICOT_SAPLING.get()));

        register(context, WEEPING_MEI, configuredFeatures.getOrThrow(ModTreeFeatures.RED_WEEPING_MEI),
                List.of(BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(ModBlocks.RED_WEEPING_MEI_SAPLING.get().defaultBlockState(), BlockPos.ZERO))));
        register(context, PINK_APRICOT, configuredFeatures.getOrThrow(ModTreeFeatures.PINK_APRICOT),
                List.of(BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(ModBlocks.PINK_APRICOT_SAPLING.get().defaultBlockState(), BlockPos.ZERO))));
        register(context, WHITE_APRICOT, configuredFeatures.getOrThrow(ModTreeFeatures.WHITE_APRICOT),
                List.of(BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(ModBlocks.WHITE_APRICOT_SAPLING.get().defaultBlockState(), BlockPos.ZERO))));
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.parse(OrnPlants.MODID + ":" + name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
