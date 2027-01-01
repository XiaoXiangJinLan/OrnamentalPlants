package com.jinlan.ornplants.worldgen.features;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.block.WeepingBlocks.HangingPeachBlock;
import com.jinlan.ornplants.block.WeepingBlocks.WisteriaBlock;
import com.jinlan.ornplants.feature.blockstateproviders.VersicolorMeiLeavesProvider;
import com.jinlan.ornplants.feature.foliageplacers.*;
import com.jinlan.ornplants.feature.treedecorators.*;
import com.jinlan.ornplants.feature.trunkplacers.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.VegetationFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.util.valueproviders.WeightedListInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.*;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.BeehiveDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.PlaceOnGroundDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.*;

import java.util.List;
import java.util.OptionalInt;

public class ModTreeFeatures {
    //mei
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_RED_MEI = registerKey("ancient_red_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_MEI = registerKey("red_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_MEI_BEES = registerKey("red_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_RED_MEI_WITH_SNOW = registerKey("ancient_red_mei_with_snow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_MEI_WITH_SNOW = registerKey("red_mei_with_snow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_WHITE_MEI = registerKey("ancient_white_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_MEI = registerKey("white_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_MEI_BEES = registerKey("white_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_PINK_MEI = registerKey("ancient_pink_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_MEI = registerKey("pink_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_MEI_BEES = registerKey("pink_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_GOLDEN_MEI = registerKey("ancient_golden_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_MEI = registerKey("golden_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_GREEN_CALYX_MEI = registerKey("ancient_green_calyx_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_CALYX_MEI = registerKey("green_calyx_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_CALYX_MEI_BEES = registerKey("green_calyx_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_CALYX_MEI_WITH_SNOW = registerKey("green_calyx_mei_with_snow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_DOUBLE_PINK_MEI = registerKey("ancient_double_pink_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DOUBLE_PINK_MEI = registerKey("double_pink_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DOUBLE_PINK_MEI_BEES = registerKey("double_pink_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_DOUBLE_WHITE_MEI = registerKey("ancient_double_white_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DOUBLE_WHITE_MEI = registerKey("double_white_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DOUBLE_WHITE_MEI_BEES = registerKey("double_white_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_FLAVESCENS_MEI = registerKey("ancient_flavescens_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLAVESCENS_MEI = registerKey("flavescens_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLAVESCENS_MEI_BEES = registerKey("flavescens_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLAVESCENS_MEI_WITH_SNOW = registerKey("flavescens_mei_with_snow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_VERSICOLOR_MEI = registerKey("ancient_versicolor_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERSICOLOR_MEI = registerKey("versicolor_mei");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERSICOLOR_MEI_BEES = registerKey("versicolor_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_WEEPING_MEI = registerKey("red_weeping_mei_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_WEEPING_MEI_BEES = registerKey("red_weeping_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_WEEPING_MEI = registerKey("white_weeping_mei_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_WEEPING_MEI_BEES = registerKey("white_weeping_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_WEEPING_MEI = registerKey("green_weeping_mei_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_WEEPING_MEI_BEES = registerKey("green_weeping_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_WEEPING_MEI = registerKey("pink_weeping_mei_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_WEEPING_MEI_BEES = registerKey("pink_weeping_mei_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERSICOLOR_WEEPING_MEI = registerKey("versicolor_weeping_mei_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERSICOLOR_WEEPING_MEI_BEES = registerKey("versicolor_weeping_mei_bees");
    //crabapple
    public static final ResourceKey<ConfiguredFeature<?, ?>> UPRIGHT_CRABAPPLE = registerKey("upright_crabapple");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UPRIGHT_CRABAPPLE_BEES = registerKey("upright_crabapple_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UPRIGHT_CRABAPPLE_BEES_1 = registerKey("upright_crabapple_bees_1");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_CRABAPPLE = registerKey("white_crabapple");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_CRABAPPLE_BEES = registerKey("white_crabapple_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_CRABAPPLE_BEES_1 = registerKey("white_crabapple_bees_1");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_CRABAPPLE = registerKey("golden_crabapple");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WEEPING_CRABAPPLE = registerKey("weeping_crabapple");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WEEPING_CRABAPPLE_BEES = registerKey("weeping_crabapple_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WEEPING_CRABAPPLE_BEES_1 = registerKey("weeping_crabapple_bees_1");
    //apricot & peach & pear & cherry & plum
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_APRICOT = registerKey("pink_apricot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_APRICOT_BEES = registerKey("pink_apricot_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_APRICOT = registerKey("white_apricot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_APRICOT_BEES = registerKey("white_apricot_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CLOUD_APRICOT = registerKey("cloud_apricot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CLOUD_APRICOT_BEES = registerKey("cloud_apricot_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORNAMENTAL_PEACH = registerKey("ornamental_peach");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORNAMENTAL_PEACH_BEES = registerKey("ornamental_peach_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_PEACH = registerKey("wild_peach");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_PEACH_BEES = registerKey("wild_peach_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_WILD_PEACH = registerKey("ancient_wild_peach");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_PEACH = registerKey("white_peach");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_PEACH_BEES = registerKey("white_peach_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> IMMORTAL_PEACH = registerKey("immortal_peach");
    public static final ResourceKey<ConfiguredFeature<?, ?>> IMMORTAL_PEACH_BEES = registerKey("immortal_peach_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PEAR = registerKey("pear");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PEAR_BEES = registerKey("pear_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PEAR_WITH_FALLEN_LOG = registerKey("pear_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TAIWAN_CHERRY = registerKey("taiwan_cherry");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TAIWAN_CHERRY_BEES = registerKey("taiwan_cherry_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWERING_PURPLE_LEAF_PLUM = registerKey("flowering_purple_leaf_plum");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWERING_PURPLE_LEAF_PLUM_BEES = registerKey("flowering_purple_leaf_plum_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_LEAF_PLUM = registerKey("purple_leaf_plum");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_LEAF_PLUM_WITH_FALLEN_LOG = registerKey("purple_leaf_plum_with_fallen_log");
    //osmanthus
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_OSMANTHUS = registerKey("golden_osmanthus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_OSMANTHUS_BEES = registerKey("golden_osmanthus_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_GOLDEN_OSMANTHUS = registerKey("ancient_golden_osmanthus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_OSMANTHUS = registerKey("orange_osmanthus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_OSMANTHUS_BEES = registerKey("orange_osmanthus_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_ORANGE_OSMANTHUS = registerKey("ancient_orange_osmanthus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_OSMANTHUS = registerKey("white_osmanthus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_OSMANTHUS_BEES = registerKey("white_osmanthus_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_WHITE_OSMANTHUS = registerKey("ancient_white_osmanthus");
    //ginkgo & wutong & sweetgum
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_GINKGO = registerKey("golden_ginkgo");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_GINKGO_WITH_LEAF_PILE = registerKey("golden_ginkgo_with_leaf_pile");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_GINKGO_WITH_FALLEN_LOG = registerKey("golden_ginkgo_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_GINKGO = registerKey("green_ginkgo");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_GOLDEN_GINKGO = registerKey("ancient_golden_ginkgo");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_GOLDEN_GINKGO_WITH_LEAF_PILE = registerKey("ancient_golden_ginkgo_with_leaf_pile");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_GREEN_GINKGO = registerKey("ancient_green_ginkgo");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_CHINESE_PARASOL = registerKey("yellow_chinese_parasol");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_CHINESE_PARASOL_WITH_LEAF_PILE = registerKey("yellow_chinese_parasol_with_leaf_pile");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_CHINESE_PARASOL_WITH_FALLEN_LOG = registerKey("yellow_chinese_parasol_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_CHINESE_PARASOL = registerKey("green_chinese_parasol");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWEETGUM = registerKey("sweetgum");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWEETGUM_WITH_LEAF_PILE = registerKey("sweetgum_with_leaf_pile");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWEETGUM_WITH_FALLEN_LOG = registerKey("sweetgum_with_fallen_log");
    // camphor & dove tree & chinaberry & desert poplar
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAMPHOR = registerKey("camphor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAMPHOR_WITH_FALLEN_LOG = registerKey("camphor_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NEW_CAMPHOR = registerKey("new_camphor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NEW_CAMPHOR_WITH_FALLEN_LOG = registerKey("new_camphor_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_CAMPHOR = registerKey("ancient_camphor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NEW_ANCIENT_CAMPHOR = registerKey("new_ancient_camphor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_CAMPHOR = registerKey("small_camphor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DOVE_TREE = registerKey("dove_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DOVE_TREE_BEES = registerKey("dove_tree_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHINABERRY = registerKey("chinaberry");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHINABERRY_BEES = registerKey("chinaberry_bees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHINABERRY_WITH_FALLEN_LOG = registerKey("chinaberry_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHINABERRY_SMALL = registerKey("chinaberry_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DESERT_POPLAR_0 = registerKey("desert_poplar_0");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DESERT_POPLAR_1 = registerKey("desert_poplar_1");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DESERT_POPLAR_2 = registerKey("desert_poplar_2");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DESERT_POPLAR_3 = registerKey("desert_poplar_3");
    //crape myrtle & camellia & azalea
    public static final ResourceKey<ConfiguredFeature<?, ?>> CRAPE_MYRTLE_TREE = registerKey("crape_myrtle_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_CRAPE_MYRTLE_TREE = registerKey("red_crape_myrtle_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_CRAPE_MYRTLE_TREE = registerKey("pink_crape_myrtle_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_CRAPE_MYRTLE_TREE = registerKey("white_crape_myrtle_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG = registerKey("crape_myrtle_tree_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG = registerKey("red_crape_myrtle_tree_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG = registerKey("pink_crape_myrtle_tree_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG = registerKey("white_crape_myrtle_tree_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAMELLIA_TREE = registerKey("camellia_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_CAMELLIA_TREE = registerKey("white_camellia_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_CAMELLIA_TREE = registerKey("pink_camellia_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAMELLIA_TREE_WITH_FALLEN_LOG = registerKey("camellia_tree_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_CAMELLIA_TREE_WITH_FALLEN_LOG = registerKey("white_camellia_tree_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_CAMELLIA_TREE_WITH_FALLEN_LOG = registerKey("pink_camellia_tree_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERSICOLOR_CAMELLIA_TREE = registerKey("versicolor_camellia_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWERING_AZALEA_TREE_KEY = registerKey("flowering_azalea_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_AZALEA_TREE_KEY = registerKey("red_azalea_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAYING_RHODODENDRON_TREE_KEY = registerKey("maying_rhododendron_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DEWDROP_RHODODENDRON_TREE_KEY = registerKey("dewdrop_rhododendron_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHARMING_RHODODENDRON_TREE_KEY = registerKey("charming_rhododendron_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREAT_WHITE_RHODODENDRON_TREE_KEY = registerKey("great_white_rhododendron_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_RHODODENDRON_TREE_KEY = registerKey("purple_rhododendron_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_RHODODENDRON_TREE_KEY = registerKey("pink_rhododendron_tree_key");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHINESE_AZALEA_TREE_KEY = registerKey("chinese_azalea_tree_key");
    //wisteria
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISTERIA_TREE = registerKey("wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_WISTERIA_TREE = registerKey("purple_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_WISTERIA_TREE_WITH_FALLEN_LOG = registerKey("purple_wisteria_tree_with_fallen_log");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_WISTERIA_TREE = registerKey("white_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_WISTERIA_TREE = registerKey("red_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUE_WISTERIA_TREE = registerKey("blue_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_WISTERIA_TREE = registerKey("tall_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_PURPLE_WISTERIA_TREE = registerKey("tall_purple_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_WHITE_WISTERIA_TREE = registerKey("tall_white_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_RED_WISTERIA_TREE = registerKey("tall_red_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_BLUE_WISTERIA_TREE = registerKey("tall_blue_wisteria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_WISTERIA_TREE_2 = registerKey("tall_wisteria_tree_2");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_PURPLE_WISTERIA_TREE_2 = registerKey("tall_purple_wisteria_tree_2");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_WHITE_WISTERIA_TREE_2 = registerKey("tall_white_wisteria_tree_2");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_RED_WISTERIA_TREE_2 = registerKey("tall_red_wisteria_tree_2");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_BLUE_WISTERIA_TREE_2 = registerKey("tall_blue_wisteria_tree_2");

    private static TreeConfiguration.TreeConfigurationBuilder createStraightBlobTree(
            Block log, Block leaves
    ) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                new StraightTrunkPlacer(5, 2, 1),
                BlockStateProvider.simple(leaves),
                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createFancyTree(
            Block log, Block leaves, int baseHeight, int heightRandA, int heightRandB, int foliageRadius
    ) {
        return createFancyTree(log, BlockStateProvider.simple(leaves), baseHeight, heightRandA, heightRandB, foliageRadius);
    }

    private static TreeConfiguration.TreeConfigurationBuilder createFancyTree(
            Block log, BlockStateProvider leaves, int baseHeight, int heightRandA, int heightRandB, int foliageRadius
    ) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                new FancyTrunkPlacer(baseHeight, heightRandA, heightRandB),
                leaves,
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), foliageRadius),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createBendingTree(Block log, BlockStateProvider leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                new BendingTrunkPlacer(4, 2, 0, 3, UniformInt.of(1, 2)),
                leaves,
                new RandomSpreadFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), ConstantInt.of(2), 50),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static FallenLogDecorator fallenLog(Block log, BlockStateProvider ground, float groundProbability) {
        return new FallenLogDecorator(BlockStateProvider.simple(log), (float) 0.4, ground, groundProbability);
    }

    private static LeafPileDecorator leafPile(Block leaf, float probability) {
        return new LeafPileDecorator(leaf.defaultBlockState(), 6, 2, probability);
    }

    private static MeiFoliagePlacer meiFoliage() {
        return new MeiFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(4), 0.25F, 0.5F, 0.16666667F, 0.33333334F);
    }

    private static MeiTrunkPlacer meiTrunk(int baseHeight, int heightRand, int heightOffset) {
        return new MeiTrunkPlacer(baseHeight, 2, heightRand, 2, 4, heightOffset, 0.5F, 60);
    }

    private static AncientMeiTrunkPlacer ancientMeiTrunk(int baseHeight, int heightRand) {
        return new AncientMeiTrunkPlacer(baseHeight, 2, heightRand, 2, 6, 8, 0.5F, 45, 4, 3);
    }

    private static VersicolorMeiLeavesProvider versicolorMeiLeaves(int pinkWeight, int whiteWeight) {
        return new VersicolorMeiLeavesProvider(
                BlockStateProvider.simple(ModBlocks.DOUBLE_PINK_MEI_LEAVES.get()),
                BlockStateProvider.simple(ModBlocks.DOUBLE_WHITE_MEI_LEAVES.get()),
                BlockStateProvider.simple(ModBlocks.VERSICOLOR_MEI_LEAVES.get()),
                pinkWeight, whiteWeight, 15
        );
    }

    private static TreeConfiguration.TreeConfigurationBuilder createAncientMei(Block log, Block leaves, int baseHeight, int heightRand) {
        return createAncientMei(log, BlockStateProvider.simple(leaves), baseHeight, heightRand);
    }

    private static TreeConfiguration.TreeConfigurationBuilder createAncientMei(Block log, BlockStateProvider leaves, int baseHeight, int heightRand) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                ancientMeiTrunk(baseHeight, heightRand),
                leaves,
                meiFoliage(),
                new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createMei(Block log, Block leaves, int baseHeight, int heightRand) {
        return createMei(log, BlockStateProvider.simple(leaves), baseHeight, heightRand);
    }

    private static TreeConfiguration.TreeConfigurationBuilder createMei(Block log, BlockStateProvider leaves, int baseHeight, int heightRand) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                meiTrunk(baseHeight, heightRand, 5),
                leaves,
                meiFoliage(),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createSnowMei(Block log, Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                meiTrunk(7, 2, 6),
                BlockStateProvider.simple(leaves),
                meiFoliage(),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static WeepingMeiVineDecorator weepingMeiVines(Block hanging, Block plant) {
        return new WeepingMeiVineDecorator(
                BlockStateProvider.simple(hanging),
                BlockStateProvider.simple(plant),
                0.9F, 36, 3, 5
        );
    }

    private static VersicolorWeepingMeiVineDecorator versicolorWeepingVines() {
        return new VersicolorWeepingMeiVineDecorator(0.8F, 36, 3, 5, 0.5F, 0.25F, 0.25F);
    }

    private static TreeConfiguration.TreeConfigurationBuilder createWeepingMei(Block log, Block leaves, List<TreeDecorator> decorators) {
        return createWeepingMei(log, BlockStateProvider.simple(leaves), decorators);
    }

    private static TreeConfiguration.TreeConfigurationBuilder createWeepingMei(Block log, BlockStateProvider leaves, List<TreeDecorator> decorators) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                new WeepingMeiTrunkPlacer(8, 2, 2, 3, 4, 6, 0.5F, 60, 0.3F),
                leaves,
                meiFoliage(),
                new TwoLayersFeatureSize(1, 0, 1)
        ).decorators(decorators).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createUprightCrabapple(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CRABAPPLE_LOG.get()),
                new CrabappleTrunkPlacer(7, 1, 1, 2, 2, 4, 2, 3, 0.9F),
                BlockStateProvider.simple(leaves),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(2), 3),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createWeepingCrabapple(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CRABAPPLE_LOG.get()),
                new CrabappleTrunkPlacer(10, 1, 1, 5, 1, 3, 3, 4, 0.6F),
                BlockStateProvider.simple(leaves),
                cherryFoliage(),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static CrabappleDecorator fallenFruit(BlockState fruit, float probability) {
        return new CrabappleDecorator(fruit, probability);
    }

    private static TreeConfiguration.TreeConfigurationBuilder createApricot(Block leaves, int heightOffset) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.APRICOT_LOG.get()),
                new ApricotTrunkPlacer(9, 2, 2, 3, 3, heightOffset, 6, 0.7F, 0.6F),
                BlockStateProvider.simple(leaves),
                new ApricotFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), ConstantInt.of(3)),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createPeach(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.PEACH_LOG.get()),
                new PeachTrunkPlacer(6, 2, 2, 2, 4, 3, 4, 0.9F, 0.4F),
                BlockStateProvider.simple(leaves),
                new PeachFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), ConstantInt.of(3)),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createWildPeach(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.PEACH_LOG.get()),
                new PeachTrunkPlacer(7, 2, 2, 2, 4, 4, 5, 0.9F, 0.5F),
                BlockStateProvider.simple(leaves),
                new PeachFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), ConstantInt.of(4)),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static CherryFoliagePlacer cherryFoliage() {
        return new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(5), 0.25F, 0.5F, 0.16666667F, 0.33333334F);
    }

    private static TreeConfiguration.TreeConfigurationBuilder createTaiwanCherry() {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.CHERRY_LOG),
                new CherryTrunkPlacer(7, 1, 0,
                        new WeightedListInt(WeightedList.<IntProvider>builder().add(ConstantInt.of(1), 1).add(ConstantInt.of(2), 1).add(ConstantInt.of(3), 1).build()),
                        UniformInt.of(2, 4), UniformInt.of(-4, -3), UniformInt.of(-1, 0)),
                BlockStateProvider.simple(ModBlocks.TAIWAN_CHERRY_LEAVES.get()),
                cherryFoliage(),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createGinkgo(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.GINKGO_LOG.get()),
                new StraightTrunkPlacer(12, 3, 0),
                BlockStateProvider.simple(leaves),
                new GinkgoFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), ConstantInt.of(6)),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createAncientGinkgo(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.GINKGO_LOG.get()),
                new GiantTrunkPlacer(26, 2, 2),
                BlockStateProvider.simple(leaves),
                new MegaPineFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0), UniformInt.of(18, 21)),
                new TwoLayersFeatureSize(1, 1, 2)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createChineseParasol(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CHINESE_PARASOL_LOG.get()),
                new ChineseParasolTrunkPlacer(15, 4, 1, 2, 3),
                BlockStateProvider.simple(leaves),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 3),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createSweetgum(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.SWEETGUM_LOG.get()),
                new StraightTrunkPlacer(13, 5, 0),
                BlockStateProvider.simple(leaves),
                new SweetgumFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), ConstantInt.of(6)),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createCamphorLike(Block log, Block leaves, CamphorTrunkPlacer trunk) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                trunk,
                BlockStateProvider.simple(leaves),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 0, 1)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createOsmanthus(Block leaves) {
        return createCamphorLike(ModBlocks.OSMANTHUS_LOG.get(), leaves,
                new CamphorTrunkPlacer(8, 2, 1, 3, 2, 4, 0.7F, 3));
    }

    private static TreeConfiguration.TreeConfigurationBuilder createCamphor(Block leaves) {
        return createCamphorLike(ModBlocks.CAMPHOR_LOG.get(), leaves,
                new CamphorTrunkPlacer(9, 4, 2, 3, 2, 4, 0.7F, 3));
    }

    private static TreeConfiguration.TreeConfigurationBuilder createAncientCamphor(Block leaves) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CAMPHOR_LOG.get()),
                new AncientCamphorTrunkPlacer(16, 4, 4, 5, 4, 4, 0.7F, 5),
                BlockStateProvider.simple(leaves),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(0, 0, 0)
        ).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createChinaberry(Block leaves) {
        return createCamphorLike(ModBlocks.CHINABERRY_LOG.get(), leaves,
                new CamphorTrunkPlacer(9, 3, 1, 4, 3, 4, 0.8F, 2));
    }

    private static WeepingMeiVineDecorator wisteriaVines(Block hanging, Block plant, int maxLength, int minHeight, int maxHeight) {
        return new WeepingMeiVineDecorator(
                BlockStateProvider.simple(hanging.defaultBlockState().setValue(WisteriaBlock.TOP, false)),
                BlockStateProvider.simple(plant.defaultBlockState()),
                0.95F, maxLength, minHeight, maxHeight
        );
    }

    private static TreeConfiguration.TreeConfigurationBuilder createWisteria(Block leaves, Block hangingVine, Block vinePlant) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CAMPHOR_LOG.get()),
                new ApricotTrunkPlacer(9, 2, 2, 3, 4, 4, 6, 0.9F, 0.6F),
                BlockStateProvider.simple(leaves),
                new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 1)
        ).decorators(List.of(wisteriaVines(hangingVine, vinePlant, 102, 1, 3))).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createWisteriaWithFallenLog(Block hangingVine, Block vinePlant) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CAMPHOR_LOG.get()),
                new ApricotTrunkPlacer(9, 2, 2, 3, 4, 4, 6, 0.9F, 0.6F),
                BlockStateProvider.simple(Blocks.ACACIA_LEAVES),
                new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 1)
        ).decorators(List.of(wisteriaVines(hangingVine, vinePlant, 102, 1, 3),
                fallenLog(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.9F))).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createTallWisteria(Block hangingVine, Block vinePlant, int baseHeight, int heightOffset) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CAMPHOR_LOG.get()),
                new AncientWisteriaTrunkPlacer(baseHeight, 2, 2, heightOffset, 4, 4, 0.65F, 7),
                BlockStateProvider.simple(Blocks.ACACIA_LEAVES),
                new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                new TwoLayersFeatureSize(1, 0, 1)
        ).decorators(List.of(wisteriaVines(hangingVine, vinePlant, 300, 2, 5))).ignoreVines();
    }

    private static WeightedStateProvider weightedLeaves(BlockState first, int firstWeight, BlockState second) {
        return new WeightedStateProvider(
                WeightedList.<BlockState>builder().add(first, firstWeight).add(second, 1)
        );
    }

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, ANCIENT_RED_MEI, Feature.TREE, createAncientMei(ModBlocks.RED_MEI_LOG.get(), ModBlocks.RED_MEI_LEAVES.get(), 16, 4).build());
        register(context, ANCIENT_WHITE_MEI, Feature.TREE, createAncientMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.WHITE_MEI_LEAVES.get(), 14, 2).build());
        register(context, ANCIENT_PINK_MEI, Feature.TREE, createAncientMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.PINK_MEI_LEAVES.get(), 14, 2).build());
        register(context, ANCIENT_GOLDEN_MEI, Feature.TREE, createAncientMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.GOLDEN_MEI_LEAVES.get(), 14, 2).build());
        register(context, ANCIENT_GREEN_CALYX_MEI, Feature.TREE, createAncientMei(ModBlocks.GREEN_CALYX_MEI_LOG.get(), ModBlocks.GREEN_CALYX_MEI_LEAVES.get(), 16, 4).build());
        register(context, ANCIENT_DOUBLE_PINK_MEI, Feature.TREE, createAncientMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.DOUBLE_PINK_MEI_LEAVES.get(), 16, 4).build());
        register(context, ANCIENT_DOUBLE_WHITE_MEI, Feature.TREE, createAncientMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.DOUBLE_WHITE_MEI_LEAVES.get(), 16, 4).build());
        register(context, ANCIENT_FLAVESCENS_MEI, Feature.TREE, createAncientMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.FLAVESCENS_MEI_LEAVES.get(), 16, 4).build());
        register(context, ANCIENT_VERSICOLOR_MEI, Feature.TREE, createAncientMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), versicolorMeiLeaves(55, 30), 16, 4).build());

        register(context, RED_MEI, Feature.TREE, createMei(ModBlocks.RED_MEI_LOG.get(), ModBlocks.RED_MEI_LEAVES.get(), 7, 2).build());
        register(context, WHITE_MEI, Feature.TREE, createMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.WHITE_MEI_LEAVES.get(), 6, 0).build());
        register(context, PINK_MEI, Feature.TREE, createMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.PINK_MEI_LEAVES.get(), 6, 0).build());
        register(context, GOLDEN_MEI, Feature.TREE, createMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.GOLDEN_MEI_LEAVES.get(), 6, 0).build());
        register(context, GREEN_CALYX_MEI, Feature.TREE, createMei(ModBlocks.GREEN_CALYX_MEI_LOG.get(), ModBlocks.GREEN_CALYX_MEI_LEAVES.get(), 7, 2).build());
        register(context, DOUBLE_PINK_MEI, Feature.TREE, createMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.DOUBLE_PINK_MEI_LEAVES.get(), 7, 2).build());
        register(context, DOUBLE_WHITE_MEI, Feature.TREE, createMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.DOUBLE_WHITE_MEI_LEAVES.get(), 7, 2).build());
        register(context, FLAVESCENS_MEI, Feature.TREE, createMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.FLAVESCENS_MEI_LEAVES.get(), 7, 2).build());
        register(context, VERSICOLOR_MEI, Feature.TREE, createMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), versicolorMeiLeaves(60, 25), 7, 2).build());

        BeehiveDecorator BEEHIVE_005 = new BeehiveDecorator(0.05F);
        register(context, RED_MEI_BEES, Feature.TREE, createMei(ModBlocks.RED_MEI_LOG.get(), ModBlocks.RED_MEI_LEAVES.get(), 7, 2).decorators(List.of(BEEHIVE_005)).build());
        register(context, WHITE_MEI_BEES, Feature.TREE, createMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.WHITE_MEI_LEAVES.get(), 6, 0).decorators(List.of(BEEHIVE_005)).build());
        register(context, PINK_MEI_BEES, Feature.TREE, createMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.PINK_MEI_LEAVES.get(), 6, 0).decorators(List.of(BEEHIVE_005)).build());
        register(context, GREEN_CALYX_MEI_BEES, Feature.TREE, createMei(ModBlocks.GREEN_CALYX_MEI_LOG.get(), ModBlocks.GREEN_CALYX_MEI_LEAVES.get(), 7, 2).decorators(List.of(BEEHIVE_005)).build());
        register(context, DOUBLE_PINK_MEI_BEES, Feature.TREE, createMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.DOUBLE_PINK_MEI_LEAVES.get(), 7, 2).decorators(List.of(BEEHIVE_005)).build());
        register(context, DOUBLE_WHITE_MEI_BEES, Feature.TREE, createMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.DOUBLE_WHITE_MEI_LEAVES.get(), 7, 2).decorators(List.of(BEEHIVE_005)).build());
        register(context, FLAVESCENS_MEI_BEES, Feature.TREE, createMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.FLAVESCENS_MEI_LEAVES.get(), 7, 2).decorators(List.of(BEEHIVE_005)).build());
        register(context, VERSICOLOR_MEI_BEES, Feature.TREE, createMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), versicolorMeiLeaves(60, 25), 7, 2).decorators(List.of(BEEHIVE_005)).build());

        register(context, RED_WEEPING_MEI, Feature.TREE, createWeepingMei(ModBlocks.RED_MEI_LOG.get(), ModBlocks.RED_MEI_LEAVES.get(),
                List.of(weepingMeiVines(ModBlocks.RED_WEEPING_MEI.get(), ModBlocks.RED_WEEPING_MEI_PLANT.get()))).build());
        register(context, WHITE_WEEPING_MEI, Feature.TREE, createWeepingMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.DOUBLE_WHITE_MEI_LEAVES.get(),
                List.of(weepingMeiVines(ModBlocks.WHITE_WEEPING_MEI.get(), ModBlocks.WHITE_WEEPING_MEI_PLANT.get()))).build());
        register(context, GREEN_WEEPING_MEI, Feature.TREE, createWeepingMei(ModBlocks.GREEN_CALYX_MEI_LOG.get(), ModBlocks.GREEN_CALYX_MEI_LEAVES.get(),
                List.of(weepingMeiVines(ModBlocks.GREEN_WEEPING_MEI.get(), ModBlocks.GREEN_WEEPING_MEI_PLANT.get()))).build());
        register(context, PINK_WEEPING_MEI, Feature.TREE, createWeepingMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.DOUBLE_PINK_MEI_LEAVES.get(),
                List.of(weepingMeiVines(ModBlocks.PINK_WEEPING_MEI.get(), ModBlocks.PINK_WEEPING_MEI_PLANT.get()))).build());
        register(context, VERSICOLOR_WEEPING_MEI, Feature.TREE, createWeepingMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), versicolorMeiLeaves(60, 25),
                List.of(versicolorWeepingVines())).build());

        register(context, RED_WEEPING_MEI_BEES, Feature.TREE, createWeepingMei(ModBlocks.RED_MEI_LOG.get(), ModBlocks.RED_MEI_LEAVES.get(),
                List.of(BEEHIVE_005, weepingMeiVines(ModBlocks.RED_WEEPING_MEI.get(), ModBlocks.RED_WEEPING_MEI_PLANT.get()))).build());
        register(context, WHITE_WEEPING_MEI_BEES, Feature.TREE, createWeepingMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.DOUBLE_WHITE_MEI_LEAVES.get(),
                List.of(BEEHIVE_005, weepingMeiVines(ModBlocks.WHITE_WEEPING_MEI.get(), ModBlocks.WHITE_WEEPING_MEI_PLANT.get()))).build());
        register(context, GREEN_WEEPING_MEI_BEES, Feature.TREE, createWeepingMei(ModBlocks.GREEN_CALYX_MEI_LOG.get(), ModBlocks.GREEN_CALYX_MEI_LEAVES.get(),
                List.of(BEEHIVE_005, weepingMeiVines(ModBlocks.GREEN_WEEPING_MEI.get(), ModBlocks.GREEN_WEEPING_MEI_PLANT.get()))).build());
        register(context, PINK_WEEPING_MEI_BEES, Feature.TREE, createWeepingMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.DOUBLE_PINK_MEI_LEAVES.get(),
                List.of(BEEHIVE_005, weepingMeiVines(ModBlocks.PINK_WEEPING_MEI.get(), ModBlocks.PINK_WEEPING_MEI_PLANT.get()))).build());
        register(context, VERSICOLOR_WEEPING_MEI_BEES, Feature.TREE, createWeepingMei(ModBlocks.DOUBLE_PINK_MEI_LOG.get(), versicolorMeiLeaves(60, 25),
                List.of(BEEHIVE_005, versicolorWeepingVines())).build());

        register(context, ANCIENT_RED_MEI_WITH_SNOW, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.RED_MEI_LOG.get()),
                new AncientMeiTrunkPlacer(16, 2, 4, 3, 6, 8, 0.5F, 60, 4, 3),
                BlockStateProvider.simple(ModBlocks.RED_MEI_LEAVES.get()),
                new MeiFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(4), 0.25F, 0.5F, 0.16666667F, 0.33333334F),
                new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))).decorators(List.of(new SnowAroundTrunk(10, 0.9F, 10))).ignoreVines().build());
        register(context, RED_MEI_WITH_SNOW, Feature.TREE, createSnowMei(ModBlocks.RED_MEI_LOG.get(), ModBlocks.RED_MEI_LEAVES.get()).decorators(List.of(new SnowAroundTrunk(8, 0.9F, 6))).build());
        register(context, GREEN_CALYX_MEI_WITH_SNOW, Feature.TREE, createSnowMei(ModBlocks.GREEN_CALYX_MEI_LOG.get(), ModBlocks.GREEN_CALYX_MEI_LEAVES.get()).decorators(List.of(new SnowAroundTrunk(8, 0.9F, 6))).build());
        register(context, FLAVESCENS_MEI_WITH_SNOW, Feature.TREE, createSnowMei(ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.FLAVESCENS_MEI_LEAVES.get()).decorators(List.of(new SnowAroundTrunk(8, 0.9F, 6))).build());

        BeehiveDecorator BEEHIVE = new BeehiveDecorator(1.0F);
        register(context, UPRIGHT_CRABAPPLE, Feature.TREE, createUprightCrabapple(ModBlocks.UPRIGHT_CRABAPPLE_LEAVES.get()).build());
        register(context, UPRIGHT_CRABAPPLE_BEES, Feature.TREE, createUprightCrabapple(ModBlocks.UPRIGHT_CRABAPPLE_LEAVES.get()).decorators(List.of(BEEHIVE_005)).build());
        register(context, UPRIGHT_CRABAPPLE_BEES_1, Feature.TREE, createUprightCrabapple(ModBlocks.UPRIGHT_CRABAPPLE_LEAVES.get()).decorators(List.of(BEEHIVE)).build());
        register(context, WHITE_CRABAPPLE, Feature.TREE, createUprightCrabapple(ModBlocks.WHITE_CRABAPPLE_LEAVES.get()).build());
        register(context, WHITE_CRABAPPLE_BEES, Feature.TREE, createUprightCrabapple(ModBlocks.WHITE_CRABAPPLE_LEAVES.get()).decorators(List.of(BEEHIVE_005)).build());
        register(context, WHITE_CRABAPPLE_BEES_1, Feature.TREE, createUprightCrabapple(ModBlocks.WHITE_CRABAPPLE_LEAVES.get()).decorators(List.of(BEEHIVE)).build());
        register(context, GOLDEN_CRABAPPLE, Feature.TREE, createUprightCrabapple(ModBlocks.GOLDEN_CRABAPPLE_LEAVES.get()).build());
        register(context, WEEPING_CRABAPPLE, Feature.TREE, createWeepingCrabapple(ModBlocks.WEEPING_CRABAPPLE_LEAVES.get()).decorators(
                List.of(fallenFruit(ModBlocks.WEEPING_CRABAPPLE.get().defaultBlockState(), 0.9F))).build());
        register(context, WEEPING_CRABAPPLE_BEES, Feature.TREE, createWeepingCrabapple(ModBlocks.WEEPING_CRABAPPLE_LEAVES.get()).decorators(
                List.of(BEEHIVE_005, fallenFruit(ModBlocks.WEEPING_CRABAPPLE.get().defaultBlockState(), 0.9F))).build());
        register(context, WEEPING_CRABAPPLE_BEES_1, Feature.TREE, createWeepingCrabapple(ModBlocks.WEEPING_CRABAPPLE_LEAVES.get()).decorators(
                List.of(BEEHIVE, fallenFruit(ModBlocks.WEEPING_CRABAPPLE.get().defaultBlockState(), 0.9F))).build());

        register(context, PINK_APRICOT, Feature.TREE, createApricot(ModBlocks.PINK_APRICOT_LEAVES.get(), 4).build());
        register(context, WHITE_APRICOT, Feature.TREE, createApricot(ModBlocks.WHITE_APRICOT_LEAVES.get(), 3).build());
        register(context, CLOUD_APRICOT, Feature.TREE, createApricot(ModBlocks.CLOUD_APRICOT_LEAVES.get(), 3).decorators(
                List.of(fallenFruit(ModBlocks.HANGING_CLOUD_APRICOT.get().defaultBlockState().setValue(HangingPeachBlock.AGE, 1), 0.18F))).build());

        register(context, PINK_APRICOT_BEES, Feature.TREE, createApricot(ModBlocks.PINK_APRICOT_LEAVES.get(), 4).decorators(List.of(BEEHIVE_005)).build());
        register(context, WHITE_APRICOT_BEES, Feature.TREE, createApricot(ModBlocks.WHITE_APRICOT_LEAVES.get(), 3).decorators(List.of(BEEHIVE_005)).build());
        register(context, CLOUD_APRICOT_BEES, Feature.TREE, createApricot(ModBlocks.CLOUD_APRICOT_LEAVES.get(), 3).decorators(
                List.of(BEEHIVE_005, fallenFruit(ModBlocks.HANGING_CLOUD_APRICOT.get().defaultBlockState().setValue(HangingPeachBlock.AGE, 1), 0.18F))).build());

        register(context, ORNAMENTAL_PEACH, Feature.TREE, createPeach(ModBlocks.ORNAMENTAL_PEACH_LEAVES.get()).build());
        register(context, WILD_PEACH, Feature.TREE, createWildPeach(ModBlocks.WILD_PEACH_LEAVES.get()).build());
        register(context, WHITE_PEACH, Feature.TREE, createPeach(ModBlocks.WHITE_PEACH_LEAVES.get()).build());
        register(context, IMMORTAL_PEACH, Feature.TREE, createWildPeach(ModBlocks.IMMORTAL_PEACH_LEAVES.get()).decorators(
                List.of(fallenFruit(ModBlocks.HANGING_IMMORTAL_PEACH.get().defaultBlockState().setValue(HangingPeachBlock.AGE, 1), 0.12F))).build());
        register(context, ANCIENT_WILD_PEACH, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.PEACH_LOG.get()),
                new AncientCamphorTrunkPlacer(16, 2, 2, 5, 4, 4, 0.8F, 5),
                BlockStateProvider.simple(ModBlocks.WILD_PEACH_LEAVES.get()),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(0, 0, 0)).ignoreVines().build());
        register(context, ORNAMENTAL_PEACH_BEES, Feature.TREE, createPeach(ModBlocks.ORNAMENTAL_PEACH_LEAVES.get()).decorators(List.of(BEEHIVE_005)).build());
        register(context, WILD_PEACH_BEES, Feature.TREE, createWildPeach(ModBlocks.WILD_PEACH_LEAVES.get()).decorators(List.of(BEEHIVE_005)).build());
        register(context, WHITE_PEACH_BEES, Feature.TREE, createPeach(ModBlocks.WHITE_PEACH_LEAVES.get()).decorators(List.of(BEEHIVE_005)).build());
        register(context, IMMORTAL_PEACH_BEES, Feature.TREE, createWildPeach(ModBlocks.IMMORTAL_PEACH_LEAVES.get()).decorators(
                List.of(BEEHIVE_005, fallenFruit(ModBlocks.HANGING_IMMORTAL_PEACH.get().defaultBlockState().setValue(HangingPeachBlock.AGE, 1), 0.12F))).build());

        register(context, PEAR, Feature.TREE, createFancyTree(ModBlocks.PEAR_LOG.get(), ModBlocks.PEAR_LEAVES.get(), 12, 4, 0, 4).build());
        register(context, PEAR_BEES, Feature.TREE, createFancyTree(ModBlocks.PEAR_LOG.get(), ModBlocks.PEAR_LEAVES.get(), 12, 4, 0, 4).decorators(List.of(BEEHIVE_005)).build());
        register(context, PEAR_WITH_FALLEN_LOG, Feature.TREE, createFancyTree(ModBlocks.PEAR_LOG.get(), ModBlocks.PEAR_LEAVES.get(), 12, 4, 0, 4).decorators(
                List.of(BEEHIVE_005, fallenLog(ModBlocks.PEAR_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());

        register(context, TAIWAN_CHERRY, Feature.TREE, createTaiwanCherry().build());
        register(context, TAIWAN_CHERRY_BEES, Feature.TREE, createTaiwanCherry().decorators(List.of(BEEHIVE_005)).build());

        register(context, FLOWERING_PURPLE_LEAF_PLUM, Feature.TREE, createFancyTree(ModBlocks.PURPLE_LEAF_PLUM_LOG.get(), ModBlocks.FLOWERING_PURPLE_LEAF_PLUM_LEAVES.get(), 7, 2, 0, 5).build());
        register(context, FLOWERING_PURPLE_LEAF_PLUM_BEES, Feature.TREE, createFancyTree(ModBlocks.PURPLE_LEAF_PLUM_LOG.get(), ModBlocks.FLOWERING_PURPLE_LEAF_PLUM_LEAVES.get(), 7, 2, 0, 5).decorators(List.of(BEEHIVE_005)).build());
        register(context, PURPLE_LEAF_PLUM, Feature.TREE, createFancyTree(ModBlocks.PURPLE_LEAF_PLUM_LOG.get(), ModBlocks.PURPLE_LEAF_PLUM_LEAVES.get(), 7, 2, 0, 5).build());
        register(context, PURPLE_LEAF_PLUM_WITH_FALLEN_LOG, Feature.TREE, createFancyTree(ModBlocks.PURPLE_LEAF_PLUM_LOG.get(), ModBlocks.PURPLE_LEAF_PLUM_LEAVES.get(), 7, 2, 0, 5).decorators(
                List.of(fallenLog(ModBlocks.PURPLE_LEAF_PLUM_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());

        register(context, GOLDEN_OSMANTHUS, Feature.TREE, createFancyTree(ModBlocks.OSMANTHUS_LOG.get(), ModBlocks.GOLDEN_OSMANTHUS_LEAVES.get(), 5, 4, 2, 4).build());
        register(context, ORANGE_OSMANTHUS, Feature.TREE, createFancyTree(ModBlocks.OSMANTHUS_LOG.get(), ModBlocks.ORANGE_OSMANTHUS_LEAVES.get(), 5, 4, 2, 4).build());
        register(context, WHITE_OSMANTHUS, Feature.TREE, createFancyTree(ModBlocks.OSMANTHUS_LOG.get(), ModBlocks.WHITE_OSMANTHUS_LEAVES.get(), 5, 4, 2, 4).build());
        register(context, GOLDEN_OSMANTHUS_BEES, Feature.TREE, createFancyTree(ModBlocks.OSMANTHUS_LOG.get(), ModBlocks.GOLDEN_OSMANTHUS_LEAVES.get(), 5, 4, 2, 4).decorators(List.of(BEEHIVE_005)).build());
        register(context, ORANGE_OSMANTHUS_BEES, Feature.TREE, createFancyTree(ModBlocks.OSMANTHUS_LOG.get(), ModBlocks.ORANGE_OSMANTHUS_LEAVES.get(), 5, 4, 2, 4).decorators(List.of(BEEHIVE_005)).build());
        register(context, WHITE_OSMANTHUS_BEES, Feature.TREE, createFancyTree(ModBlocks.OSMANTHUS_LOG.get(), ModBlocks.WHITE_OSMANTHUS_LEAVES.get(), 5, 4, 2, 4).decorators(List.of(BEEHIVE_005)).build());
        register(context, ANCIENT_GOLDEN_OSMANTHUS, Feature.TREE, createOsmanthus(ModBlocks.GOLDEN_OSMANTHUS_LEAVES.get()).build());
        register(context, ANCIENT_ORANGE_OSMANTHUS, Feature.TREE, createOsmanthus(ModBlocks.ORANGE_OSMANTHUS_LEAVES.get()).build());
        register(context, ANCIENT_WHITE_OSMANTHUS, Feature.TREE, createOsmanthus(ModBlocks.WHITE_OSMANTHUS_LEAVES.get()).build());

        register(context, GOLDEN_GINKGO, Feature.TREE, createGinkgo(ModBlocks.GOLDEN_GINKGO_LEAVES.get()).build());
        register(context, GOLDEN_GINKGO_WITH_LEAF_PILE, Feature.TREE, createGinkgo(ModBlocks.GOLDEN_GINKGO_LEAVES.get()).decorators(
                List.of(leafPile(ModBlocks.GINKGO_LEAF.get(), 0.1F))).build());
        register(context, GOLDEN_GINKGO_WITH_FALLEN_LOG, Feature.TREE, createGinkgo(ModBlocks.GOLDEN_GINKGO_LEAVES.get()).decorators(
                List.of(fallenLog(ModBlocks.GINKGO_LOG.get(), BlockStateProvider.simple(ModBlocks.GINKGO_LEAF.get()), 0.2F),
                        leafPile(ModBlocks.GINKGO_LEAF.get(), 0.1F))).build());
        register(context, GREEN_GINKGO, Feature.TREE, createGinkgo(ModBlocks.GREEN_GINKGO_LEAVES.get()).build());
        register(context, ANCIENT_GOLDEN_GINKGO, Feature.TREE, createAncientGinkgo(ModBlocks.GOLDEN_GINKGO_LEAVES.get()).build());
        register(context, ANCIENT_GOLDEN_GINKGO_WITH_LEAF_PILE, Feature.TREE, createAncientGinkgo(ModBlocks.GOLDEN_GINKGO_LEAVES.get()).decorators(
                List.of(leafPile(ModBlocks.GINKGO_LEAF.get(), 0.1F))).build());
        register(context, ANCIENT_GREEN_GINKGO, Feature.TREE, createAncientGinkgo(ModBlocks.GREEN_GINKGO_LEAVES.get()).build());

        register(context, YELLOW_CHINESE_PARASOL, Feature.TREE, createChineseParasol(ModBlocks.YELLOW_CHINESE_PARASOL_LEAVES.get()).build());
        register(context, YELLOW_CHINESE_PARASOL_WITH_LEAF_PILE, Feature.TREE, createChineseParasol(ModBlocks.YELLOW_CHINESE_PARASOL_LEAVES.get()).decorators(
                List.of(leafPile(ModBlocks.CHINESE_PARASOL_LEAF_0.get(), 0.05F),
                        leafPile(ModBlocks.CHINESE_PARASOL_LEAF_1.get(), 0.05F))).build());
        register(context, YELLOW_CHINESE_PARASOL_WITH_FALLEN_LOG, Feature.TREE, createChineseParasol(ModBlocks.YELLOW_CHINESE_PARASOL_LEAVES.get()).decorators(
                List.of(fallenLog(ModBlocks.CHINESE_PARASOL_LOG.get(), BlockStateProvider.simple(ModBlocks.CHINESE_PARASOL_LEAF_0.get()), 0.2F),
                        leafPile(ModBlocks.CHINESE_PARASOL_LEAF_0.get(), 0.05F),
                        leafPile(ModBlocks.CHINESE_PARASOL_LEAF_1.get(), 0.05F))).build());
        register(context, GREEN_CHINESE_PARASOL, Feature.TREE, createChineseParasol(ModBlocks.GREEN_CHINESE_PARASOL_LEAVES.get()).build());

        register(context, SWEETGUM, Feature.TREE, createSweetgum(ModBlocks.SWEETGUM_LEAVES.get()).build());
        register(context, SWEETGUM_WITH_LEAF_PILE, Feature.TREE, createSweetgum(ModBlocks.SWEETGUM_LEAVES.get()).decorators(
                List.of(leafPile(ModBlocks.SWEETGUM_LEAF_0.get(), 0.05F),
                        leafPile(ModBlocks.SWEETGUM_LEAF_1.get(), 0.05F))).build());
        register(context, SWEETGUM_WITH_FALLEN_LOG, Feature.TREE, createSweetgum(ModBlocks.SWEETGUM_LEAVES.get()).decorators(
                List.of(fallenLog(ModBlocks.SWEETGUM_LOG.get(), BlockStateProvider.simple(ModBlocks.SWEETGUM_LEAF_0.get()), 0.2F),
                        leafPile(ModBlocks.SWEETGUM_LEAF_0.get(), 0.05F),
                        leafPile(ModBlocks.SWEETGUM_LEAF_1.get(), 0.05F))).build());

        PlaceOnGroundDecorator sparseLeafLitter = new PlaceOnGroundDecorator(
                96, 4, 2, new WeightedStateProvider(VegetationFeatures.leafLitterPatchBuilder(1, 3))
        );
        register(context, CAMPHOR, Feature.TREE, createCamphor(ModBlocks.CAMPHOR_LEAVES.get()).build());
        register(context, CAMPHOR_WITH_FALLEN_LOG, Feature.TREE, createCamphor(ModBlocks.CAMPHOR_LEAVES.get()).decorators(
                List.of(fallenLog(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F), sparseLeafLitter)).build());
        register(context, NEW_CAMPHOR, Feature.TREE, createCamphor(ModBlocks.NEW_CAMPHOR_LEAVES.get()).build());
        register(context, NEW_CAMPHOR_WITH_FALLEN_LOG, Feature.TREE, createCamphor(ModBlocks.NEW_CAMPHOR_LEAVES.get()).decorators(
                List.of(fallenLog(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());
        register(context, ANCIENT_CAMPHOR, Feature.TREE, createAncientCamphor(ModBlocks.CAMPHOR_LEAVES.get()).build());
        register(context, NEW_ANCIENT_CAMPHOR, Feature.TREE, createAncientCamphor(ModBlocks.NEW_CAMPHOR_LEAVES.get()).build());
        register(context, SMALL_CAMPHOR, Feature.TREE, createStraightBlobTree(ModBlocks.CAMPHOR_LOG.get(), ModBlocks.CAMPHOR_LEAVES.get()).build());

        register(context, DOVE_TREE, Feature.TREE, createFancyTree(ModBlocks.DOVE_TREE_LOG.get(),
                weightedLeaves(ModBlocks.DOVE_TREE_BLOSSOM_LEAVES.get().defaultBlockState(), 3, ModBlocks.DOVE_TREE_LEAVES.get().defaultBlockState()),
                10, 4, 4, 4).build());
        register(context, DOVE_TREE_BEES, Feature.TREE, createFancyTree(ModBlocks.DOVE_TREE_LOG.get(),
                weightedLeaves(ModBlocks.DOVE_TREE_BLOSSOM_LEAVES.get().defaultBlockState(), 3, ModBlocks.DOVE_TREE_LEAVES.get().defaultBlockState()),
                10, 4, 4, 4).decorators(List.of(BEEHIVE_005)).build());

        register(context, CHINABERRY, Feature.TREE, createChinaberry(ModBlocks.CHINABERRY_LEAVES.get()).build());
        register(context, CHINABERRY_BEES, Feature.TREE, createChinaberry(ModBlocks.CHINABERRY_LEAVES.get()).decorators(List.of(BEEHIVE_005)).build());
        register(context, CHINABERRY_WITH_FALLEN_LOG, Feature.TREE, createChinaberry(ModBlocks.CHINABERRY_LEAVES.get()).decorators(
                List.of(BEEHIVE_005, fallenLog(ModBlocks.CHINABERRY_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());
        register(context, CHINABERRY_SMALL, Feature.TREE, createStraightBlobTree(ModBlocks.CHINABERRY_LOG.get(), ModBlocks.CHINABERRY_LEAVES.get()).build());

        register(context, DESERT_POPLAR_0, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.DESERT_POPLAR_LOG.get()),
                new StraightTrunkPlacer(1, 1, 0),
                BlockStateProvider.simple(ModBlocks.DESERT_POPLAR_LEAVES.get()),
                new FancyFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0), 2),
                new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build());
        register(context, DESERT_POPLAR_1, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.DESERT_POPLAR_LOG.get()),
                new StraightTrunkPlacer(7, 1, 0),
                BlockStateProvider.simple(ModBlocks.DESERT_POPLAR_LEAVES.get()),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 5),
                new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build());
        register(context, DESERT_POPLAR_2, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.DESERT_POPLAR_LOG.get()),
                new CamphorTrunkPlacer(8, 2, 1, 3, 3, 4, 0.8F, 2),
                BlockStateProvider.simple(ModBlocks.DESERT_POPLAR_LEAVES.get()),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build());
        register(context, DESERT_POPLAR_3, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.DESERT_POPLAR_LOG.get()),
                new AncientCamphorTrunkPlacer(11, 3, 2, 6, 3, 4, 0.6F, 5),
                BlockStateProvider.simple(ModBlocks.DESERT_POPLAR_LEAVES.get()),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 0, 1)).ignoreVines().build());

        register(context, WISTERIA_TREE, Feature.TREE, createWisteriaWithFallenLog(ModBlocks.CHINESE_WISTERIA.get(), ModBlocks.CHINESE_WISTERIA_PLANT.get()).build());
        register(context, PURPLE_WISTERIA_TREE, Feature.TREE, createWisteria(ModBlocks.CRAPE_MYRTLE_LEAVES.get(), ModBlocks.NANJING_WISTERIA.get(), ModBlocks.NANJING_WISTERIA_PLANT.get()).build());
        register(context, PURPLE_WISTERIA_TREE_WITH_FALLEN_LOG, Feature.TREE, createWisteriaWithFallenLog(ModBlocks.NANJING_WISTERIA.get(), ModBlocks.NANJING_WISTERIA_PLANT.get()).build());
        register(context, WHITE_WISTERIA_TREE, Feature.TREE, createWisteriaWithFallenLog(ModBlocks.WHITE_CHINESE_WISTERIA.get(), ModBlocks.WHITE_CHINESE_WISTERIA_PLANT.get()).build());
        register(context, RED_WISTERIA_TREE, Feature.TREE, createWisteriaWithFallenLog(ModBlocks.RED_CHINESE_WISTERIA.get(), ModBlocks.RED_CHINESE_WISTERIA_PLANT.get()).build());
        register(context, BLUE_WISTERIA_TREE, Feature.TREE, createWisteriaWithFallenLog(ModBlocks.BLUE_CHINESE_WISTERIA.get(), ModBlocks.BLUE_CHINESE_WISTERIA_PLANT.get()).build());
        register(context, TALL_WISTERIA_TREE, Feature.TREE, createTallWisteria(ModBlocks.CHINESE_WISTERIA.get(), ModBlocks.CHINESE_WISTERIA_PLANT.get(), 18, 6).build());
        register(context, TALL_PURPLE_WISTERIA_TREE, Feature.TREE, createTallWisteria(ModBlocks.NANJING_WISTERIA.get(), ModBlocks.NANJING_WISTERIA_PLANT.get(), 18, 6).build());
        register(context, TALL_WHITE_WISTERIA_TREE, Feature.TREE, createTallWisteria(ModBlocks.WHITE_CHINESE_WISTERIA.get(), ModBlocks.WHITE_CHINESE_WISTERIA_PLANT.get(), 18, 6).build());
        register(context, TALL_RED_WISTERIA_TREE, Feature.TREE, createTallWisteria(ModBlocks.RED_CHINESE_WISTERIA.get(), ModBlocks.RED_CHINESE_WISTERIA_PLANT.get(), 18, 6).build());
        register(context, TALL_BLUE_WISTERIA_TREE, Feature.TREE, createTallWisteria(ModBlocks.BLUE_CHINESE_WISTERIA.get(), ModBlocks.BLUE_CHINESE_WISTERIA_PLANT.get(), 18, 6).build());
        register(context, TALL_WISTERIA_TREE_2, Feature.TREE, createTallWisteria(ModBlocks.CHINESE_WISTERIA.get(), ModBlocks.CHINESE_WISTERIA_PLANT.get(), 24, 10).build());
        register(context, TALL_PURPLE_WISTERIA_TREE_2, Feature.TREE, createTallWisteria(ModBlocks.NANJING_WISTERIA.get(), ModBlocks.NANJING_WISTERIA_PLANT.get(), 24, 10).build());
        register(context, TALL_WHITE_WISTERIA_TREE_2, Feature.TREE, createTallWisteria(ModBlocks.WHITE_CHINESE_WISTERIA.get(), ModBlocks.WHITE_CHINESE_WISTERIA_PLANT.get(), 24, 10).build());
        register(context, TALL_RED_WISTERIA_TREE_2, Feature.TREE, createTallWisteria(ModBlocks.RED_CHINESE_WISTERIA.get(), ModBlocks.RED_CHINESE_WISTERIA_PLANT.get(), 24, 10).build());
        register(context, TALL_BLUE_WISTERIA_TREE_2, Feature.TREE, createTallWisteria(ModBlocks.BLUE_CHINESE_WISTERIA.get(), ModBlocks.BLUE_CHINESE_WISTERIA_PLANT.get(), 24, 10).build());

        register(context, CRAPE_MYRTLE_TREE, Feature.TREE, createBendingTree(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(ModBlocks.CRAPE_MYRTLE_LEAVES.get())).build());
        register(context, RED_CRAPE_MYRTLE_TREE, Feature.TREE, createBendingTree(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(ModBlocks.RED_CRAPE_MYRTLE_LEAVES.get())).build());
        register(context, PINK_CRAPE_MYRTLE_TREE, Feature.TREE, createBendingTree(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(ModBlocks.PINK_CRAPE_MYRTLE_LEAVES.get())).build());
        register(context, WHITE_CRAPE_MYRTLE_TREE, Feature.TREE, createBendingTree(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(ModBlocks.WHITE_CRAPE_MYRTLE_LEAVES.get())).build());
        register(context, CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG, Feature.TREE, createBendingTree(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(ModBlocks.CRAPE_MYRTLE_LEAVES.get())).decorators(
                List.of(fallenLog(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());
        register(context, RED_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG, Feature.TREE, createBendingTree(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(ModBlocks.RED_CRAPE_MYRTLE_LEAVES.get())).decorators(
                List.of(fallenLog(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());
        register(context, PINK_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG, Feature.TREE, createBendingTree(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(ModBlocks.PINK_CRAPE_MYRTLE_LEAVES.get())).decorators(
                List.of(fallenLog(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());
        register(context, WHITE_CRAPE_MYRTLE_TREE_WITH_FALLEN_LOG, Feature.TREE, createBendingTree(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(ModBlocks.WHITE_CRAPE_MYRTLE_LEAVES.get())).decorators(
                List.of(fallenLog(ModBlocks.CRAPE_MYRTLE_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());

        register(context, FLOWERING_AZALEA_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(Blocks.FLOWERING_AZALEA_LEAVES.defaultBlockState(), 3, Blocks.AZALEA_LEAVES.defaultBlockState())).build());
        register(context, RED_AZALEA_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(ModBlocks.RED_AZALEA_LEAVES.get().defaultBlockState(), 2, Blocks.AZALEA_LEAVES.defaultBlockState())).build());
        register(context, MAYING_RHODODENDRON_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(ModBlocks.MAYING_RHODODENDRON_LEAVES.get().defaultBlockState(), 2, Blocks.AZALEA_LEAVES.defaultBlockState())).build());
        register(context, DEWDROP_RHODODENDRON_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(ModBlocks.DEWDROP_RHODODENDRON_LEAVES.get().defaultBlockState(), 2, Blocks.AZALEA_LEAVES.defaultBlockState())).build());
        register(context, CHARMING_RHODODENDRON_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(ModBlocks.CHARMING_RHODODENDRON_LEAVES.get().defaultBlockState(), 2, Blocks.AZALEA_LEAVES.defaultBlockState())).build());
        register(context, GREAT_WHITE_RHODODENDRON_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(ModBlocks.GREAT_WHITE_RHODODENDRON_LEAVES.get().defaultBlockState(), 2, Blocks.AZALEA_LEAVES.defaultBlockState())).build());
        register(context, PURPLE_RHODODENDRON_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(ModBlocks.PURPLE_RHODODENDRON_LEAVES.get().defaultBlockState(), 2, Blocks.AZALEA_LEAVES.defaultBlockState())).build());
        register(context, PINK_RHODODENDRON_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(ModBlocks.PINK_RHODODENDRON_LEAVES.get().defaultBlockState(), 2, Blocks.AZALEA_LEAVES.defaultBlockState())).build());
        register(context, CHINESE_AZALEA_TREE_KEY, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(),
                weightedLeaves(ModBlocks.CHINESE_AZALEA_LEAVES.get().defaultBlockState(), 2, Blocks.AZALEA_LEAVES.defaultBlockState())).build());

        register(context, CAMELLIA_TREE, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(ModBlocks.CAMELLIA_LEAVES.get())).build());
        register(context, WHITE_CAMELLIA_TREE, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(ModBlocks.WHITE_CAMELLIA_LEAVES.get())).build());
        register(context, PINK_CAMELLIA_TREE, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(ModBlocks.PINK_CAMELLIA_LEAVES.get())).build());
        register(context, VERSICOLOR_CAMELLIA_TREE, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(ModBlocks.VERSICOLOR_CAMELLIA_LEAVES.get())).build());
        register(context, CAMELLIA_TREE_WITH_FALLEN_LOG, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(ModBlocks.CAMELLIA_LEAVES.get())).decorators(
                List.of(fallenLog(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());
        register(context, WHITE_CAMELLIA_TREE_WITH_FALLEN_LOG, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(ModBlocks.WHITE_CAMELLIA_LEAVES.get())).decorators(
                List.of(fallenLog(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());
        register(context, PINK_CAMELLIA_TREE_WITH_FALLEN_LOG, Feature.TREE, createBendingTree(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(ModBlocks.PINK_CAMELLIA_LEAVES.get())).decorators(
                List.of(fallenLog(ModBlocks.CAMPHOR_LOG.get(), BlockStateProvider.simple(Blocks.MOSS_CARPET), 0.6F))).build());
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.parse(OrnPlants.MODID + ":" + name));
    }

    @SuppressWarnings("SameParameterValue")
    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
