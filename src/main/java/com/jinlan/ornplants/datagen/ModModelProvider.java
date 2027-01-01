package com.jinlan.ornplants.datagen;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.block.FlowerBlocks.LotusBlock;
import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.block.WeepingBlocks.*;
import com.jinlan.ornplants.block.foodBlock.CrabappleBlock;
import com.jinlan.ornplants.block.foodBlock.CrabapplePlateBlock;
import com.jinlan.ornplants.block.foodBlock.PeachBlock;
import com.jinlan.ornplants.block.foodBlock.PeachPlateBlock;
import com.jinlan.ornplants.block.xiangnangBlocks.MeiXiangnangBlock;
import com.jinlan.ornplants.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {
    private static final Identifier LEAF_PILE_PARENT = Identifier.parse(OrnPlants.MODID + ":block/leaf_pile");
    private static final TextureSlot LEAF = TextureSlot.create("leaf");
    private static final TextureSlot LEAF_1 = TextureSlot.create("leaf_1");
    private static final TextureSlot LEAF_2 = TextureSlot.create("leaf_2");
    private static final TextureSlot CRABAPPLE = TextureSlot.create("crabapple");
    private static final TextureSlot PEACH = TextureSlot.create("peach");
    private static final TextureSlot MEI = TextureSlot.create("mei");
    private static final TextureSlot PLATE = TextureSlot.create("plate");
    private static final TextureSlot PETAL = TextureSlot.create("petal");
    private static final TextureSlot PETAL_SMALL = TextureSlot.create("petal_small");
    private static final TextureSlot BAMBOO_SLOT = TextureSlot.create("bamboo");
    private static final TextureSlot SILK = TextureSlot.create("silk");
    private static final ModelTemplate LOTUS_TOP_TEMPLATE = new ModelTemplate(
            Optional.of(Identifier.parse(OrnPlants.MODID + ":block/lotus_petals")),
            Optional.empty(),
            PETAL, PETAL_SMALL, TextureSlot.STEM);
    private static final ModelTemplate LEAF_PILE = new ModelTemplate(
            Optional.of(LEAF_PILE_PARENT),
            Optional.empty(),
            LEAF
    );
    private static final Set<Item> HANDWRITTEN_ITEMS = Set.of(
            ModItems.ZIYING_SPEAR.get(), ModItems.SUYU_SPEAR.get(), ModItems.ZIYU_YUANYANG_SPEAR.get()
    );
    private static final Set<Block> HANDWRITTEN_BLOCKS = Set.of(
            ModBlocks.MISCANTHUS.get(), ModBlocks.GOLDEN_MISCANTHUS.get(),
            ModBlocks.CAMELLIA_LEAVES.get(), ModBlocks.PINK_CAMELLIA_LEAVES.get(),
            ModBlocks.WHITE_CAMELLIA_LEAVES.get(), ModBlocks.VERSICOLOR_CAMELLIA_LEAVES.get(),
            ModBlocks.RED_MEI_LEAVES.get(),
            ModBlocks.CAMPHOR_LEAVES.get(), ModBlocks.NEW_CAMPHOR_LEAVES.get(),
            ModBlocks.HANGING_MEI.get()
    );
    private static final Set<Block> ITEM_ONLY = Set.of(
            ModBlocks.LOTUS_LEAF.get(),
            ModBlocks.CHINESE_ROSE.get(), ModBlocks.PINK_CHINESE_ROSE.get(),
            ModBlocks.YELLOW_CHINESE_ROSE.get(), ModBlocks.WHITE_CHINESE_ROSE.get(),
            ModBlocks.PURPLE_CHINESE_ROSE.get(), ModBlocks.RED_PINK_CHINESE_ROSE.get(),
            ModBlocks.RED_YELLOW_CHINESE_ROSE.get(), ModBlocks.RED_WHITE_CHINESE_ROSE.get(),
            ModBlocks.PINK_WHITE_CHINESE_ROSE.get(), ModBlocks.YELLOW_WHITE_CHINESE_ROSE.get(),
            ModBlocks.PURPLE_WHITE_CHINESE_ROSE.get(), ModBlocks.BAOHUA_CHINESE_ROSE.get(),
            ModBlocks.WOOD_SORREL.get(), ModBlocks.PINK_WOOD_SORREL.get(),
            ModBlocks.WHITE_WOOD_SORREL.get(), ModBlocks.ORANGE_WOOD_SORREL.get(),
            ModBlocks.PEACH_PINK_PETALS.get(), ModBlocks.FRAGRANT_SNOW_PETALS.get(), ModBlocks.SPRING_PETALS.get(),
            ModBlocks.ORNAMENTAL_PEACH_PETALS.get(), ModBlocks.WILD_PEACH_PETALS.get(),
            ModBlocks.SWEETGUM_LEAF_0.get(), ModBlocks.SWEETGUM_LEAF_1.get(), ModBlocks.GINKGO_LEAF.get(),
            ModBlocks.FOUNTAIN_GRASS.get(), ModBlocks.PINK_FOUNTAIN_GRASS.get(),
            ModBlocks.PURPLE_FOUNTAIN_GRASS.get(), ModBlocks.WHITE_FOUNTAIN_GRASS.get(),
            ModBlocks.QUNFANG_SCROLL.get(), ModBlocks.MUXUE_GRASS_BLOCK.get()
    );
    private static final Set<Block> BLOCKSTATE_ONLY_HANDWRITTEN = Set.of(
            ModBlocks.MOTTLED_BAMBOO.get(), ModBlocks.BLACK_BAMBOO.get(),
            ModBlocks.BAMBOO_SHOOTS_SOUP.get(), ModBlocks.LOTUS_ROOT_SOUP.get(),
            ModBlocks.LOTUS_SEED_SOUP.get(), ModBlocks.MUXUE_SOUP.get()
    );

    public ModModelProvider(PackOutput output) {
        super(output, OrnPlants.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators g, ItemModelGenerators itemModels) {
        registerWoodFamilies(g);
        registerLeaves(g);
        registerSaplings(g);
        registerFlowers(g);
        registerTallFlowers(g);
        registerWeepingMei(g);
        registerWisteria(g);
        registerLotus(g);
        registerHangingFruits(g);
        registerFruits(g);
        registerFruitPlates(g);
        registerBamboo(g, itemModels);
        registerHardyBanana(g);
        registerLeafPiles(g);
        registerXiangNang(g);
        registerMiscBlocks(g);
        registerHandwrittenBlockItems(g);
        registerItems(itemModels);
    }

    private record WoodSet(Block log, Block wood, @Nullable Block strippedLog, @Nullable Block strippedWood,
                           Block planks, Block shelves, Block stairs, Block slab, Block button, Block pressurePlate,
                           Block fence, Block fenceGate, Block door, Block trapdoor,
                           Block sign, Block wallSign, Block hangingSign, Block wallHangingSign) {
    }

    private void registerWoodFamilies(BlockModelGenerators g) {
        List<WoodSet> sets = List.of(
                // 1. 红梅
                new WoodSet(
                        ModBlocks.RED_MEI_LOG.get(), ModBlocks.RED_MEI_WOOD.get(),
                        ModBlocks.STRIPPED_RED_MEI_LOG.get(), ModBlocks.STRIPPED_RED_MEI_WOOD.get(),
                        ModBlocks.RED_MEI_PLANKS.get(), ModBlocks.RED_MEI_SHELF.get(),
                        ModBlocks.RED_MEI_STAIRS.get(), ModBlocks.RED_MEI_SLAB.get(),
                        ModBlocks.RED_MEI_BUTTON.get(), ModBlocks.RED_MEI_PRESSURE_PLATE.get(),
                        ModBlocks.RED_MEI_FENCE.get(), ModBlocks.RED_MEI_FENCE_GATE.get(),
                        ModBlocks.RED_MEI_DOOR.get(), ModBlocks.RED_MEI_TRAPDOOR.get(),
                        ModBlocks.RED_MEI_SIGN.get(), ModBlocks.RED_MEI_WALL_SIGN.get(),
                        ModBlocks.RED_MEI_HANGING_SIGN.get(), ModBlocks.RED_MEI_WALL_HANGING_SIGN.get()),
                // 2. 白梅
                new WoodSet(
                        ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.WHITE_MEI_WOOD.get(),
                        ModBlocks.STRIPPED_WHITE_MEI_LOG.get(), ModBlocks.STRIPPED_WHITE_MEI_WOOD.get(),
                        ModBlocks.WHITE_MEI_PLANKS.get(), ModBlocks.WHITE_MEI_SHELF.get(),
                        ModBlocks.WHITE_MEI_STAIRS.get(), ModBlocks.WHITE_MEI_SLAB.get(),
                        ModBlocks.WHITE_MEI_BUTTON.get(), ModBlocks.WHITE_MEI_PRESSURE_PLATE.get(),
                        ModBlocks.WHITE_MEI_FENCE.get(), ModBlocks.WHITE_MEI_FENCE_GATE.get(),
                        ModBlocks.WHITE_MEI_DOOR.get(), ModBlocks.WHITE_MEI_TRAPDOOR.get(),
                        ModBlocks.WHITE_MEI_SIGN.get(), ModBlocks.WHITE_MEI_WALL_SIGN.get(),
                        ModBlocks.WHITE_MEI_HANGING_SIGN.get(), ModBlocks.WHITE_MEI_WALL_HANGING_SIGN.get()),
                // 3. 绿萼梅
                new WoodSet(
                        ModBlocks.GREEN_CALYX_MEI_LOG.get(), ModBlocks.GREEN_CALYX_MEI_WOOD.get(),
                        ModBlocks.STRIPPED_GREEN_CALYX_MEI_LOG.get(), ModBlocks.STRIPPED_GREEN_CALYX_MEI_WOOD.get(),
                        ModBlocks.GREEN_CALYX_MEI_PLANKS.get(), ModBlocks.GREEN_CALYX_MEI_SHELF.get(),
                        ModBlocks.GREEN_CALYX_MEI_STAIRS.get(), ModBlocks.GREEN_CALYX_MEI_SLAB.get(),
                        ModBlocks.GREEN_CALYX_MEI_BUTTON.get(), ModBlocks.GREEN_CALYX_MEI_PRESSURE_PLATE.get(),
                        ModBlocks.GREEN_CALYX_MEI_FENCE.get(), ModBlocks.GREEN_CALYX_MEI_FENCE_GATE.get(),
                        ModBlocks.GREEN_CALYX_MEI_DOOR.get(), ModBlocks.GREEN_CALYX_MEI_TRAPDOOR.get(),
                        ModBlocks.GREEN_CALYX_MEI_SIGN.get(), ModBlocks.GREEN_CALYX_MEI_WALL_SIGN.get(),
                        ModBlocks.GREEN_CALYX_MEI_HANGING_SIGN.get(), ModBlocks.GREEN_CALYX_MEI_WALL_HANGING_SIGN.get()),
                // 4. 宫粉梅
                new WoodSet(
                        ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.DOUBLE_PINK_MEI_WOOD.get(),
                        ModBlocks.STRIPPED_DOUBLE_PINK_MEI_LOG.get(), ModBlocks.STRIPPED_DOUBLE_PINK_MEI_WOOD.get(),
                        ModBlocks.DOUBLE_PINK_MEI_PLANKS.get(), ModBlocks.DOUBLE_PINK_MEI_SHELF.get(),
                        ModBlocks.DOUBLE_PINK_MEI_STAIRS.get(), ModBlocks.DOUBLE_PINK_MEI_SLAB.get(),
                        ModBlocks.DOUBLE_PINK_MEI_BUTTON.get(), ModBlocks.DOUBLE_PINK_MEI_PRESSURE_PLATE.get(),
                        ModBlocks.DOUBLE_PINK_MEI_FENCE.get(), ModBlocks.DOUBLE_PINK_MEI_FENCE_GATE.get(),
                        ModBlocks.DOUBLE_PINK_MEI_DOOR.get(), ModBlocks.DOUBLE_PINK_MEI_TRAPDOOR.get(),
                        ModBlocks.DOUBLE_PINK_MEI_SIGN.get(), ModBlocks.DOUBLE_PINK_MEI_WALL_SIGN.get(),
                        ModBlocks.DOUBLE_PINK_MEI_HANGING_SIGN.get(), ModBlocks.DOUBLE_PINK_MEI_WALL_HANGING_SIGN.get()),
                // 5. 海棠
                new WoodSet(
                        ModBlocks.CRABAPPLE_LOG.get(), ModBlocks.CRABAPPLE_WOOD.get(),
                        ModBlocks.STRIPPED_CRABAPPLE_LOG.get(), ModBlocks.STRIPPED_CRABAPPLE_WOOD.get(),
                        ModBlocks.CRABAPPLE_PLANKS.get(), ModBlocks.CRABAPPLE_SHELF.get(),
                        ModBlocks.CRABAPPLE_STAIRS.get(), ModBlocks.CRABAPPLE_SLAB.get(),
                        ModBlocks.CRABAPPLE_BUTTON.get(), ModBlocks.CRABAPPLE_PRESSURE_PLATE.get(),
                        ModBlocks.CRABAPPLE_FENCE.get(), ModBlocks.CRABAPPLE_FENCE_GATE.get(),
                        ModBlocks.CRABAPPLE_DOOR.get(), ModBlocks.CRABAPPLE_TRAPDOOR.get(),
                        ModBlocks.CRABAPPLE_SIGN.get(), ModBlocks.CRABAPPLE_WALL_SIGN.get(),
                        ModBlocks.CRABAPPLE_HANGING_SIGN.get(), ModBlocks.CRABAPPLE_WALL_HANGING_SIGN.get()),
                // 6. 杏
                new WoodSet(
                        ModBlocks.APRICOT_LOG.get(), ModBlocks.APRICOT_WOOD.get(),
                        ModBlocks.STRIPPED_APRICOT_LOG.get(), ModBlocks.STRIPPED_APRICOT_WOOD.get(),
                        ModBlocks.APRICOT_PLANKS.get(), ModBlocks.APRICOT_SHELF.get(),
                        ModBlocks.APRICOT_STAIRS.get(), ModBlocks.APRICOT_SLAB.get(),
                        ModBlocks.APRICOT_BUTTON.get(), ModBlocks.APRICOT_PRESSURE_PLATE.get(),
                        ModBlocks.APRICOT_FENCE.get(), ModBlocks.APRICOT_FENCE_GATE.get(),
                        ModBlocks.APRICOT_DOOR.get(), ModBlocks.APRICOT_TRAPDOOR.get(),
                        ModBlocks.APRICOT_SIGN.get(), ModBlocks.APRICOT_WALL_SIGN.get(),
                        ModBlocks.APRICOT_HANGING_SIGN.get(), ModBlocks.APRICOT_WALL_HANGING_SIGN.get()),
                // 7. 桃
                new WoodSet(
                        ModBlocks.PEACH_LOG.get(), ModBlocks.PEACH_WOOD.get(),
                        ModBlocks.STRIPPED_PEACH_LOG.get(), ModBlocks.STRIPPED_PEACH_WOOD.get(),
                        ModBlocks.PEACH_PLANKS.get(), ModBlocks.PEACH_SHELF.get(),
                        ModBlocks.PEACH_STAIRS.get(), ModBlocks.PEACH_SLAB.get(),
                        ModBlocks.PEACH_BUTTON.get(), ModBlocks.PEACH_PRESSURE_PLATE.get(),
                        ModBlocks.PEACH_FENCE.get(), ModBlocks.PEACH_FENCE_GATE.get(),
                        ModBlocks.PEACH_DOOR.get(), ModBlocks.PEACH_TRAPDOOR.get(),
                        ModBlocks.PEACH_SIGN.get(), ModBlocks.PEACH_WALL_SIGN.get(),
                        ModBlocks.PEACH_HANGING_SIGN.get(), ModBlocks.PEACH_WALL_HANGING_SIGN.get()),
                // 8. 梨
                new WoodSet(
                        ModBlocks.PEAR_LOG.get(), ModBlocks.PEAR_WOOD.get(),
                        ModBlocks.STRIPPED_PEAR_LOG.get(), ModBlocks.STRIPPED_PEAR_WOOD.get(),
                        ModBlocks.PEAR_PLANKS.get(), ModBlocks.PEAR_SHELF.get(),
                        ModBlocks.PEAR_STAIRS.get(), ModBlocks.PEAR_SLAB.get(),
                        ModBlocks.PEAR_BUTTON.get(), ModBlocks.PEAR_PRESSURE_PLATE.get(),
                        ModBlocks.PEAR_FENCE.get(), ModBlocks.PEAR_FENCE_GATE.get(),
                        ModBlocks.PEAR_DOOR.get(), ModBlocks.PEAR_TRAPDOOR.get(),
                        ModBlocks.PEAR_SIGN.get(), ModBlocks.PEAR_WALL_SIGN.get(),
                        ModBlocks.PEAR_HANGING_SIGN.get(), ModBlocks.PEAR_WALL_HANGING_SIGN.get()),
                // 9. 紫叶李
                new WoodSet(
                        ModBlocks.PURPLE_LEAF_PLUM_LOG.get(), ModBlocks.PURPLE_LEAF_PLUM_WOOD.get(),
                        ModBlocks.STRIPPED_PURPLE_LEAF_PLUM_LOG.get(), ModBlocks.STRIPPED_PURPLE_LEAF_PLUM_WOOD.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_PLANKS.get(), ModBlocks.PURPLE_LEAF_PLUM_SHELF.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_STAIRS.get(), ModBlocks.PURPLE_LEAF_PLUM_SLAB.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_BUTTON.get(), ModBlocks.PURPLE_LEAF_PLUM_PRESSURE_PLATE.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_FENCE.get(), ModBlocks.PURPLE_LEAF_PLUM_FENCE_GATE.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_DOOR.get(), ModBlocks.PURPLE_LEAF_PLUM_TRAPDOOR.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_SIGN.get(), ModBlocks.PURPLE_LEAF_PLUM_WALL_SIGN.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_HANGING_SIGN.get(), ModBlocks.PURPLE_LEAF_PLUM_WALL_HANGING_SIGN.get()),
                // 10. 桂花
                new WoodSet(
                        ModBlocks.OSMANTHUS_LOG.get(), ModBlocks.OSMANTHUS_WOOD.get(),
                        ModBlocks.STRIPPED_OSMANTHUS_LOG.get(), ModBlocks.STRIPPED_OSMANTHUS_WOOD.get(),
                        ModBlocks.OSMANTHUS_PLANKS.get(), ModBlocks.OSMANTHUS_SHELF.get(),
                        ModBlocks.OSMANTHUS_STAIRS.get(), ModBlocks.OSMANTHUS_SLAB.get(),
                        ModBlocks.OSMANTHUS_BUTTON.get(), ModBlocks.OSMANTHUS_PRESSURE_PLATE.get(),
                        ModBlocks.OSMANTHUS_FENCE.get(), ModBlocks.OSMANTHUS_FENCE_GATE.get(),
                        ModBlocks.OSMANTHUS_DOOR.get(), ModBlocks.OSMANTHUS_TRAPDOOR.get(),
                        ModBlocks.OSMANTHUS_SIGN.get(), ModBlocks.OSMANTHUS_WALL_SIGN.get(),
                        ModBlocks.OSMANTHUS_HANGING_SIGN.get(), ModBlocks.OSMANTHUS_WALL_HANGING_SIGN.get()),
                // 11. 银杏
                new WoodSet(
                        ModBlocks.GINKGO_LOG.get(), ModBlocks.GINKGO_WOOD.get(),
                        ModBlocks.STRIPPED_GINKGO_LOG.get(), ModBlocks.STRIPPED_GINKGO_WOOD.get(),
                        ModBlocks.GINKGO_PLANKS.get(), ModBlocks.GINKGO_SHELF.get(),
                        ModBlocks.GINKGO_STAIRS.get(), ModBlocks.GINKGO_SLAB.get(),
                        ModBlocks.GINKGO_BUTTON.get(), ModBlocks.GINKGO_PRESSURE_PLATE.get(),
                        ModBlocks.GINKGO_FENCE.get(), ModBlocks.GINKGO_FENCE_GATE.get(),
                        ModBlocks.GINKGO_DOOR.get(), ModBlocks.GINKGO_TRAPDOOR.get(),
                        ModBlocks.GINKGO_SIGN.get(), ModBlocks.GINKGO_WALL_SIGN.get(),
                        ModBlocks.GINKGO_HANGING_SIGN.get(), ModBlocks.GINKGO_WALL_HANGING_SIGN.get()),
                // 12. 梧桐
                new WoodSet(
                        ModBlocks.CHINESE_PARASOL_LOG.get(), ModBlocks.CHINESE_PARASOL_WOOD.get(),
                        ModBlocks.STRIPPED_CHINESE_PARASOL_LOG.get(), ModBlocks.STRIPPED_CHINESE_PARASOL_WOOD.get(),
                        ModBlocks.CHINESE_PARASOL_PLANKS.get(), ModBlocks.CHINESE_PARASOL_SHELF.get(),
                        ModBlocks.CHINESE_PARASOL_STAIRS.get(), ModBlocks.CHINESE_PARASOL_SLAB.get(),
                        ModBlocks.CHINESE_PARASOL_BUTTON.get(), ModBlocks.CHINESE_PARASOL_PRESSURE_PLATE.get(),
                        ModBlocks.CHINESE_PARASOL_FENCE.get(), ModBlocks.CHINESE_PARASOL_FENCE_GATE.get(),
                        ModBlocks.CHINESE_PARASOL_DOOR.get(), ModBlocks.CHINESE_PARASOL_TRAPDOOR.get(),
                        ModBlocks.CHINESE_PARASOL_SIGN.get(), ModBlocks.CHINESE_PARASOL_WALL_SIGN.get(),
                        ModBlocks.CHINESE_PARASOL_HANGING_SIGN.get(), ModBlocks.CHINESE_PARASOL_WALL_HANGING_SIGN.get()),
                // 13. 枫香
                new WoodSet(
                        ModBlocks.SWEETGUM_LOG.get(), ModBlocks.SWEETGUM_WOOD.get(),
                        ModBlocks.STRIPPED_SWEETGUM_LOG.get(), ModBlocks.STRIPPED_SWEETGUM_WOOD.get(),
                        ModBlocks.SWEETGUM_PLANKS.get(), ModBlocks.SWEETGUM_SHELF.get(),
                        ModBlocks.SWEETGUM_STAIRS.get(), ModBlocks.SWEETGUM_SLAB.get(),
                        ModBlocks.SWEETGUM_BUTTON.get(), ModBlocks.SWEETGUM_PRESSURE_PLATE.get(),
                        ModBlocks.SWEETGUM_FENCE.get(), ModBlocks.SWEETGUM_FENCE_GATE.get(),
                        ModBlocks.SWEETGUM_DOOR.get(), ModBlocks.SWEETGUM_TRAPDOOR.get(),
                        ModBlocks.SWEETGUM_SIGN.get(), ModBlocks.SWEETGUM_WALL_SIGN.get(),
                        ModBlocks.SWEETGUM_HANGING_SIGN.get(), ModBlocks.SWEETGUM_WALL_HANGING_SIGN.get()),
                // 14. 樟
                new WoodSet(
                        ModBlocks.CAMPHOR_LOG.get(), ModBlocks.CAMPHOR_WOOD.get(),
                        ModBlocks.STRIPPED_CAMPHOR_LOG.get(), ModBlocks.STRIPPED_CAMPHOR_WOOD.get(),
                        ModBlocks.CAMPHOR_PLANKS.get(), ModBlocks.CAMPHOR_SHELF.get(),
                        ModBlocks.CAMPHOR_STAIRS.get(), ModBlocks.CAMPHOR_SLAB.get(),
                        ModBlocks.CAMPHOR_BUTTON.get(), ModBlocks.CAMPHOR_PRESSURE_PLATE.get(),
                        ModBlocks.CAMPHOR_FENCE.get(), ModBlocks.CAMPHOR_FENCE_GATE.get(),
                        ModBlocks.CAMPHOR_DOOR.get(), ModBlocks.CAMPHOR_TRAPDOOR.get(),
                        ModBlocks.CAMPHOR_SIGN.get(), ModBlocks.CAMPHOR_WALL_SIGN.get(),
                        ModBlocks.CAMPHOR_HANGING_SIGN.get(), ModBlocks.CAMPHOR_WALL_HANGING_SIGN.get()),
                // 15. 珙桐
                new WoodSet(
                        ModBlocks.DOVE_TREE_LOG.get(), ModBlocks.DOVE_TREE_WOOD.get(),
                        ModBlocks.STRIPPED_DOVE_TREE_LOG.get(), ModBlocks.STRIPPED_DOVE_TREE_WOOD.get(),
                        ModBlocks.DOVE_TREE_PLANKS.get(), ModBlocks.DOVE_TREE_SHELF.get(),
                        ModBlocks.DOVE_TREE_STAIRS.get(), ModBlocks.DOVE_TREE_SLAB.get(),
                        ModBlocks.DOVE_TREE_BUTTON.get(), ModBlocks.DOVE_TREE_PRESSURE_PLATE.get(),
                        ModBlocks.DOVE_TREE_FENCE.get(), ModBlocks.DOVE_TREE_FENCE_GATE.get(),
                        ModBlocks.DOVE_TREE_DOOR.get(), ModBlocks.DOVE_TREE_TRAPDOOR.get(),
                        ModBlocks.DOVE_TREE_SIGN.get(), ModBlocks.DOVE_TREE_WALL_SIGN.get(),
                        ModBlocks.DOVE_TREE_HANGING_SIGN.get(), ModBlocks.DOVE_TREE_WALL_HANGING_SIGN.get()),
                // 16. 苦楝
                new WoodSet(
                        ModBlocks.CHINABERRY_LOG.get(), ModBlocks.CHINABERRY_WOOD.get(),
                        ModBlocks.STRIPPED_CHINABERRY_LOG.get(), ModBlocks.STRIPPED_CHINABERRY_WOOD.get(),
                        ModBlocks.CHINABERRY_PLANKS.get(), ModBlocks.CHINABERRY_SHELF.get(),
                        ModBlocks.CHINABERRY_STAIRS.get(), ModBlocks.CHINABERRY_SLAB.get(),
                        ModBlocks.CHINABERRY_BUTTON.get(), ModBlocks.CHINABERRY_PRESSURE_PLATE.get(),
                        ModBlocks.CHINABERRY_FENCE.get(), ModBlocks.CHINABERRY_FENCE_GATE.get(),
                        ModBlocks.CHINABERRY_DOOR.get(), ModBlocks.CHINABERRY_TRAPDOOR.get(),
                        ModBlocks.CHINABERRY_SIGN.get(), ModBlocks.CHINABERRY_WALL_SIGN.get(),
                        ModBlocks.CHINABERRY_HANGING_SIGN.get(), ModBlocks.CHINABERRY_WALL_HANGING_SIGN.get()),
                // 17. 胡杨
                new WoodSet(
                        ModBlocks.DESERT_POPLAR_LOG.get(), ModBlocks.DESERT_POPLAR_WOOD.get(),
                        ModBlocks.STRIPPED_DESERT_POPLAR_LOG.get(), ModBlocks.STRIPPED_DESERT_POPLAR_WOOD.get(),
                        ModBlocks.DESERT_POPLAR_PLANKS.get(), ModBlocks.DESERT_POPLAR_SHELF.get(),
                        ModBlocks.DESERT_POPLAR_STAIRS.get(), ModBlocks.DESERT_POPLAR_SLAB.get(),
                        ModBlocks.DESERT_POPLAR_BUTTON.get(), ModBlocks.DESERT_POPLAR_PRESSURE_PLATE.get(),
                        ModBlocks.DESERT_POPLAR_FENCE.get(), ModBlocks.DESERT_POPLAR_FENCE_GATE.get(),
                        ModBlocks.DESERT_POPLAR_DOOR.get(), ModBlocks.DESERT_POPLAR_TRAPDOOR.get(),
                        ModBlocks.DESERT_POPLAR_SIGN.get(), ModBlocks.DESERT_POPLAR_WALL_SIGN.get(),
                        ModBlocks.DESERT_POPLAR_HANGING_SIGN.get(), ModBlocks.DESERT_POPLAR_WALL_HANGING_SIGN.get()),
                // 18. 紫薇
                new WoodSet(
                        ModBlocks.CRAPE_MYRTLE_LOG.get(), ModBlocks.CRAPE_MYRTLE_WOOD.get(),
                        null, null,
                        ModBlocks.CRAPE_MYRTLE_PLANKS.get(), ModBlocks.CRAPE_MYRTLE_SHELF.get(),
                        ModBlocks.CRAPE_MYRTLE_STAIRS.get(), ModBlocks.CRAPE_MYRTLE_SLAB.get(),
                        ModBlocks.CRAPE_MYRTLE_BUTTON.get(), ModBlocks.CRAPE_MYRTLE_PRESSURE_PLATE.get(),
                        ModBlocks.CRAPE_MYRTLE_FENCE.get(), ModBlocks.CRAPE_MYRTLE_FENCE_GATE.get(),
                        ModBlocks.CRAPE_MYRTLE_DOOR.get(), ModBlocks.CRAPE_MYRTLE_TRAPDOOR.get(),
                        ModBlocks.CRAPE_MYRTLE_SIGN.get(), ModBlocks.CRAPE_MYRTLE_WALL_SIGN.get(),
                        ModBlocks.CRAPE_MYRTLE_HANGING_SIGN.get(), ModBlocks.CRAPE_MYRTLE_WALL_HANGING_SIGN.get())
        );

        for (WoodSet ws : sets) {
            generateWoodSet(g, ws);
        }
    }

    private void registerHangingFruits(BlockModelGenerators g) {
        facingHangingFruitBlock(g, ModBlocks.HANGING_CRABAPPLE.get(), "crabapple");
        facingHangingFruitBlock(g, ModBlocks.HANGING_GOLDEN_CRABAPPLE.get(), "golden_crabapple");
        hangingFruitBlock(g, ModBlocks.HANGING_CLOUD_APRICOT.get(), "peach", PEACH, "cloud_apricot");
        hangingFruitBlock(g, ModBlocks.HANGING_IMMORTAL_PEACH.get(), "peach", PEACH, "immortal_peach");
        hangingFruitBlock(g, ModBlocks.HANGING_GOLDEN_MEI.get(), "mei_fruit", MEI, "golden_mei");
    }

    private void registerLeaves(BlockModelGenerators g) {
        Block[] leaves = {
                // 梅系
                ModBlocks.WHITE_MEI_LEAVES.get(),
                ModBlocks.PINK_MEI_LEAVES.get(),
                ModBlocks.GOLDEN_MEI_LEAVES.get(),
                ModBlocks.GREEN_CALYX_MEI_LEAVES.get(),
                ModBlocks.DOUBLE_PINK_MEI_LEAVES.get(),
                ModBlocks.DOUBLE_WHITE_MEI_LEAVES.get(),
                ModBlocks.FLAVESCENS_MEI_LEAVES.get(),
                ModBlocks.VERSICOLOR_MEI_LEAVES.get(),
                // 海棠
                ModBlocks.UPRIGHT_CRABAPPLE_LEAVES.get(),
                ModBlocks.WHITE_CRABAPPLE_LEAVES.get(),
                ModBlocks.GOLDEN_CRABAPPLE_LEAVES.get(),
                ModBlocks.WEEPING_CRABAPPLE_LEAVES.get(),
                // 杏
                ModBlocks.PINK_APRICOT_LEAVES.get(),
                ModBlocks.WHITE_APRICOT_LEAVES.get(),
                ModBlocks.CLOUD_APRICOT_LEAVES.get(),
                // 桃
                ModBlocks.ORNAMENTAL_PEACH_LEAVES.get(),
                ModBlocks.WILD_PEACH_LEAVES.get(),
                ModBlocks.WHITE_PEACH_LEAVES.get(),
                ModBlocks.IMMORTAL_PEACH_LEAVES.get(),
                // 梨 / 台湾樱花
                ModBlocks.PEAR_LEAVES.get(),
                ModBlocks.TAIWAN_CHERRY_LEAVES.get(),
                // 紫叶李
                ModBlocks.FLOWERING_PURPLE_LEAF_PLUM_LEAVES.get(),
                ModBlocks.PURPLE_LEAF_PLUM_LEAVES.get(),
                // 桂花
                ModBlocks.GOLDEN_OSMANTHUS_LEAVES.get(),
                ModBlocks.ORANGE_OSMANTHUS_LEAVES.get(),
                ModBlocks.WHITE_OSMANTHUS_LEAVES.get(),
                // 银杏
                ModBlocks.GOLDEN_GINKGO_LEAVES.get(),
                // 梧桐
                ModBlocks.YELLOW_CHINESE_PARASOL_LEAVES.get(),
                ModBlocks.GREEN_CHINESE_PARASOL_LEAVES.get(),
                // 枫香
                ModBlocks.SWEETGUM_LEAVES.get(),
                // 珙桐
                ModBlocks.DOVE_TREE_LEAVES.get(),
                ModBlocks.DOVE_TREE_BLOSSOM_LEAVES.get(),
                // 苦楝
                ModBlocks.CHINABERRY_LEAVES.get(),
                // 胡杨
                ModBlocks.DESERT_POPLAR_LEAVES.get(),
                // 紫薇
                ModBlocks.CRAPE_MYRTLE_LEAVES.get(),
                ModBlocks.RED_CRAPE_MYRTLE_LEAVES.get(),
                ModBlocks.PINK_CRAPE_MYRTLE_LEAVES.get(),
                ModBlocks.WHITE_CRAPE_MYRTLE_LEAVES.get(),
                // 杜鹃
                ModBlocks.RED_AZALEA_LEAVES.get(),
                ModBlocks.MAYING_RHODODENDRON_LEAVES.get(),
                ModBlocks.DEWDROP_RHODODENDRON_LEAVES.get(),
                ModBlocks.CHARMING_RHODODENDRON_LEAVES.get(),
                ModBlocks.GREAT_WHITE_RHODODENDRON_LEAVES.get(),
                ModBlocks.PURPLE_RHODODENDRON_LEAVES.get(),
                ModBlocks.PINK_RHODODENDRON_LEAVES.get(),
                ModBlocks.CHINESE_AZALEA_LEAVES.get()
        };
        for (Block b : leaves) {
            g.createTrivialBlock(b, TexturedModel.LEAVES);
        }
        g.createTintedLeaves(ModBlocks.GREEN_GINKGO_LEAVES.get(), TexturedModel.LEAVES, -12012264);
    }

    private record SaplingSet(Block sapling, Block potted) {
    }

    private void registerSaplings(BlockModelGenerators g) {
        List<SaplingSet> sets = List.of(
                // 梅系
                new SaplingSet(ModBlocks.RED_MEI_SAPLING.get(), ModBlocks.POTTED_RED_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.WHITE_MEI_SAPLING.get(), ModBlocks.POTTED_WHITE_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.PINK_MEI_SAPLING.get(), ModBlocks.POTTED_PINK_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.GOLDEN_MEI_SAPLING.get(), ModBlocks.POTTED_GOLDEN_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.GREEN_CALYX_MEI_SAPLING.get(), ModBlocks.POTTED_GREEN_CALYX_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.DOUBLE_PINK_MEI_SAPLING.get(), ModBlocks.POTTED_DOUBLE_PINK_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.DOUBLE_WHITE_MEI_SAPLING.get(), ModBlocks.POTTED_DOUBLE_WHITE_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.FLAVESCENS_MEI_SAPLING.get(), ModBlocks.POTTED_FLAVESCENS_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.VERSICOLOR_MEI_SAPLING.get(), ModBlocks.POTTED_VERSICOLOR_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.RED_WEEPING_MEI_SAPLING.get(), ModBlocks.POTTED_RED_WEEPING_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.WHITE_WEEPING_MEI_SAPLING.get(), ModBlocks.POTTED_WHITE_WEEPING_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.GREEN_WEEPING_MEI_SAPLING.get(), ModBlocks.POTTED_GREEN_WEEPING_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.PINK_WEEPING_MEI_SAPLING.get(), ModBlocks.POTTED_PINK_WEEPING_MEI_SAPLING.get()),
                new SaplingSet(ModBlocks.VERSICOLOR_WEEPING_MEI_SAPLING.get(), ModBlocks.POTTED_VERSICOLOR_WEEPING_MEI_SAPLING.get()),
                // 海棠
                new SaplingSet(ModBlocks.UPRIGHT_CRABAPPLE_SAPLING.get(), ModBlocks.POTTED_UPRIGHT_CRABAPPLE_SAPLING.get()),
                new SaplingSet(ModBlocks.WHITE_CRABAPPLE_SAPLING.get(), ModBlocks.POTTED_WHITE_CRABAPPLE_SAPLING.get()),
                new SaplingSet(ModBlocks.GOLDEN_CRABAPPLE_SAPLING.get(), ModBlocks.POTTED_GOLDEN_CRABAPPLE_SAPLING.get()),
                new SaplingSet(ModBlocks.WEEPING_CRABAPPLE_SAPLING.get(), ModBlocks.POTTED_WEEPING_CRABAPPLE_SAPLING.get()),
                // 杏
                new SaplingSet(ModBlocks.PINK_APRICOT_SAPLING.get(), ModBlocks.POTTED_PINK_APRICOT_SAPLING.get()),
                new SaplingSet(ModBlocks.WHITE_APRICOT_SAPLING.get(), ModBlocks.POTTED_WHITE_APRICOT_SAPLING.get()),
                new SaplingSet(ModBlocks.CLOUD_APRICOT_SAPLING.get(), ModBlocks.POTTED_CLOUD_APRICOT_SAPLING.get()),
                // 桃
                new SaplingSet(ModBlocks.ORNAMENTAL_PEACH_SAPLING.get(), ModBlocks.POTTED_ORNAMENTAL_PEACH_SAPLING.get()),
                new SaplingSet(ModBlocks.WILD_PEACH_SAPLING.get(), ModBlocks.POTTED_WILD_PEACH_SAPLING.get()),
                new SaplingSet(ModBlocks.WHITE_PEACH_SAPLING.get(), ModBlocks.POTTED_WHITE_PEACH_SAPLING.get()),
                new SaplingSet(ModBlocks.IMMORTAL_PEACH_SAPLING.get(), ModBlocks.POTTED_IMMORTAL_PEACH_SAPLING.get()),
                // 梨 / 台湾樱花
                new SaplingSet(ModBlocks.PEAR_SAPLING.get(), ModBlocks.POTTED_PEAR_SAPLING.get()),
                new SaplingSet(ModBlocks.TAIWAN_CHERRY_SAPLING.get(), ModBlocks.POTTED_TAIWAN_CHERRY_SAPLING.get()),
                // 紫叶李
                new SaplingSet(ModBlocks.FLOWERING_PURPLE_LEAF_PLUM_SAPLING.get(), ModBlocks.POTTED_FLOWERING_PURPLE_LEAF_PLUM_SAPLING.get()),
                new SaplingSet(ModBlocks.PURPLE_LEAF_PLUM_SAPLING.get(), ModBlocks.POTTED_PURPLE_LEAF_PLUM_SAPLING.get()),
                // 桂花
                new SaplingSet(ModBlocks.GOLDEN_OSMANTHUS_SAPLING.get(), ModBlocks.POTTED_GOLDEN_OSMANTHUS_SAPLING.get()),
                new SaplingSet(ModBlocks.ORANGE_OSMANTHUS_SAPLING.get(), ModBlocks.POTTED_ORANGE_OSMANTHUS_SAPLING.get()),
                new SaplingSet(ModBlocks.WHITE_OSMANTHUS_SAPLING.get(), ModBlocks.POTTED_WHITE_OSMANTHUS_SAPLING.get()),
                // 银杏
                new SaplingSet(ModBlocks.GOLDEN_GINKGO_SAPLING.get(), ModBlocks.POTTED_GOLDEN_GINKGO_SAPLING.get()),
                new SaplingSet(ModBlocks.GREEN_GINKGO_SAPLING.get(), ModBlocks.POTTED_GREEN_GINKGO_SAPLING.get()),
                // 梧桐
                new SaplingSet(ModBlocks.YELLOW_CHINESE_PARASOL_SAPLING.get(), ModBlocks.POTTED_YELLOW_CHINESE_PARASOL_SAPLING.get()),
                new SaplingSet(ModBlocks.GREEN_CHINESE_PARASOL_SAPLING.get(), ModBlocks.POTTED_GREEN_CHINESE_PARASOL_SAPLING.get()),
                // 枫香 / 樟
                new SaplingSet(ModBlocks.SWEETGUM_SAPLING.get(), ModBlocks.POTTED_SWEETGUM_SAPLING.get()),
                new SaplingSet(ModBlocks.CAMPHOR_SAPLING.get(), ModBlocks.POTTED_CAMPHOR_SAPLING.get()),
                // 珙桐 / 苦楝 / 胡杨
                new SaplingSet(ModBlocks.DOVE_TREE_SAPLING.get(), ModBlocks.POTTED_DOVE_TREE_SAPLING.get()),
                new SaplingSet(ModBlocks.CHINABERRY_SAPLING.get(), ModBlocks.POTTED_CHINABERRY_SAPLING.get()),
                new SaplingSet(ModBlocks.DESERT_POPLAR_SAPLING.get(), ModBlocks.POTTED_DESERT_POPLAR_SAPLING.get()),
                // 紫薇
                new SaplingSet(ModBlocks.CRAPE_MYRTLE_SAPLING.get(), ModBlocks.POTTED_CRAPE_MYRTLE_SAPLING.get()),
                new SaplingSet(ModBlocks.RED_CRAPE_MYRTLE_SAPLING.get(), ModBlocks.POTTED_RED_CRAPE_MYRTLE_SAPLING.get()),
                new SaplingSet(ModBlocks.PINK_CRAPE_MYRTLE_SAPLING.get(), ModBlocks.POTTED_PINK_CRAPE_MYRTLE_SAPLING.get()),
                new SaplingSet(ModBlocks.WHITE_CRAPE_MYRTLE_SAPLING.get(), ModBlocks.POTTED_WHITE_CRAPE_MYRTLE_SAPLING.get())
        );

        for (SaplingSet s : sets) {
            saplingWithPotted(g, s.sapling(), s.potted());
        }
    }

    private void registerFlowers(BlockModelGenerators g) {

        // ===== A 类：potted 使用自身纹理 block/potted_xxx =====
        flowerOwnPotted(g, ModBlocks.CHRYSANTHEMUM.get(),               ModBlocks.POTTED_CHRYSANTHEMUM.get());
        flowerOwnPotted(g, ModBlocks.XIHU_LIUYUE.get(),                 ModBlocks.POTTED_XIHU_LIUYUE.get());
        flowerOwnPotted(g, ModBlocks.GOLD_BACKED_SCARLET_MUM.get(),     ModBlocks.POTTED_GOLD_BACKED_SCARLET_MUM.get());
        flowerOwnPotted(g, ModBlocks.WHITE_CHRYSANTHEMUM.get(),         ModBlocks.POTTED_WHITE_CHRYSANTHEMUM.get());
        flowerOwnPotted(g, ModBlocks.BLACK_CHRYSANTHEMUM.get(),         ModBlocks.POTTED_BLACK_CHRYSANTHEMUM.get());
        flowerOwnPotted(g, ModBlocks.GREEN_CHRYSANTHEMUM.get(),         ModBlocks.POTTED_GREEN_CHRYSANTHEMUM.get());
        flowerOwnPotted(g, ModBlocks.PURPLE_CHRYSANTHEMUM.get(),        ModBlocks.POTTED_PURPLE_CHRYSANTHEMUM.get());
        flowerOwnPotted(g, ModBlocks.VIOLET_PINK_CHRYSANTHEMUM.get(),   ModBlocks.POTTED_VIOLET_PINK_CHRYSANTHEMUM.get());
        flowerOwnPotted(g, ModBlocks.PINK_CHRYSANTHEMUM.get(),          ModBlocks.POTTED_PINK_CHRYSANTHEMUM.get());
        flowerOwnPotted(g, ModBlocks.LIGHT_PINK_CHRYSANTHEMUM.get(),    ModBlocks.POTTED_LIGHT_PINK_CHRYSANTHEMUM.get());
        flowerOwnPotted(g, ModBlocks.BRANCHY_TAMARISK.get(),            ModBlocks.POTTED_BRANCHY_TAMARISK.get());
        flowerOwnPotted(g, ModBlocks.GOLDEN_BRANCHY_TAMARISK.get(),     ModBlocks.POTTED_GOLDEN_BRANCHY_TAMARISK.get());
        pottedFlower(g, ModBlocks.POTTED_FOUNTAIN_GRASS.get(),          TextureMapping.getBlockTexture(ModBlocks.POTTED_FOUNTAIN_GRASS.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_PURPLE_FOUNTAIN_GRASS.get(),   TextureMapping.getBlockTexture(ModBlocks.POTTED_PURPLE_FOUNTAIN_GRASS.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_PINK_FOUNTAIN_GRASS.get(),     TextureMapping.getBlockTexture(ModBlocks.POTTED_PINK_FOUNTAIN_GRASS.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_WHITE_FOUNTAIN_GRASS.get(),    TextureMapping.getBlockTexture(ModBlocks.POTTED_WHITE_FOUNTAIN_GRASS.get()).sprite());

        // ===== B 类：potted 使用花纹理 block/{flower_name} =====
        // 兰花系列
        flowerInherit(g, ModBlocks.SPRING_CYMBIDIUM.get(),  ModBlocks.POTTED_SPRING_CYMBIDIUM.get());
        flowerInherit(g, ModBlocks.SUMMER_CYMBIDIUM.get(),  ModBlocks.POTTED_SUMMER_CYMBIDIUM.get());
        flowerInherit(g, ModBlocks.AUTUMN_CYMBIDIUM.get(),  ModBlocks.POTTED_AUTUMN_CYMBIDIUM.get());
        flowerInherit(g, ModBlocks.WINTER_CYMBIDIUM.get(),  ModBlocks.POTTED_WINTER_CYMBIDIUM.get());
        // 牡丹全系列
        flowerInherit(g, ModBlocks.PEONY.get(),                 ModBlocks.POTTED_PEONY.get());
        flowerInherit(g, ModBlocks.LIGHT_PINK_PEONY.get(),      ModBlocks.POTTED_LIGHT_PINK_PEONY.get());
        flowerInherit(g, ModBlocks.VIOLET_PINK_PEONY.get(),     ModBlocks.POTTED_VIOLET_PINK_PEONY.get());
        flowerInherit(g, ModBlocks.PINK_PEONY.get(),            ModBlocks.POTTED_PINK_PEONY.get());
        flowerInherit(g, ModBlocks.RED_PEONY.get(),             ModBlocks.POTTED_RED_PEONY.get());
        flowerInherit(g, ModBlocks.LIGHT_RED_PEONY.get(),       ModBlocks.POTTED_LIGHT_RED_PEONY.get());
        flowerInherit(g, ModBlocks.INK_RED_PEONY.get(),         ModBlocks.POTTED_INK_RED_PEONY.get());
        flowerInherit(g, ModBlocks.VERMILION_PEONY.get(),       ModBlocks.POTTED_VERMILION_PEONY.get());
        flowerInherit(g, ModBlocks.PURPLE_PEONY.get(),          ModBlocks.POTTED_PURPLE_PEONY.get());
        flowerInherit(g, ModBlocks.LIGHT_PURPLE_PEONY.get(),    ModBlocks.POTTED_LIGHT_PURPLE_PEONY.get());
        flowerInherit(g, ModBlocks.INK_PURPLE_PEONY.get(),      ModBlocks.POTTED_INK_PURPLE_PEONY.get());
        flowerInherit(g, ModBlocks.VIOLET_PEONY.get(),          ModBlocks.POTTED_VIOLET_PEONY.get());
        flowerInherit(g, ModBlocks.YELLOW_PEONY.get(),          ModBlocks.POTTED_YELLOW_PEONY.get());
        flowerInherit(g, ModBlocks.LIGHT_YELLOW_PEONY.get(),    ModBlocks.POTTED_LIGHT_YELLOW_PEONY.get());
        flowerInherit(g, ModBlocks.OCHRE_YELLOW_PEONY.get(),    ModBlocks.POTTED_OCHRE_YELLOW_PEONY.get());
        flowerInherit(g, ModBlocks.GOLDEN_PEONY.get(),          ModBlocks.POTTED_GOLDEN_PEONY.get());
        flowerInherit(g, ModBlocks.WHITE_PEONY.get(),           ModBlocks.POTTED_WHITE_PEONY.get());
        flowerInherit(g, ModBlocks.INK_PEONY.get(),             ModBlocks.POTTED_INK_PEONY.get());
        flowerInherit(g, ModBlocks.BLUE_PEONY.get(),            ModBlocks.POTTED_BLUE_PEONY.get());
        flowerInherit(g, ModBlocks.GREEN_PEONY.get(),           ModBlocks.POTTED_GREEN_PEONY.get());
        flowerInherit(g, ModBlocks.COLORFUL_PEONY.get(),        ModBlocks.POTTED_COLORFUL_PEONY.get());
        flowerInherit(g, ModBlocks.LIGHT_COLORFUL_PEONY.get(),  ModBlocks.POTTED_LIGHT_COLORFUL_PEONY.get());
        flowerInherit(g, ModBlocks.INK_COLORFUL_PEONY.get(),    ModBlocks.POTTED_INK_COLORFUL_PEONY.get());
        flowerInherit(g, ModBlocks.RED_WHITE_PEONY.get(),       ModBlocks.POTTED_RED_WHITE_PEONY.get());
        flowerInherit(g, ModBlocks.PINK_WHITE_PEONY.get(),      ModBlocks.POTTED_PINK_WHITE_PEONY.get());
        flowerInherit(g, ModBlocks.YELLOW_WHITE_PEONY.get(),    ModBlocks.POTTED_YELLOW_WHITE_PEONY.get());
        flowerInherit(g, ModBlocks.PURPLE_WHITE_PEONY.get(),    ModBlocks.POTTED_PURPLE_WHITE_PEONY.get());
        flowerInherit(g, ModBlocks.WU_HUA_LONG_YU_PEONY.get(),  ModBlocks.POTTED_WU_HUA_LONG_YU_PEONY.get());
        flowerInherit(g, ModBlocks.MAUVE_PEONY.get(),           ModBlocks.POTTED_MAUVE_PEONY.get());
        // 山茶系列
        flowerInherit(g, ModBlocks.CAMELLIA.get(),              ModBlocks.POTTED_CAMELLIA.get());
        flowerInherit(g, ModBlocks.PINK_CAMELLIA.get(),         ModBlocks.POTTED_PINK_CAMELLIA.get());
        flowerInherit(g, ModBlocks.WHITE_CAMELLIA.get(),        ModBlocks.POTTED_WHITE_CAMELLIA.get());
        flowerInherit(g, ModBlocks.VERSICOLOR_CAMELLIA.get(),   ModBlocks.POTTED_VERSICOLOR_CAMELLIA.get());
        // 杜鹃系列
        flowerInherit(g, ModBlocks.RED_AZALEA.get(),                    ModBlocks.POTTED_RED_AZALEA.get());
        flowerInherit(g, ModBlocks.MAYING_RHODODENDRON.get(),           ModBlocks.POTTED_MAYING_RHODODENDRON.get());
        flowerInherit(g, ModBlocks.DEWDROP_RHODODENDRON.get(),          ModBlocks.POTTED_DEWDROP_RHODODENDRON.get());
        flowerInherit(g, ModBlocks.CHARMING_RHODODENDRON.get(),         ModBlocks.POTTED_CHARMING_RHODODENDRON.get());
        flowerInherit(g, ModBlocks.GREAT_WHITE_RHODODENDRON.get(),      ModBlocks.POTTED_GREAT_WHITE_RHODODENDRON.get());
        flowerInherit(g, ModBlocks.PURPLE_RHODODENDRON.get(),           ModBlocks.POTTED_PURPLE_RHODODENDRON.get());
        flowerInherit(g, ModBlocks.PINK_RHODODENDRON.get(),             ModBlocks.POTTED_PINK_RHODODENDRON.get());
        flowerInherit(g, ModBlocks.CHINESE_AZALEA.get(),                ModBlocks.POTTED_CHINESE_AZALEA.get());
        // 水仙 / 兰花
        flowerInherit(g, ModBlocks.CHINESE_NARCISSUS.get(), ModBlocks.POTTED_CHINESE_NARCISSUS.get());
        flowerInherit(g, ModBlocks.GOLDEN_CHINESE_NARCISSUS.get(), ModBlocks.POTTED_GOLDEN_CHINESE_NARCISSUS.get());
        flowerInherit(g, ModBlocks.WHITE_MOTH_ORCHID.get(), ModBlocks.POTTED_WHITE_MOTH_ORCHID.get());
        flowerInherit(g, ModBlocks.PINK_MOTH_ORCHID.get(), ModBlocks.POTTED_PINK_MOTH_ORCHID.get());
        flowerInherit(g, ModBlocks.PURPLE_MOTH_ORCHID.get(), ModBlocks.POTTED_PURPLE_MOTH_ORCHID.get());
        flowerInherit(g, ModBlocks.GOLDEN_MOTH_ORCHID.get(), ModBlocks.POTTED_GOLDEN_MOTH_ORCHID.get());

        flowerInherit(g, ModBlocks.BAMBOO_STICK.get(), ModBlocks.POTTED_BAMBOO_STICK.get());

        flowerInherit(g, ModBlocks.CUT_PEONY.get(), ModBlocks.POTTED_CUT_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_LIGHT_PINK_PEONY.get(), ModBlocks.POTTED_CUT_LIGHT_PINK_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_VIOLET_PINK_PEONY.get(), ModBlocks.POTTED_CUT_VIOLET_PINK_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_RED_PEONY.get(), ModBlocks.POTTED_CUT_RED_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_LIGHT_RED_PEONY.get(), ModBlocks.POTTED_CUT_LIGHT_RED_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_INK_RED_PEONY.get(), ModBlocks.POTTED_CUT_INK_RED_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_PURPLE_PEONY.get(), ModBlocks.POTTED_CUT_PURPLE_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_LIGHT_PURPLE_PEONY.get(), ModBlocks.POTTED_CUT_LIGHT_PURPLE_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_INK_PURPLE_PEONY.get(), ModBlocks.POTTED_CUT_INK_PURPLE_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_YELLOW_PEONY.get(), ModBlocks.POTTED_CUT_YELLOW_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_LIGHT_YELLOW_PEONY.get(), ModBlocks.POTTED_CUT_LIGHT_YELLOW_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_OCHRE_YELLOW_PEONY.get(), ModBlocks.POTTED_CUT_OCHRE_YELLOW_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_WHITE_PEONY.get(), ModBlocks.POTTED_CUT_WHITE_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_INK_PEONY.get(), ModBlocks.POTTED_CUT_INK_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_BLUE_PEONY.get(), ModBlocks.POTTED_CUT_BLUE_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_GREEN_PEONY.get(), ModBlocks.POTTED_CUT_GREEN_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_WU_HUA_LONG_YU_PEONY.get(), ModBlocks.POTTED_CUT_WU_HUA_LONG_YU_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_MAUVE_PEONY.get(), ModBlocks.POTTED_CUT_MAUVE_PEONY.get());
        flowerInherit(g, ModBlocks.CUT_CHINESE_ROSE.get(), ModBlocks.POTTED_CUT_CHINESE_ROSE.get());
        flowerInherit(g, ModBlocks.CUT_PINK_ROSE.get(), ModBlocks.POTTED_CUT_PINK_ROSE.get());
        flowerInherit(g, ModBlocks.CUT_YELLOW_ROSE.get(), ModBlocks.POTTED_CUT_YELLOW_ROSE.get());
        flowerInherit(g, ModBlocks.CUT_WHITE_ROSE.get(), ModBlocks.POTTED_CUT_WHITE_ROSE.get());
        flowerInherit(g, ModBlocks.CUT_PURPLE_ROSE.get(), ModBlocks.POTTED_CUT_PURPLE_ROSE.get());
        flowerInherit(g, ModBlocks.CUT_BAOHUA_CHINESE_ROSE.get(), ModBlocks.POTTED_CUT_BAOHUA_CHINESE_ROSE.get());
        flowerInherit(g, ModBlocks.CUT_WINTERSWEET.get(), ModBlocks.POTTED_CUT_WINTERSWEET.get());
        flowerInherit(g, ModBlocks.CUT_COTTON_ROSE.get(), ModBlocks.POTTED_CUT_COTTON_ROSE.get());

        // ===== C 类：无 potted =====
        g.createCrossBlockWithDefaultItem(ModBlocks.MUXUE_GRASS.get(), BlockModelGenerators.PlantType.NOT_TINTED);
    }

    private void registerTallFlowers(BlockModelGenerators g) {
        // 牡丹（双层）
        tallCrossBlock(g, ModBlocks.YAO_HUANG_PEONY.get());
        tallCrossBlock(g, ModBlocks.WEI_ZI_PEONY.get());
        tallCrossBlock(g, ModBlocks.ZHAO_PINK_PEONY.get());
        tallCrossBlock(g, ModBlocks.DOU_GREEN_PEONY.get());
        tallCrossBlock(g, ModBlocks.LUOYANG_RED_PEONY.get());
        tallCrossBlock(g, ModBlocks.TWO_QIAO_PEONY.get());
        tallCrossBlock(g, ModBlocks.VERSICOLOR_PEONY.get());

        // 山茶（高杆）
        tallCrossBlock(g, ModBlocks.TALL_CAMELLIA.get());
        tallCrossBlock(g, ModBlocks.TALL_WHITE_CAMELLIA.get());
        tallCrossBlock(g, ModBlocks.TALL_PINK_CAMELLIA.get());
        tallCrossBlock(g, ModBlocks.TALL_VERSICOLOR_CAMELLIA.get());

        // 木槿 / 紫薇 / 蜀葵
        tallCrossBlock(g, ModBlocks.COTTON_ROSE.get());
        tallCrossBlock(g, ModBlocks.CRAPE_MYRTLE.get());
        tallCrossBlock(g, ModBlocks.RED_CRAPE_MYRTLE.get());
        tallCrossBlock(g, ModBlocks.PINK_CRAPE_MYRTLE.get());
        tallCrossBlock(g, ModBlocks.WHITE_CRAPE_MYRTLE.get());
        tallCrossBlock(g, ModBlocks.HOLLYHOCK.get());
        tallCrossBlock(g, ModBlocks.PINK_HOLLYHOCK.get());
        tallCrossBlock(g, ModBlocks.ORANGE_HOLLYHOCK.get());
        tallCrossBlock(g, ModBlocks.WHITE_HOLLYHOCK.get());
        tallCrossBlock(g, ModBlocks.TALL_MUXUE_GRASS.get());

        // 腊梅（双层 + 独立 potted 纹理）
        tallCrossWithOwnPotted(g, ModBlocks.WINTERSWEET.get(), ModBlocks.POTTED_WINTERSWEET.get());

        registerChineseRosePotted(g);
    }

    private void registerChineseRosePotted(BlockModelGenerators g) {
        pottedFlower(g, ModBlocks.POTTED_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_PINK_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_PINK_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_YELLOW_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_YELLOW_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_WHITE_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_WHITE_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_PURPLE_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_PURPLE_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_RED_PINK_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_RED_PINK_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_RED_YELLOW_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_RED_YELLOW_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_RED_WHITE_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_RED_WHITE_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_PINK_WHITE_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_PINK_WHITE_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_YELLOW_WHITE_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_YELLOW_WHITE_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_PURPLE_WHITE_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_PURPLE_WHITE_CHINESE_ROSE.get()).sprite());
        pottedFlower(g, ModBlocks.POTTED_BAOHUA_CHINESE_ROSE.get(), TextureMapping.getBlockTexture(ModBlocks.POTTED_BAOHUA_CHINESE_ROSE.get()).sprite());
    }

    private void registerWeepingMei(BlockModelGenerators g) {

        // 单格花
        g.createCrossBlockWithDefaultItem(ModBlocks.RED_WEEPING_MEI.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        g.createCrossBlockWithDefaultItem(ModBlocks.WHITE_WEEPING_MEI.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        g.createCrossBlockWithDefaultItem(ModBlocks.GREEN_WEEPING_MEI.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        g.createCrossBlockWithDefaultItem(ModBlocks.PINK_WEEPING_MEI.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        g.createCrossBlockWithDefaultItem(ModBlocks.VERSICOLOR_WEEPING_MEI.get(), BlockModelGenerators.PlantType.NOT_TINTED);

        // 垂枝海棠
        g.createCrossBlockWithDefaultItem(ModBlocks.WEEPING_CRABAPPLE.get(), BlockModelGenerators.PlantType.NOT_TINTED);

        // 垂枝梅 PLANT 方块（自定义 TOP 属性，两种模型）
        weepingMeiPlantBlock(g, ModBlocks.RED_WEEPING_MEI_PLANT.get());
        weepingMeiPlantBlock(g, ModBlocks.WHITE_WEEPING_MEI_PLANT.get());
        weepingMeiPlantBlock(g, ModBlocks.GREEN_WEEPING_MEI_PLANT.get());
        weepingMeiPlantBlock(g, ModBlocks.PINK_WEEPING_MEI_PLANT.get());
        weepingMeiPlantBlock(g, ModBlocks.VERSICOLOR_WEEPING_MEI_PLANT.get());
    }

    private void registerWisteria(BlockModelGenerators g) {

        wisteriaBlock(g, ModBlocks.CHINESE_WISTERIA.get());
        wisteriaBlock(g, ModBlocks.WHITE_CHINESE_WISTERIA.get());
        wisteriaBlock(g, ModBlocks.BLUE_CHINESE_WISTERIA.get());
        wisteriaBlock(g, ModBlocks.RED_CHINESE_WISTERIA.get());
        wisteriaBlock(g, ModBlocks.NANJING_WISTERIA.get());

        wisteriaPlantBlock(g, ModBlocks.CHINESE_WISTERIA_PLANT.get());
        wisteriaPlantBlock(g, ModBlocks.WHITE_CHINESE_WISTERIA_PLANT.get());
        wisteriaPlantBlock(g, ModBlocks.BLUE_CHINESE_WISTERIA_PLANT.get());
        wisteriaPlantBlock(g, ModBlocks.RED_CHINESE_WISTERIA_PLANT.get());
        wisteriaPlantBlock(g, ModBlocks.NANJING_WISTERIA_PLANT.get());
    }

    private void registerFruits(BlockModelGenerators g) {
        crabapple(g, ModBlocks.CRABAPPLE.get(), "crabapple_age_1");
        crabapple(g, ModBlocks.GOLDEN_CRABAPPLE.get(), "golden_crabapple_age_1");
        fruit(g, ModBlocks.CLOUD_APRICOT.get(), "peach", PEACH, "cloud_apricot_age_1");
        fruit(g, ModBlocks.IMMORTAL_PEACH.get(), "peach", PEACH, "immortal_peach_age_1");
        fruit(g, ModBlocks.MEI.get(), "mei_fruit", MEI, "golden_mei_age_1");
        fruit(g, ModBlocks.GOLDEN_MEI.get(), "mei_fruit", MEI, "golden_mei_age_1");
    }

    private void registerFruitPlates(BlockModelGenerators g) {
        crabapplePlate(g, ModBlocks.CRABAPPLE_PLATE.get(), "crabapple_age_1");
        crabapplePlate(g, ModBlocks.GOLDEN_CRABAPPLE_PLATE.get(), "golden_crabapple_age_1");
        fruitPlate(g, ModBlocks.CLOUD_APRICOT_PLATE.get(), "peach_plate", PEACH, "cloud_apricot_age_1");
        fruitPlate(g, ModBlocks.IMMORTAL_PEACH_PLATE.get(), "peach_plate", PEACH, "immortal_peach_age_1");
        fruitPlate(g, ModBlocks.MEI_PLATE.get(), "mei_fruit_plate", MEI, "mei_age_1");
        fruitPlate(g, ModBlocks.GOLDEN_MEI_PLATE.get(), "mei_fruit_plate", MEI, "golden_mei_age_1");
    }

    private void registerLotus(BlockModelGenerators g) {
        lotus(g, ModBlocks.LOTUS.get());
        lotus(g, ModBlocks.WHITE_LOTUS.get());
        lotus(g, ModBlocks.RED_LOTUS.get());
        lotus(g, ModBlocks.BLACK_LOTUS.get());
        lotus(g, ModBlocks.GREEN_LOTUS.get());
    }

    private void registerBamboo(BlockModelGenerators g, ItemModelGenerators itemModels) {
        bamboo(g, itemModels, ModBlocks.MOTTLED_BAMBOO.get(), "mottled_bamboo",
                ModBlocks.MOTTLED_BAMBOO_SAPLING.get(), ModBlocks.POTTED_MOTTLED_BAMBOO.get());
        bamboo(g, itemModels, ModBlocks.BLACK_BAMBOO.get(), "black_bamboo",
                ModBlocks.BLACK_BAMBOO_SAPLING.get(), ModBlocks.POTTED_BLACK_BAMBOO.get());
    }

    private void registerLeafPiles(BlockModelGenerators g) {
        leafPile(g, ModBlocks.CHINESE_PARASOL_LEAF_0.get());
        leafPile(g, ModBlocks.CHINESE_PARASOL_LEAF_1.get());
    }

    private void registerXiangNang(BlockModelGenerators g) {
        xiangNang(g, ModBlocks.MEI_XIANGNANG.get());
        xiangNang(g, ModBlocks.OSMANTHUS_XIANGNANG.get());
        xiangNang(g, ModBlocks.CYMBIDIUM_XIANGNANG.get());
        xiangNang(g, ModBlocks.WINTERSWEET_XIANGNANG.get());
        xiangNang(g, ModBlocks.LILAC_XIANGNANG.get());
        xiangNang(g, ModBlocks.CHINESE_ROSE_XIANGNANG.get());
        xiangNang(g, ModBlocks.RUGOSA_ROSE_XIANGNANG.get());
        xiangNang(g, ModBlocks.APRICOT_XIANGNANG.get());
        xiangNang(g, ModBlocks.PEACH_XIANGNANG.get());
        xiangNang(g, ModBlocks.PEAR_XIANGNANG.get());
        xiangNang(g, ModBlocks.LOTUS_XIANGNANG.get());
    }

    private void registerMiscBlocks(BlockModelGenerators g) {
        g.createColoredBlockWithRandomRotations(TexturedModel.CUBE, ModBlocks.GOLD_SAND.get());

        g.createTrivialCube(ModBlocks.ZIYING_BEADLIGHT.get());
        g.createTrivialCube(ModBlocks.SUYU_BEADLIGHT.get());
    }

    private void registerHandwrittenBlockItems(BlockModelGenerators g) {
        tallFlowerItemModel(g, ModBlocks.CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.PINK_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.YELLOW_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.WHITE_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.PURPLE_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.RED_PINK_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.RED_YELLOW_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.RED_WHITE_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.PINK_WHITE_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.YELLOW_WHITE_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.PURPLE_WHITE_CHINESE_ROSE.get());
        tallFlowerItemModel(g, ModBlocks.BAOHUA_CHINESE_ROSE.get());
        blockTextureFlatItem(g, ModBlocks.FOUNTAIN_GRASS.get());
        blockTextureFlatItem(g, ModBlocks.PINK_FOUNTAIN_GRASS.get());
        blockTextureFlatItem(g, ModBlocks.PURPLE_FOUNTAIN_GRASS.get());
        blockTextureFlatItem(g, ModBlocks.WHITE_FOUNTAIN_GRASS.get());
        g.registerSimpleItemModel(ModBlocks.PEACH_PINK_PETALS.get(), g.createFlatItemModel(ModBlocks.PEACH_PINK_PETALS.get().asItem()));
        g.registerSimpleItemModel(ModBlocks.FRAGRANT_SNOW_PETALS.get(), g.createFlatItemModel(ModBlocks.FRAGRANT_SNOW_PETALS.get().asItem()));
        g.registerSimpleItemModel(ModBlocks.SPRING_PETALS.get(), g.createFlatItemModel(ModBlocks.SPRING_PETALS.get().asItem()));
        g.registerSimpleItemModel(ModBlocks.WOOD_SORREL.get(), g.createFlatItemModel(ModBlocks.WOOD_SORREL.get().asItem()));
        g.registerSimpleItemModel(ModBlocks.PINK_WOOD_SORREL.get(), g.createFlatItemModel(ModBlocks.PINK_WOOD_SORREL.get().asItem()));
        g.registerSimpleItemModel(ModBlocks.WHITE_WOOD_SORREL.get(), g.createFlatItemModel(ModBlocks.WHITE_WOOD_SORREL.get().asItem()));
        g.registerSimpleItemModel(ModBlocks.ORANGE_WOOD_SORREL.get(), g.createFlatItemModel(ModBlocks.ORANGE_WOOD_SORREL.get().asItem()));

        g.registerSimpleItemModel(ModBlocks.QUNFANG_SCROLL.get(), g.createFlatItemModel(ModBlocks.QUNFANG_SCROLL.get().asItem()));
        g.registerSimpleItemModel(ModBlocks.MUXUE_GRASS_BLOCK.get(), Identifier.parse(OrnPlants.MODID + ":block/muxue_grass_block"));
    }

    private void registerItems(ItemModelGenerators itemModels) {
        // 莲花相关
        itemModels.generateFlatItem(ModItems.LOTUS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WHITE_LOTUS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RED_LOTUS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BLACK_LOTUS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GREEN_LOTUS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LOTUS_LEAF.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LOTUS_ROOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LOTUS_SEED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LOTUS_SEED_POD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LOTUS_ROOT_SOUP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LOTUS_SEED_SOUP.get(), ModelTemplates.FLAT_ITEM);

        // 水果 / 食物
        itemModels.generateFlatItem(ModItems.ENCHANTED_GOLDEN_CRABAPPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MUXUE_GRASS_BALE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MUXUE_SOUP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PEELED_BAMBOO_SHOOTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BAMBOO_SHOOTS_SOUP.get(), ModelTemplates.FLAT_ITEM);

        // 花瓣 / 叶子（独立物品）
        itemModels.generateFlatItem(ModItems.ORNAMENTAL_PEACH_PETALS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WILD_PEACH_PETALS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SWEETGUM_LEAF_0.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SWEETGUM_LEAF_1.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GINKGO_LEAF.get(), ModelTemplates.FLAT_ITEM);

        // 香囊物品（如果注册在 ModItems 里作为独立 Item）
        itemModels.generateFlatItem(ModItems.MEI_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.OSMANTHUS_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CYMBIDIUM_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WINTERSWEET_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LILAC_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHINESE_ROSE_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUGOSA_ROSE_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.APRICOT_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PEACH_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PEAR_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LOTUS_XIANGNANG.get(), ModelTemplates.FLAT_ITEM);

        // 珠子 / 刷怪蛋
        itemModels.generateFlatItem(ModItems.ZIYING_BEAD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SUYU_BEAD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ZIYU_YUANYANG_BEAD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ZIYING_FOX_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SUYU_FOX_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BAIHUA_CAT_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);

        // 工具（handheld）
        DeferredItem<Item>[] handhelds = new DeferredItem[]{
                ModItems.PEACH_WOODEN_SWORD, ModItems.CAMPHOR_WOODEN_SWORD, ModItems.CHINESE_PARASOL_WOODEN_SWORD,
                ModItems.ZIYING_SWORD, ModItems.SUYU_SWORD, ModItems.ZIYU_YUANYANG_SWORD,
                ModItems.ZIYING_AXE, ModItems.SUYU_AXE, ModItems.ZIYU_YUANYANG_AXE,
                ModItems.ZIYING_PICKAXE, ModItems.SUYU_PICKAXE, ModItems.ZIYU_YUANYANG_PICKAXE,
                ModItems.ZIYING_HOE, ModItems.SUYU_HOE, ModItems.ZIYU_YUANYANG_HOE,
                ModItems.ZIYING_SHOVEL, ModItems.SUYU_SHOVEL, ModItems.ZIYU_YUANYANG_SHOVEL,
                ModItems.ZHUIYUE_SWORD, ModItems.CAIYUN_SWORD, ModItems.BAIHUA_SWORD
        };
        for (DeferredItem<Item> d : handhelds) {
            itemModels.generateFlatItem(d.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        }

        DeferredItem<Item>[] boats = new DeferredItem[]{
                ModItems.RED_MEI_BOAT, ModItems.RED_MEI_CHEST_BOAT,
                ModItems.WHITE_MEI_BOAT, ModItems.WHITE_MEI_CHEST_BOAT,
                ModItems.GREEN_CALYX_MEI_BOAT, ModItems.GREEN_CALYX_MEI_CHEST_BOAT,
                ModItems.DOUBLE_PINK_MEI_BOAT, ModItems.DOUBLE_PINK_MEI_CHEST_BOAT,
                ModItems.CRABAPPLE_BOAT, ModItems.CRABAPPLE_CHEST_BOAT,
                ModItems.APRICOT_BOAT, ModItems.APRICOT_CHEST_BOAT,
                ModItems.PEACH_BOAT, ModItems.PEACH_CHEST_BOAT,
                ModItems.PEAR_BOAT, ModItems.PEAR_CHEST_BOAT,
                ModItems.PURPLE_LEAF_PLUM_BOAT, ModItems.PURPLE_LEAF_PLUM_CHEST_BOAT,
                ModItems.OSMANTHUS_BOAT, ModItems.OSMANTHUS_CHEST_BOAT,
                ModItems.GINKGO_BOAT, ModItems.GINKGO_CHEST_BOAT,
                ModItems.CHINESE_PARASOL_BOAT, ModItems.CHINESE_PARASOL_CHEST_BOAT,
                ModItems.SWEETGUM_BOAT, ModItems.SWEETGUM_CHEST_BOAT,
                ModItems.CAMPHOR_BOAT, ModItems.CAMPHOR_CHEST_BOAT,
                ModItems.DOVE_TREE_BOAT, ModItems.DOVE_TREE_CHEST_BOAT,
                ModItems.CHINABERRY_BOAT, ModItems.CHINABERRY_CHEST_BOAT,
                ModItems.DESERT_POPLAR_BOAT, ModItems.DESERT_POPLAR_CHEST_BOAT,
                ModItems.CRAPE_MYRTLE_BOAT, ModItems.CRAPE_MYRTLE_CHEST_BOAT
        };
        for (DeferredItem<Item> boat : boats) {
            itemModels.generateFlatItem(boat.get(), ModelTemplates.FLAT_ITEM);
        }
    }

    private static void generateWoodSet(BlockModelGenerators g, WoodSet ws) {
        g.woodProvider(ws.log()).log(ws.log()).wood(ws.wood());
        if (ws.strippedLog() != null) {
            if (ws.strippedWood() != null) {
                g.woodProvider(ws.strippedLog()).log(ws.strippedLog()).wood(ws.strippedWood());
            }
        }
        g.family(ws.planks())
                .stairs(ws.stairs())
                .slab(ws.slab())
                .button(ws.button())
                .pressurePlate(ws.pressurePlate())
                .fence(ws.fence())
                .fenceGate(ws.fenceGate())
                .door(ws.door())
                .trapdoor(ws.trapdoor());

        g.createParticleOnlyBlock(ws.sign(), ws.planks());
        g.createParticleOnlyBlock(ws.wallSign(), ws.planks());

        Block particle = ws.strippedLog() != null ? ws.strippedLog() : ws.log();
        g.createParticleOnlyBlock(ws.hangingSign(), particle);
        g.createParticleOnlyBlock(ws.wallHangingSign(), particle);
        g.createShelf(ws.shelves(), particle);

        Identifier signItemModel = g.createFlatItemModel(ws.sign().asItem());
        g.registerSimpleItemModel(ws.sign().asItem(), signItemModel);

        Identifier hangingSignItemModel = g.createFlatItemModel(ws.hangingSign().asItem());
        g.registerSimpleItemModel(ws.hangingSign().asItem(), hangingSignItemModel);
    }

    private static void saplingWithPotted(BlockModelGenerators g, Block sapling, Block potted) {
        g.createCrossBlockWithDefaultItem(sapling, BlockModelGenerators.PlantType.NOT_TINTED);

        TextureMapping potMapping = new TextureMapping()
                .put(TextureSlot.PLANT, TextureMapping.getBlockTexture(sapling));
        Identifier potModel = ModelTemplates.FLOWER_POT_CROSS.create(potted, potMapping, g.modelOutput);
        g.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(potted, BlockModelGenerators.plainVariant(potModel)));
    }

    private static void flowerOwnPotted(BlockModelGenerators g, Block flower, Block potted) {
        g.createCrossBlockWithDefaultItem(flower, BlockModelGenerators.PlantType.NOT_TINTED);
        pottedFlower(g, potted, TextureMapping.getBlockTexture(potted).sprite());
    }

    private static void flowerInherit(BlockModelGenerators g, Block flower, Block potted) {
        g.createPlantWithDefaultItem(flower, potted, BlockModelGenerators.PlantType.NOT_TINTED);
    }

    private static void pottedFlower(BlockModelGenerators g, Block potted, Identifier plantTexture) {
        TextureMapping mapping = new TextureMapping().put(TextureSlot.PLANT, new Material(plantTexture));
        Identifier model = ModelTemplates.FLOWER_POT_CROSS.create(potted, mapping, g.modelOutput);
        g.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(potted, BlockModelGenerators.plainVariant(model)));
    }

    private static void tallCrossBlock(BlockModelGenerators g, Block block) {
        Identifier bottom = ModelTemplates.CROSS.createWithSuffix(block, "_bottom",
                TextureMapping.cross(TextureMapping.getBlockTexture(block, "_bottom")), g.modelOutput);
        Identifier top = ModelTemplates.CROSS.createWithSuffix(block, "_top",
                TextureMapping.cross(TextureMapping.getBlockTexture(block, "_top")), g.modelOutput);

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(BlockStateProperties.DOUBLE_BLOCK_HALF)
                        .select(DoubleBlockHalf.LOWER, BlockModelGenerators.plainVariant(bottom))
                        .select(DoubleBlockHalf.UPPER, BlockModelGenerators.plainVariant(top))));

        Identifier itemModel = g.createFlatItemModelWithBlockTexture(block.asItem(), block, "_top");
        g.registerSimpleItemModel(block.asItem(), itemModel);
    }

    private static void tallCrossWithOwnPotted(BlockModelGenerators g, Block tall, Block potted) {
        tallCrossBlock(g, tall);
        pottedFlower(g, potted, TextureMapping.getBlockTexture(potted).sprite());
    }

    private static void tallFlowerItemModel(BlockModelGenerators g, Block block) {
        Identifier itemModel = g.createFlatItemModelWithBlockTexture(block.asItem(), block, "_top");
        g.registerSimpleItemModel(block.asItem(), itemModel);
    }

    private static void blockTextureFlatItem(BlockModelGenerators g, Block... blocks) {
        for (Block block : blocks) {
            g.registerSimpleItemModel(block.asItem(), g.createFlatItemModelWithBlockTexture(block.asItem(), block));
        }
    }

    private static void weepingMeiPlantBlock(BlockModelGenerators g, Block plant) {
        Identifier normal = ModelTemplates.CROSS.create(plant,
                TextureMapping.cross(TextureMapping.getBlockTexture(plant)), g.modelOutput);
        Identifier top = ModelTemplates.CROSS.createWithSuffix(plant, "_top",
                TextureMapping.cross(TextureMapping.getBlockTexture(plant, "_2")), g.modelOutput);

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(plant)
                .with(PropertyDispatch.initial(WeepingMeiPlantBlock.TOP)
                        .select(false, BlockModelGenerators.plainVariant(normal))
                        .select(true, BlockModelGenerators.plainVariant(top))));
    }

    private static void wisteriaBlock(BlockModelGenerators g, Block block) {
        Identifier normal = ModelTemplates.CROP.create(block,
                TextureMapping.crop(TextureMapping.getBlockTexture(block)), g.modelOutput);
        Identifier top = ModelTemplates.CROP.createWithSuffix(block, "_top",
                TextureMapping.crop(TextureMapping.getBlockTexture(block, "_2")), g.modelOutput);

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(WisteriaBlock.TOP)
                        .select(false, BlockModelGenerators.plainVariant(normal))
                        .select(true, BlockModelGenerators.plainVariant(top))));
        Identifier itemModel = g.createFlatItemModelWithBlockTexture(block.asItem(), block);
        g.registerSimpleItemModel(block.asItem(), itemModel);
    }

    private static void wisteriaPlantBlock(BlockModelGenerators g, Block block) {
        Identifier normal = ModelTemplates.CROP.create(block,
                TextureMapping.crop(TextureMapping.getBlockTexture(block)), g.modelOutput);
        Identifier top = ModelTemplates.CROP.createWithSuffix(block, "_top",
                TextureMapping.crop(TextureMapping.getBlockTexture(block, "_2")), g.modelOutput);

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(WisteriaPlantBlock.TOP)
                        .select(false, BlockModelGenerators.plainVariant(normal))
                        .select(true, BlockModelGenerators.plainVariant(top))));
    }

    private static Material tex(String path) {
        return new Material(Identifier.parse(path));
    }

    private static void facingHangingFruitBlock(BlockModelGenerators g, Block block, String texture) {
        ModelTemplate hangingCrabapple = new ModelTemplate(
                Optional.of(Identifier.parse(OrnPlants.MODID + ":block/crabapple_hanging")),
                Optional.empty(),
                CRABAPPLE);

        Identifier age0 = ModelTemplates.CROSS.createWithSuffix(block, "_age_0",
                TextureMapping.cross(tex(OrnPlants.MODID + ":block/" + texture + "_age_0")), g.modelOutput);
        Identifier age0White = ModelTemplates.CROSS.createWithSuffix(block, "_age_0_white",
                TextureMapping.cross(tex(OrnPlants.MODID + ":block/" + texture + "_age_0_white")), g.modelOutput);

        Identifier age1 = hangingCrabapple.createWithSuffix(block, "_age_1",
                new TextureMapping().put(CRABAPPLE, tex(OrnPlants.MODID + ":block/" + texture + "_age_1")),
                g.modelOutput);

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(HangingPeachBlock.AGE, HangingCrabappleBlock.WHITE)
                        .generate(( age, white) -> {
                            if (age == 0) return BlockModelGenerators.plainVariant(white ? age0White : age0);
                            return BlockModelGenerators.plainVariant(age1);
                        }))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    private static void hangingFruitBlock(BlockModelGenerators g, Block block, String parentModel, TextureSlot slot, String texture) {
        ModelTemplate hangingTpl = new ModelTemplate(
                Optional.of(Identifier.parse(OrnPlants.MODID + ":block/" + parentModel + "_hanging")),
                Optional.empty(),
                slot);

        Identifier age0 = ModelTemplates.CROSS.createWithSuffix(block, "_age_0",
                TextureMapping.cross(tex(OrnPlants.MODID + ":block/" + texture + "_age_0")), g.modelOutput);
        Identifier age1 = hangingTpl.createWithSuffix(block, "_age_1",
                new TextureMapping().put(slot, tex(OrnPlants.MODID + ":block/" + texture + "_age_1")),
                g.modelOutput);

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial( HangingPeachBlock.AGE)
                        .generate((age) -> BlockModelGenerators.plainVariant(age == 0 ? age0 : age1))));
    }

    private static void crabapple(BlockModelGenerators g, Block block, String texture) {
        Identifier[] models = new Identifier[4];
        for (int c = 1; c <= 3; c++) {
            String parent = "crabapple_" + c;
            models[c] = plateTemplate(parent, CRABAPPLE).createWithSuffix(block, "_counts" + c,
                    new TextureMapping()
                            .put(CRABAPPLE, tex(OrnPlants.MODID + ":block/" + texture)),
                    g.modelOutput);
        }

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(CrabappleBlock.COUNTS)
                        .generate((counts) -> BlockModelGenerators.plainVariant(models[counts])))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        g.registerSimpleFlatItemModel(block.asItem());
    }

    private static void fruit(BlockModelGenerators g, Block block, String parentModel, TextureSlot slot, String texture) {
        Identifier[] models = new Identifier[5];
        for (int c = 1; c <= 4; c++) {
            String parent = parentModel + "_" + c;
            models[c] = plateTemplate(parent, slot).createWithSuffix(block, "_counts" + c,
                    new TextureMapping()
                            .put(slot, tex(OrnPlants.MODID + ":block/" + texture)),
                    g.modelOutput);
        }

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(PeachBlock.COUNTS)
                        .generate(counts -> BlockModelGenerators.plainVariant(models[counts])))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        g.registerSimpleFlatItemModel(block.asItem());
    }

    private static void crabapplePlate(BlockModelGenerators g, Block block, String texture) {
        Identifier empty = plateTemplate("plate", PLATE).createWithSuffix(block, "_counts0",
                new TextureMapping().put(PLATE, tex(OrnPlants.MODID + ":block/plate")), g.modelOutput);

        Identifier[] models = new Identifier[4];
        for (int c = 1; c <= 3; c++) {
            String parent = c == 3 ? "crabapple_plate" : "crabapple_plate_" + c;
            models[c] = plateTemplate(parent, CRABAPPLE, PLATE).createWithSuffix(block, "_counts" + c,
                    new TextureMapping()
                            .put(CRABAPPLE, tex(OrnPlants.MODID + ":block/" + texture))
                            .put(PLATE, tex(OrnPlants.MODID + ":block/plate")),
                    g.modelOutput);
        }

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(CrabapplePlateBlock.COUNTS)
                        .generate((counts) -> BlockModelGenerators.plainVariant(counts == 0 ? empty : models[counts])))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        g.registerSimpleFlatItemModel(block.asItem());
    }

    private static void fruitPlate(BlockModelGenerators g, Block block, String parentModel, TextureSlot slot, String texture) {
        Identifier empty = plateTemplate("plate", PLATE).createWithSuffix(block, "_counts0",
                new TextureMapping().put(PLATE, tex(OrnPlants.MODID + ":block/plate")), g.modelOutput);

        Identifier[] models = new Identifier[5];
        for (int c = 1; c <= 4; c++) {
            String parent = c == 4 ? parentModel : parentModel + "_" + c;
            models[c] = plateTemplate(parent, slot, PLATE).createWithSuffix(block, "_counts" + c,
                    new TextureMapping()
                            .put(slot, tex(OrnPlants.MODID + ":block/" + texture))
                            .put(PLATE, tex(OrnPlants.MODID + ":block/plate")),
                    g.modelOutput);
        }

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(PeachPlateBlock.COUNTS)
                        .generate(counts -> BlockModelGenerators.plainVariant(counts == 0 ? empty : models[counts])))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        g.registerSimpleFlatItemModel(block.asItem());
    }

    private static ModelTemplate plateTemplate(String parent, TextureSlot... slots) {
        return new ModelTemplate(
                Optional.of(Identifier.parse(OrnPlants.MODID + ":block/" + parent)),
                Optional.empty(),
                slots);
    }

    private static void lotus(BlockModelGenerators g, Block block) {
        String base = BuiltInRegistries.BLOCK.getKey(block).getPath();
        Identifier bottom = Identifier.parse(OrnPlants.MODID + ":block/lotus_stem");

        Identifier[] tops = new Identifier[4];
        for (int age = 0; age <= 3; age++) {
            String stemTex = (age <= 1) ? base + "_stem_age_" + age : "lotus_stem_age_" + age;
            String petalTex = (age <= 1) ? "lotus_petal_none" : base + "_petal";
            String petalSmallTex;
            if (age == 0) petalSmallTex = "lotus_petal_none";
            else if (age == 1) petalSmallTex = base + "_petal";
            else petalSmallTex = base + "_petal_small";

            tops[age] = LOTUS_TOP_TEMPLATE.createWithSuffix(block, "_top_age" + age,
                    new TextureMapping()
                            .put(PETAL, tex(OrnPlants.MODID + ":block/" + petalTex))
                            .put(PETAL_SMALL, tex(OrnPlants.MODID + ":block/" + petalSmallTex))
                            .put(TextureSlot.STEM, tex(OrnPlants.MODID + ":block/" + stemTex)),
                    g.modelOutput);
        }

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(BlockStateProperties.DOUBLE_BLOCK_HALF, LotusBlock.AGE)
                        .generate((half, age) -> BlockModelGenerators.plainVariant(
                                half == DoubleBlockHalf.LOWER ? bottom : tops[age]))));
    }

    private static void bamboo(BlockModelGenerators g, ItemModelGenerators itemModels, Block bamboo, String base, Block sapling, Block potted) {
        // 竹竿 4 型号 × 2 age
        for (int i = 1; i <= 4; i++) {
            for (int age = 0; age <= 1; age++) {
                ModelTemplate stalk = new ModelTemplate(
                        Optional.of(Identifier.parse("minecraft:block/bamboo" + i + "_age" + age)),
                        Optional.empty(),
                        TextureSlot.ALL);
                stalk.createWithSuffix(bamboo, i + "_age" + age,
                        new TextureMapping().put(TextureSlot.ALL, tex(OrnPlants.MODID + ":block/" + base + "_stalk")),
                        g.modelOutput);
            }
        }
        // 叶子
        ModelTemplate smallLeaves = new ModelTemplate(
                Optional.of(Identifier.parse("minecraft:block/bamboo_small_leaves")),
                Optional.empty(), TextureSlot.TEXTURE, TextureSlot.PARTICLE);
        smallLeaves.createWithSuffix(bamboo, "_small_leaves",
                new TextureMapping()
                        .put(TextureSlot.TEXTURE, tex(OrnPlants.MODID + ":block/" + base + "_small_leaves"))
                        .put(TextureSlot.PARTICLE, tex(OrnPlants.MODID + ":block/" + base + "_small_leaves")),
                g.modelOutput);

        ModelTemplate largeLeaves = new ModelTemplate(
                Optional.of(Identifier.parse("minecraft:block/bamboo_large_leaves")),
                Optional.empty(), TextureSlot.TEXTURE, TextureSlot.PARTICLE);
        largeLeaves.createWithSuffix(bamboo, "_large_leaves",
                new TextureMapping()
                        .put(TextureSlot.TEXTURE, tex(OrnPlants.MODID + ":block/" + base + "_large_leaves"))
                        .put(TextureSlot.PARTICLE, tex(OrnPlants.MODID + ":block/" + base + "_large_leaves")),
                g.modelOutput);

        // item model
        itemModels.generateFlatItem(bamboo.asItem(), ModelTemplates.FLAT_ITEM);

        // 树苗（tinted cross）
        Identifier[] saplingModels = new Identifier[3];
        for (int age = 0; age <= 2; age++) {
            saplingModels[age] = ModelTemplates.CROSS.createWithSuffix(
                    sapling, "_stage" + age,
                    TextureMapping.cross(tex(OrnPlants.MODID + ":block/" + base + "_stage" + age)),
                    g.modelOutput);
        }
        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(sapling).with(PropertyDispatch.initial(BlockStateProperties.AGE_2)
                        .select(0, BlockModelGenerators.plainVariant(saplingModels[0]))
                        .select(1, BlockModelGenerators.plainVariant(saplingModels[1]))
                        .select(2, BlockModelGenerators.plainVariant(saplingModels[2]))));

        // 花盆（potted_bamboo 父模型，bamboo + leaf 槽）
        ModelTemplate pottedTemplate = new ModelTemplate(
                Optional.of(Identifier.parse("minecraft:block/potted_bamboo")),
                Optional.empty(),
                BAMBOO_SLOT, LEAF);
        Identifier pottedModel = pottedTemplate.create(potted,
                new TextureMapping()
                        .put(BAMBOO_SLOT, tex(OrnPlants.MODID + ":block/" + base + "_stalk"))
                        .put(LEAF, tex(OrnPlants.MODID + ":block/" + base + "_singleleaf")),
                g.modelOutput);
        g.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(potted, BlockModelGenerators.plainVariant(pottedModel)));
    }

    private void registerHardyBanana(BlockModelGenerators g) {
        Block block = ModBlocks.HARDY_BANANA.get();
        String base = "hardy_banana";

        ModelTemplate bottomTpl = new ModelTemplate(
                Optional.of(Identifier.parse(OrnPlants.MODID + ":block/banana_bottom")),
                Optional.empty(),
                LEAF, TextureSlot.STEM);
        ModelTemplate topTpl = new ModelTemplate(
                Optional.of(Identifier.parse(OrnPlants.MODID + ":block/banana_top")),
                Optional.empty(),
                LEAF, LEAF_1,
                LEAF_2, TextureSlot.STEM);

        Identifier bottomModel = bottomTpl.createWithSuffix(block, "_bottom",
                new TextureMapping()
                        .put(LEAF, tex(OrnPlants.MODID + ":block/" + base + "_bottom_leaf"))
                        .put(TextureSlot.STEM, tex(OrnPlants.MODID + ":block/" + base + "_bottom_stem")),
                g.modelOutput);
        Identifier topModel = topTpl.createWithSuffix(block, "_top",
                new TextureMapping()
                        .put(LEAF, tex(OrnPlants.MODID + ":block/" + base + "_top_leaf"))
                        .put(LEAF_1, tex(OrnPlants.MODID + ":block/" + base + "_top_leaf_1"))
                        .put(LEAF_2, tex(OrnPlants.MODID + ":block/" + base + "_top_leaf_2"))
                        .put(TextureSlot.STEM, tex(OrnPlants.MODID + ":block/" + base + "_top_stem")),
                g.modelOutput);

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(BlockStateProperties.DOUBLE_BLOCK_HALF)
                        .select(DoubleBlockHalf.LOWER, BlockModelGenerators.plainVariant(bottomModel))
                        .select(DoubleBlockHalf.UPPER, BlockModelGenerators.plainVariant(topModel))));

        // 物品模型：item/hardy_banana 纹理
        g.registerSimpleItemModel(block.asItem(), g.createFlatItemModel(block.asItem()));
    }

    private static void leafPile(BlockModelGenerators g, Block block) {
        Identifier model = LEAF_PILE.create(block,
                new TextureMapping().put(LEAF, TextureMapping.getBlockTexture(block)),
                g.modelOutput);
        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, BlockModelGenerators.plainVariant(model))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        g.registerSimpleFlatItemModel(block.asItem());
    }

    private static void xiangNang(BlockModelGenerators g, Block block) {
        String base = BuiltInRegistries.BLOCK.getKey(block).getPath();
        Material tex = tex(OrnPlants.MODID + ":block/" + base);

        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.FRONT, tex)
                .put(TextureSlot.BACK, tex)
                .put(TextureSlot.SIDE, tex)
                .put(SILK, tex);

        ModelTemplate baseTpl = new ModelTemplate(
                Optional.of(Identifier.parse(OrnPlants.MODID + ":block/xiangnang")),
                Optional.empty(),
                TextureSlot.FRONT, TextureSlot.BACK,
                TextureSlot.SIDE, SILK);
        ModelTemplate hangingTpl = new ModelTemplate(
                Optional.of(Identifier.parse(OrnPlants.MODID + ":block/xiangnang_hanging")),
                Optional.empty(),
                TextureSlot.FRONT, TextureSlot.BACK,
                TextureSlot.SIDE, SILK);

        Identifier baseModel = baseTpl.create(block, mapping, g.modelOutput);
        Identifier hangingModel = hangingTpl.createWithSuffix(block, "_hanging", mapping, g.modelOutput);

        g.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(MeiXiangnangBlock.HANGING)
                        .select(false, BlockModelGenerators.plainVariant(baseModel))
                        .select(true, BlockModelGenerators.plainVariant(hangingModel)))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        Set<Item> handwrittenItems = HANDWRITTEN_BLOCKS.stream()
                .map(Block::asItem)
                .filter(item -> item != Items.AIR)
                .collect(Collectors.toSet());

        return ModItems.ITEMS.getEntries().stream()
                .filter(h -> !handwrittenItems.contains(h.get()))
                .filter(h -> !HANDWRITTEN_ITEMS.contains(h.get()));
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream()
                .filter(h -> !HANDWRITTEN_BLOCKS.contains(h.get()))
                .filter(h -> !BLOCKSTATE_ONLY_HANDWRITTEN.contains(h.get()))
                .filter(h -> !ITEM_ONLY.contains(h.get()));
    }
}