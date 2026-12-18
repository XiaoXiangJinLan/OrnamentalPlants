package com.jinlan.ornplants.datagen;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.item.ModItems;
import com.jinlan.ornplants.util.CommonTags;
import com.jinlan.ornplants.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    private record WoodRecipeSet(
            Block log, Block wood,
            @Nullable Block strippedLog, @Nullable Block strippedWood,
            Block planks, Block shelves,
            Block stairs, Block slab,
            Block door, Block trapdoor,
            Block fence, Block fenceGate,
            Block button, Block pressurePlate,
            Item sign, Item hangingSign,
            Item boat, Item chestBoat,
            TagKey<Item> logs
    ) {}

    private void registerWoodRecipes() {
        List<WoodRecipeSet> sets = List.of(
                // 1. 红梅
                new WoodRecipeSet(
                        ModBlocks.RED_MEI_LOG.get(), ModBlocks.RED_MEI_WOOD.get(),
                        ModBlocks.STRIPPED_RED_MEI_LOG.get(), ModBlocks.STRIPPED_RED_MEI_WOOD.get(),
                        ModBlocks.RED_MEI_PLANKS.get(), ModBlocks.RED_MEI_SHELF.get(),
                        ModBlocks.RED_MEI_STAIRS.get(), ModBlocks.RED_MEI_SLAB.get(),
                        ModBlocks.RED_MEI_DOOR.get(), ModBlocks.RED_MEI_TRAPDOOR.get(),
                        ModBlocks.RED_MEI_FENCE.get(), ModBlocks.RED_MEI_FENCE_GATE.get(),
                        ModBlocks.RED_MEI_BUTTON.get(), ModBlocks.RED_MEI_PRESSURE_PLATE.get(),
                        ModItems.RED_MEI_SIGN.get(), ModItems.RED_MEI_HANGING_SIGN.get(),
                        ModItems.RED_MEI_BOAT.get(), ModItems.RED_MEI_CHEST_BOAT.get(),
                        ModTags.Items.RED_MEI_LOGS),
                // 2. 白梅
                new WoodRecipeSet(
                        ModBlocks.WHITE_MEI_LOG.get(), ModBlocks.WHITE_MEI_WOOD.get(),
                        ModBlocks.STRIPPED_WHITE_MEI_LOG.get(), ModBlocks.STRIPPED_WHITE_MEI_WOOD.get(),
                        ModBlocks.WHITE_MEI_PLANKS.get(), ModBlocks.WHITE_MEI_SHELF.get(),
                        ModBlocks.WHITE_MEI_STAIRS.get(), ModBlocks.WHITE_MEI_SLAB.get(),
                        ModBlocks.WHITE_MEI_DOOR.get(), ModBlocks.WHITE_MEI_TRAPDOOR.get(),
                        ModBlocks.WHITE_MEI_FENCE.get(), ModBlocks.WHITE_MEI_FENCE_GATE.get(),
                        ModBlocks.WHITE_MEI_BUTTON.get(), ModBlocks.WHITE_MEI_PRESSURE_PLATE.get(),
                        ModItems.WHITE_MEI_SIGN.get(), ModItems.WHITE_MEI_HANGING_SIGN.get(),
                        ModItems.WHITE_MEI_BOAT.get(), ModItems.WHITE_MEI_CHEST_BOAT.get(),
                        ModTags.Items.WHITE_MEI_LOGS),
                // 3. 绿萼梅
                new WoodRecipeSet(
                        ModBlocks.GREEN_CALYX_MEI_LOG.get(), ModBlocks.GREEN_CALYX_MEI_WOOD.get(),
                        ModBlocks.STRIPPED_GREEN_CALYX_MEI_LOG.get(), ModBlocks.STRIPPED_GREEN_CALYX_MEI_WOOD.get(),
                        ModBlocks.GREEN_CALYX_MEI_PLANKS.get(), ModBlocks.GREEN_CALYX_MEI_SHELF.get(),
                        ModBlocks.GREEN_CALYX_MEI_STAIRS.get(), ModBlocks.GREEN_CALYX_MEI_SLAB.get(),
                        ModBlocks.GREEN_CALYX_MEI_DOOR.get(), ModBlocks.GREEN_CALYX_MEI_TRAPDOOR.get(),
                        ModBlocks.GREEN_CALYX_MEI_FENCE.get(), ModBlocks.GREEN_CALYX_MEI_FENCE_GATE.get(),
                        ModBlocks.GREEN_CALYX_MEI_BUTTON.get(), ModBlocks.GREEN_CALYX_MEI_PRESSURE_PLATE.get(),
                        ModItems.GREEN_CALYX_MEI_SIGN.get(), ModItems.GREEN_CALYX_MEI_HANGING_SIGN.get(),
                        ModItems.GREEN_CALYX_MEI_BOAT.get(), ModItems.GREEN_CALYX_MEI_CHEST_BOAT.get(),
                        ModTags.Items.GREEN_CALYX_MEI_LOGS),
                // 4. 宫粉梅
                new WoodRecipeSet(
                        ModBlocks.DOUBLE_PINK_MEI_LOG.get(), ModBlocks.DOUBLE_PINK_MEI_WOOD.get(),
                        ModBlocks.STRIPPED_DOUBLE_PINK_MEI_LOG.get(), ModBlocks.STRIPPED_DOUBLE_PINK_MEI_WOOD.get(),
                        ModBlocks.DOUBLE_PINK_MEI_PLANKS.get(), ModBlocks.DOUBLE_PINK_MEI_SHELF.get(),
                        ModBlocks.DOUBLE_PINK_MEI_STAIRS.get(), ModBlocks.DOUBLE_PINK_MEI_SLAB.get(),
                        ModBlocks.DOUBLE_PINK_MEI_DOOR.get(), ModBlocks.DOUBLE_PINK_MEI_TRAPDOOR.get(),
                        ModBlocks.DOUBLE_PINK_MEI_FENCE.get(), ModBlocks.DOUBLE_PINK_MEI_FENCE_GATE.get(),
                        ModBlocks.DOUBLE_PINK_MEI_BUTTON.get(), ModBlocks.DOUBLE_PINK_MEI_PRESSURE_PLATE.get(),
                        ModItems.DOUBLE_PINK_MEI_SIGN.get(), ModItems.DOUBLE_PINK_MEI_HANGING_SIGN.get(),
                        ModItems.DOUBLE_PINK_MEI_BOAT.get(), ModItems.DOUBLE_PINK_MEI_CHEST_BOAT.get(),
                        ModTags.Items.DOUBLE_PINK_MEI_LOGS),
                // 5. 海棠
                new WoodRecipeSet(
                        ModBlocks.CRABAPPLE_LOG.get(), ModBlocks.CRABAPPLE_WOOD.get(),
                        ModBlocks.STRIPPED_CRABAPPLE_LOG.get(), ModBlocks.STRIPPED_CRABAPPLE_WOOD.get(),
                        ModBlocks.CRABAPPLE_PLANKS.get(), ModBlocks.CRABAPPLE_SHELF.get(),
                        ModBlocks.CRABAPPLE_STAIRS.get(), ModBlocks.CRABAPPLE_SLAB.get(),
                        ModBlocks.CRABAPPLE_DOOR.get(), ModBlocks.CRABAPPLE_TRAPDOOR.get(),
                        ModBlocks.CRABAPPLE_FENCE.get(), ModBlocks.CRABAPPLE_FENCE_GATE.get(),
                        ModBlocks.CRABAPPLE_BUTTON.get(), ModBlocks.CRABAPPLE_PRESSURE_PLATE.get(),
                        ModItems.CRABAPPLE_SIGN.get(), ModItems.CRABAPPLE_HANGING_SIGN.get(),
                        ModItems.CRABAPPLE_BOAT.get(), ModItems.CRABAPPLE_CHEST_BOAT.get(),
                        ModTags.Items.CRABAPPLE_LOGS),
                // 6. 杏
                new WoodRecipeSet(
                        ModBlocks.APRICOT_LOG.get(), ModBlocks.APRICOT_WOOD.get(),
                        ModBlocks.STRIPPED_APRICOT_LOG.get(), ModBlocks.STRIPPED_APRICOT_WOOD.get(),
                        ModBlocks.APRICOT_PLANKS.get(), ModBlocks.APRICOT_SHELF.get(),
                        ModBlocks.APRICOT_STAIRS.get(), ModBlocks.APRICOT_SLAB.get(),
                        ModBlocks.APRICOT_DOOR.get(), ModBlocks.APRICOT_TRAPDOOR.get(),
                        ModBlocks.APRICOT_FENCE.get(), ModBlocks.APRICOT_FENCE_GATE.get(),
                        ModBlocks.APRICOT_BUTTON.get(), ModBlocks.APRICOT_PRESSURE_PLATE.get(),
                        ModItems.APRICOT_SIGN.get(), ModItems.APRICOT_HANGING_SIGN.get(),
                        ModItems.APRICOT_BOAT.get(), ModItems.APRICOT_CHEST_BOAT.get(),
                        ModTags.Items.APRICOT_LOGS),
                // 7. 桃
                new WoodRecipeSet(
                        ModBlocks.PEACH_LOG.get(), ModBlocks.PEACH_WOOD.get(),
                        ModBlocks.STRIPPED_PEACH_LOG.get(), ModBlocks.STRIPPED_PEACH_WOOD.get(),
                        ModBlocks.PEACH_PLANKS.get(), ModBlocks.PEACH_SHELF.get(),
                        ModBlocks.PEACH_STAIRS.get(), ModBlocks.PEACH_SLAB.get(),
                        ModBlocks.PEACH_DOOR.get(), ModBlocks.PEACH_TRAPDOOR.get(),
                        ModBlocks.PEACH_FENCE.get(), ModBlocks.PEACH_FENCE_GATE.get(),
                        ModBlocks.PEACH_BUTTON.get(), ModBlocks.PEACH_PRESSURE_PLATE.get(),
                        ModItems.PEACH_SIGN.get(), ModItems.PEACH_HANGING_SIGN.get(),
                        ModItems.PEACH_BOAT.get(), ModItems.PEACH_CHEST_BOAT.get(),
                        ModTags.Items.PEACH_LOGS),
                // 8. 梨
                new WoodRecipeSet(
                        ModBlocks.PEAR_LOG.get(), ModBlocks.PEAR_WOOD.get(),
                        ModBlocks.STRIPPED_PEAR_LOG.get(), ModBlocks.STRIPPED_PEAR_WOOD.get(),
                        ModBlocks.PEAR_PLANKS.get(), ModBlocks.PEAR_SHELF.get(),
                        ModBlocks.PEAR_STAIRS.get(), ModBlocks.PEAR_SLAB.get(),
                        ModBlocks.PEAR_DOOR.get(), ModBlocks.PEAR_TRAPDOOR.get(),
                        ModBlocks.PEAR_FENCE.get(), ModBlocks.PEAR_FENCE_GATE.get(),
                        ModBlocks.PEAR_BUTTON.get(), ModBlocks.PEAR_PRESSURE_PLATE.get(),
                        ModItems.PEAR_SIGN.get(), ModItems.PEAR_HANGING_SIGN.get(),
                        ModItems.PEAR_BOAT.get(), ModItems.PEAR_CHEST_BOAT.get(),
                        ModTags.Items.PEAR_LOGS),
                // 9. 紫叶李
                new WoodRecipeSet(
                        ModBlocks.PURPLE_LEAF_PLUM_LOG.get(), ModBlocks.PURPLE_LEAF_PLUM_WOOD.get(),
                        ModBlocks.STRIPPED_PURPLE_LEAF_PLUM_LOG.get(), ModBlocks.STRIPPED_PURPLE_LEAF_PLUM_WOOD.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_PLANKS.get(), ModBlocks.PURPLE_LEAF_PLUM_SHELF.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_STAIRS.get(), ModBlocks.PURPLE_LEAF_PLUM_SLAB.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_DOOR.get(), ModBlocks.PURPLE_LEAF_PLUM_TRAPDOOR.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_FENCE.get(), ModBlocks.PURPLE_LEAF_PLUM_FENCE_GATE.get(),
                        ModBlocks.PURPLE_LEAF_PLUM_BUTTON.get(), ModBlocks.PURPLE_LEAF_PLUM_PRESSURE_PLATE.get(),
                        ModItems.PURPLE_LEAF_PLUM_SIGN.get(), ModItems.PURPLE_LEAF_PLUM_HANGING_SIGN.get(),
                        ModItems.PURPLE_LEAF_PLUM_BOAT.get(), ModItems.PURPLE_LEAF_PLUM_CHEST_BOAT.get(),
                        ModTags.Items.PURPLE_LEAF_PLUM_LOGS),
                // 10. 桂花
                new WoodRecipeSet(
                        ModBlocks.OSMANTHUS_LOG.get(), ModBlocks.OSMANTHUS_WOOD.get(),
                        ModBlocks.STRIPPED_OSMANTHUS_LOG.get(), ModBlocks.STRIPPED_OSMANTHUS_WOOD.get(),
                        ModBlocks.OSMANTHUS_PLANKS.get(), ModBlocks.OSMANTHUS_SHELF.get(),
                        ModBlocks.OSMANTHUS_STAIRS.get(), ModBlocks.OSMANTHUS_SLAB.get(),
                        ModBlocks.OSMANTHUS_DOOR.get(), ModBlocks.OSMANTHUS_TRAPDOOR.get(),
                        ModBlocks.OSMANTHUS_FENCE.get(), ModBlocks.OSMANTHUS_FENCE_GATE.get(),
                        ModBlocks.OSMANTHUS_BUTTON.get(), ModBlocks.OSMANTHUS_PRESSURE_PLATE.get(),
                        ModItems.OSMANTHUS_SIGN.get(), ModItems.OSMANTHUS_HANGING_SIGN.get(),
                        ModItems.OSMANTHUS_BOAT.get(), ModItems.OSMANTHUS_CHEST_BOAT.get(),
                        ModTags.Items.OSMANTHUS_LOGS),
                // 11. 银杏
                new WoodRecipeSet(
                        ModBlocks.GINKGO_LOG.get(), ModBlocks.GINKGO_WOOD.get(),
                        ModBlocks.STRIPPED_GINKGO_LOG.get(), ModBlocks.STRIPPED_GINKGO_WOOD.get(),
                        ModBlocks.GINKGO_PLANKS.get(), ModBlocks.GINKGO_SHELF.get(),
                        ModBlocks.GINKGO_STAIRS.get(), ModBlocks.GINKGO_SLAB.get(),
                        ModBlocks.GINKGO_DOOR.get(), ModBlocks.GINKGO_TRAPDOOR.get(),
                        ModBlocks.GINKGO_FENCE.get(), ModBlocks.GINKGO_FENCE_GATE.get(),
                        ModBlocks.GINKGO_BUTTON.get(), ModBlocks.GINKGO_PRESSURE_PLATE.get(),
                        ModItems.GINKGO_SIGN.get(), ModItems.GINKGO_HANGING_SIGN.get(),
                        ModItems.GINKGO_BOAT.get(), ModItems.GINKGO_CHEST_BOAT.get(),
                        ModTags.Items.GINKGO_LOGS),
                // 12. 梧桐
                new WoodRecipeSet(
                        ModBlocks.CHINESE_PARASOL_LOG.get(), ModBlocks.CHINESE_PARASOL_WOOD.get(),
                        ModBlocks.STRIPPED_CHINESE_PARASOL_LOG.get(), ModBlocks.STRIPPED_CHINESE_PARASOL_WOOD.get(),
                        ModBlocks.CHINESE_PARASOL_PLANKS.get(), ModBlocks.CHINESE_PARASOL_SHELF.get(),
                        ModBlocks.CHINESE_PARASOL_STAIRS.get(), ModBlocks.CHINESE_PARASOL_SLAB.get(),
                        ModBlocks.CHINESE_PARASOL_DOOR.get(), ModBlocks.CHINESE_PARASOL_TRAPDOOR.get(),
                        ModBlocks.CHINESE_PARASOL_FENCE.get(), ModBlocks.CHINESE_PARASOL_FENCE_GATE.get(),
                        ModBlocks.CHINESE_PARASOL_BUTTON.get(), ModBlocks.CHINESE_PARASOL_PRESSURE_PLATE.get(),
                        ModItems.CHINESE_PARASOL_SIGN.get(), ModItems.CHINESE_PARASOL_HANGING_SIGN.get(),
                        ModItems.CHINESE_PARASOL_BOAT.get(), ModItems.CHINESE_PARASOL_CHEST_BOAT.get(),
                        ModTags.Items.CHINESE_PARASOL_LOGS),
                // 13. 枫香
                new WoodRecipeSet(
                        ModBlocks.SWEETGUM_LOG.get(), ModBlocks.SWEETGUM_WOOD.get(),
                        ModBlocks.STRIPPED_SWEETGUM_LOG.get(), ModBlocks.STRIPPED_SWEETGUM_WOOD.get(),
                        ModBlocks.SWEETGUM_PLANKS.get(), ModBlocks.SWEETGUM_SHELF.get(),
                        ModBlocks.SWEETGUM_STAIRS.get(), ModBlocks.SWEETGUM_SLAB.get(),
                        ModBlocks.SWEETGUM_DOOR.get(), ModBlocks.SWEETGUM_TRAPDOOR.get(),
                        ModBlocks.SWEETGUM_FENCE.get(), ModBlocks.SWEETGUM_FENCE_GATE.get(),
                        ModBlocks.SWEETGUM_BUTTON.get(), ModBlocks.SWEETGUM_PRESSURE_PLATE.get(),
                        ModItems.SWEETGUM_SIGN.get(), ModItems.SWEETGUM_HANGING_SIGN.get(),
                        ModItems.SWEETGUM_BOAT.get(), ModItems.SWEETGUM_CHEST_BOAT.get(),
                        ModTags.Items.SWEETGUM_LOGS),
                // 14. 樟
                new WoodRecipeSet(
                        ModBlocks.CAMPHOR_LOG.get(), ModBlocks.CAMPHOR_WOOD.get(),
                        ModBlocks.STRIPPED_CAMPHOR_LOG.get(), ModBlocks.STRIPPED_CAMPHOR_WOOD.get(),
                        ModBlocks.CAMPHOR_PLANKS.get(), ModBlocks.CAMPHOR_SHELF.get(),
                        ModBlocks.CAMPHOR_STAIRS.get(), ModBlocks.CAMPHOR_SLAB.get(),
                        ModBlocks.CAMPHOR_DOOR.get(), ModBlocks.CAMPHOR_TRAPDOOR.get(),
                        ModBlocks.CAMPHOR_FENCE.get(), ModBlocks.CAMPHOR_FENCE_GATE.get(),
                        ModBlocks.CAMPHOR_BUTTON.get(), ModBlocks.CAMPHOR_PRESSURE_PLATE.get(),
                        ModItems.CAMPHOR_SIGN.get(), ModItems.CAMPHOR_HANGING_SIGN.get(),
                        ModItems.CAMPHOR_BOAT.get(), ModItems.CAMPHOR_CHEST_BOAT.get(),
                        ModTags.Items.CAMPHOR_LOGS),
                // 15. 珙桐
                new WoodRecipeSet(
                        ModBlocks.DOVE_TREE_LOG.get(), ModBlocks.DOVE_TREE_WOOD.get(),
                        ModBlocks.STRIPPED_DOVE_TREE_LOG.get(), ModBlocks.STRIPPED_DOVE_TREE_WOOD.get(),
                        ModBlocks.DOVE_TREE_PLANKS.get(), ModBlocks.DOVE_TREE_SHELF.get(),
                        ModBlocks.DOVE_TREE_STAIRS.get(), ModBlocks.DOVE_TREE_SLAB.get(),
                        ModBlocks.DOVE_TREE_DOOR.get(), ModBlocks.DOVE_TREE_TRAPDOOR.get(),
                        ModBlocks.DOVE_TREE_FENCE.get(), ModBlocks.DOVE_TREE_FENCE_GATE.get(),
                        ModBlocks.DOVE_TREE_BUTTON.get(), ModBlocks.DOVE_TREE_PRESSURE_PLATE.get(),
                        ModItems.DOVE_TREE_SIGN.get(), ModItems.DOVE_TREE_HANGING_SIGN.get(),
                        ModItems.DOVE_TREE_BOAT.get(), ModItems.DOVE_TREE_CHEST_BOAT.get(),
                        ModTags.Items.DOVE_TREE_LOGS),
                // 16. 苦楝
                new WoodRecipeSet(
                        ModBlocks.CHINABERRY_LOG.get(), ModBlocks.CHINABERRY_WOOD.get(),
                        ModBlocks.STRIPPED_CHINABERRY_LOG.get(), ModBlocks.STRIPPED_CHINABERRY_WOOD.get(),
                        ModBlocks.CHINABERRY_PLANKS.get(), ModBlocks.CHINABERRY_SHELF.get(),
                        ModBlocks.CHINABERRY_STAIRS.get(), ModBlocks.CHINABERRY_SLAB.get(),
                        ModBlocks.CHINABERRY_DOOR.get(), ModBlocks.CHINABERRY_TRAPDOOR.get(),
                        ModBlocks.CHINABERRY_FENCE.get(), ModBlocks.CHINABERRY_FENCE_GATE.get(),
                        ModBlocks.CHINABERRY_BUTTON.get(), ModBlocks.CHINABERRY_PRESSURE_PLATE.get(),
                        ModItems.CHINABERRY_SIGN.get(), ModItems.CHINABERRY_HANGING_SIGN.get(),
                        ModItems.CHINABERRY_BOAT.get(), ModItems.CHINABERRY_CHEST_BOAT.get(),
                        ModTags.Items.CHINABERRY_LOGS),
                // 17. 胡杨
                new WoodRecipeSet(
                        ModBlocks.DESERT_POPLAR_LOG.get(), ModBlocks.DESERT_POPLAR_WOOD.get(),
                        ModBlocks.STRIPPED_DESERT_POPLAR_LOG.get(), ModBlocks.STRIPPED_DESERT_POPLAR_WOOD.get(),
                        ModBlocks.DESERT_POPLAR_PLANKS.get(), ModBlocks.DESERT_POPLAR_SHELF.get(),
                        ModBlocks.DESERT_POPLAR_STAIRS.get(), ModBlocks.DESERT_POPLAR_SLAB.get(),
                        ModBlocks.DESERT_POPLAR_DOOR.get(), ModBlocks.DESERT_POPLAR_TRAPDOOR.get(),
                        ModBlocks.DESERT_POPLAR_FENCE.get(), ModBlocks.DESERT_POPLAR_FENCE_GATE.get(),
                        ModBlocks.DESERT_POPLAR_BUTTON.get(), ModBlocks.DESERT_POPLAR_PRESSURE_PLATE.get(),
                        ModItems.DESERT_POPLAR_SIGN.get(), ModItems.DESERT_POPLAR_HANGING_SIGN.get(),
                        ModItems.DESERT_POPLAR_BOAT.get(), ModItems.DESERT_POPLAR_CHEST_BOAT.get(),
                        ModTags.Items.DESERT_POPLAR_LOGS),
                // 18. 紫薇（无去皮木）
                new WoodRecipeSet(
                        ModBlocks.CRAPE_MYRTLE_LOG.get(), ModBlocks.CRAPE_MYRTLE_WOOD.get(),
                        null, null,
                        ModBlocks.CRAPE_MYRTLE_PLANKS.get(), ModBlocks.CRAPE_MYRTLE_SHELF.get(),
                        ModBlocks.CRAPE_MYRTLE_STAIRS.get(), ModBlocks.CRAPE_MYRTLE_SLAB.get(),
                        ModBlocks.CRAPE_MYRTLE_DOOR.get(), ModBlocks.CRAPE_MYRTLE_TRAPDOOR.get(),
                        ModBlocks.CRAPE_MYRTLE_FENCE.get(), ModBlocks.CRAPE_MYRTLE_FENCE_GATE.get(),
                        ModBlocks.CRAPE_MYRTLE_BUTTON.get(), ModBlocks.CRAPE_MYRTLE_PRESSURE_PLATE.get(),
                        ModItems.CRAPE_MYRTLE_SIGN.get(), ModItems.CRAPE_MYRTLE_HANGING_SIGN.get(),
                        ModItems.CRAPE_MYRTLE_BOAT.get(), ModItems.CRAPE_MYRTLE_CHEST_BOAT.get(),
                        ModTags.Items.CRAPE_MYRTLE_LOGS)
        );

        for (WoodRecipeSet s : sets) {
            // 1. 木板
            planksFromLogs(s.planks(), s.logs(), 4);

            // 2. 木头 / 去皮木
            woodFromLogs(s.wood(), s.log());
            if (s.strippedLog() != null && s.strippedWood() != null) {
                woodFromLogs(s.strippedWood(), s.strippedLog());
            }

            // 3. 楼梯
            stairBuilder(s.stairs(), Ingredient.of(s.planks()))
                    .group("wooden_stairs")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 4. 台阶
            slabBuilder(RecipeCategory.BUILDING_BLOCKS, s.slab(), Ingredient.of(s.planks()))
                    .group("wooden_slab")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 5. 门
            doorBuilder(s.door(), Ingredient.of(s.planks()))
                    .group("wooden_door")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 6. 活板门
            trapdoorBuilder(s.trapdoor(), Ingredient.of(s.planks()))
                    .group("wooden_trapdoor")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 7. 栅栏
            fenceBuilder(s.fence(), Ingredient.of(s.planks()))
                    .group("wooden_fence")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 8. 栅栏门
            fenceGateBuilder(s.fenceGate(), Ingredient.of(s.planks()))
                    .group("wooden_fence_gate")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 9. 按钮
            buttonBuilder(s.button(), Ingredient.of(s.planks()))
                    .group("wooden_button")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 10. 压力板
            pressurePlateBuilder(RecipeCategory.REDSTONE, s.pressurePlate(), Ingredient.of(s.planks()))
                    .group("wooden_pressure_plate")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 11. 告示牌
            signBuilder(s.sign(), Ingredient.of(s.planks()))
                    .group("wooden_sign")
                    .unlockedBy(getHasName(s.planks()), has(s.planks()))
                    .save(this.output);

            // 12. 悬挂告示牌（紫薇用普通 log）
            Block hangIngredient = s.strippedLog() != null ? s.strippedLog() : s.log();
            hangingSign(s.hangingSign(), hangIngredient);

            // 13. 架子（原版用去皮原木，紫薇没有去皮原木，所以用普通 log）
            shelf(s.shelves(), hangIngredient);

            // 14. 船
            woodenBoat(s.boat(), s.planks());

            // 16. 储存船（第二个参数是船，不是木板！）
            chestBoat(s.chestBoat(), s.boat());
        }
    }

    @Override
    protected void buildRecipes() {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModBlocks.GOLD_SAND.get()), RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        new ItemStackTemplate(Items.GOLD_NUGGET, 3), 1.5f, 160)
                .group("gold_sand")
                .unlockedBy("has_gold_sand", has(ModBlocks.GOLD_SAND.get()))
                .save(this.output, OrnPlants.MODID + ":gold_nugget_from_smelting_gold_sand");
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(ModBlocks.GOLD_SAND.get()), RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        new ItemStackTemplate(Items.GOLD_NUGGET, 3), 1.5f, 80)
                .group("gold_sand")
                .unlockedBy("has_gold_sand", has(ModBlocks.GOLD_SAND.get()))
                .save(this.output, OrnPlants.MODID + ":gold_nugget_from_blasting_gold_sand");
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModBlocks.MISCANTHUS.get()), RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        new ItemStackTemplate(ModBlocks.GOLDEN_MISCANTHUS.asItem()), 0.7f, 200)
                .group("miscanthus")
                .unlockedBy("has_gold_sand", has(ModBlocks.GOLD_SAND.get()))
                .save(this.output, OrnPlants.MODID + ":golden_miscanthus_from_smelting_miscanthus");
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(ModBlocks.MISCANTHUS.get()), RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        new ItemStackTemplate(ModBlocks.GOLDEN_MISCANTHUS.asItem()), 0.7f, 100)
                .group("miscanthus")
                .unlockedBy("has_gold_sand", has(ModBlocks.GOLD_SAND.get()))
                .save(this.output, OrnPlants.MODID + ":golden_miscanthus_from_blasting_miscanthus");

        registerWoodRecipes();

        shaped(RecipeCategory.MISC, Items.STICK, 2)
                .define('#', ModItems.MOTTLED_BAMBOO)
                .pattern("#")
                .pattern("#")
                .group("sticks")
                .unlockedBy("has_bamboo", has(ModItems.MOTTLED_BAMBOO))
                .save(this.output, OrnPlants.MODID + ":" + "stick_from_mottled_bamboo_item");
        shaped(RecipeCategory.MISC, Items.STICK, 2)
                .define('#', ModItems.BLACK_BAMBOO)
                .pattern("#")
                .pattern("#")
                .group("sticks")
                .unlockedBy("has_bamboo", has(ModItems.BLACK_BAMBOO))
                .save(this.output, OrnPlants.MODID + ":" + "stick_from_black_bamboo_item");

        shaped(RecipeCategory.DECORATIONS, Blocks.SCAFFOLDING, 6)
                .define('~', Items.STRING)
                .define('I', ModItems.MOTTLED_BAMBOO)
                .pattern("I~I")
                .pattern("I I")
                .pattern("I I")
                .unlockedBy("has_bamboo", has(ModItems.MOTTLED_BAMBOO))
                .save(this.output, OrnPlants.MODID + ":" + "scaffolding_from_mottled_bamboo_item");
        shaped(RecipeCategory.DECORATIONS, Blocks.SCAFFOLDING, 6)
                .define('~', Items.STRING)
                .define('I', ModItems.BLACK_BAMBOO)
                .pattern("I~I")
                .pattern("I I")
                .pattern("I I")
                .unlockedBy("has_bamboo", has(ModItems.BLACK_BAMBOO))
                .save(this.output, OrnPlants.MODID + ":" + "scaffolding_from_black_bamboo_item");

        shaped(RecipeCategory.MISC, Items.CRAFTING_TABLE)
                .define('#', ModItems.MOTTLED_BAMBOO)
                .pattern("##")
                .pattern("##")
                .unlockedBy("has_bamboo", has(ModItems.MOTTLED_BAMBOO))
                .save(this.output, OrnPlants.MODID + ":" + "crafting_table_from_mottled_bamboo_item");
        shaped(RecipeCategory.MISC, Items.CRAFTING_TABLE)
                .define('#', ModItems.BLACK_BAMBOO)
                .pattern("##")
                .pattern("##")
                .unlockedBy("has_bamboo", has(ModItems.BLACK_BAMBOO))
                .save(this.output, OrnPlants.MODID + ":" + "crafting_table_from_black_bamboo_item");

        shaped(RecipeCategory.MISC, ModItems.GOLDEN_CRABAPPLE)
                .define('#', Items.GOLD_INGOT)
                .define('X', ModItems.CRABAPPLE)
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .unlockedBy(getHasName(ModItems.CRABAPPLE), has(ModItems.CRABAPPLE))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.ENCHANTED_GOLDEN_CRABAPPLE)
                .define('#', Items.GOLD_BLOCK)
                .define('X', ModItems.CRABAPPLE)
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .unlockedBy(getHasName(ModItems.CRABAPPLE), has(ModItems.CRABAPPLE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModItems.ENCHANTED_GOLDEN_CRABAPPLE)
                .requires(ModItems.GOLDEN_CRABAPPLE, 9)
                .unlockedBy(getHasName(ModItems.GOLDEN_CRABAPPLE), has(ModItems.GOLDEN_CRABAPPLE))
                .save(this.output, OrnPlants.MODID + ":" + "enchanted_golden_crabapple_from_golden_crabapple");
        shapeless(RecipeCategory.MISC, ModItems.GOLDEN_MEI)
                .requires(Items.GOLD_NUGGET, 4)
                .requires(ModItems.MEI)
                .unlockedBy(getHasName(ModItems.MEI), has(ModItems.MEI))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModBlocks.VERSICOLOR_MEI_SAPLING, 1)
                .requires(ModBlocks.DOUBLE_PINK_MEI_SAPLING)
                .requires(ModBlocks.DOUBLE_WHITE_MEI_SAPLING)
                .unlockedBy(getHasName(ModBlocks.DOUBLE_PINK_MEI_SAPLING), has(ModBlocks.DOUBLE_PINK_MEI_SAPLING))
                .unlockedBy(getHasName(ModBlocks.DOUBLE_WHITE_MEI_SAPLING), has(ModBlocks.DOUBLE_WHITE_MEI_SAPLING))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.GOLDEN_MEI_SAPLING, 1)
                .requires(CommonTags.Items.MEI_SAPLING)
                .requires(ModItems.GOLDEN_MEI)
                .unlockedBy(getHasName(ModItems.GOLDEN_MEI), has(ModItems.GOLDEN_MEI))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModBlocks.RED_WEEPING_MEI_SAPLING, 1)
                .pattern(" # ")
                .pattern("# #")
                .define('#', ModBlocks.RED_MEI_SAPLING)
                .unlockedBy(getHasName(ModBlocks.RED_MEI_SAPLING), has(ModBlocks.RED_MEI_SAPLING))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModBlocks.WHITE_WEEPING_MEI_SAPLING, 1)
                .pattern(" # ")
                .pattern("# #")
                .define('#', ModBlocks.DOUBLE_WHITE_MEI_SAPLING)
                .unlockedBy(getHasName(ModBlocks.DOUBLE_WHITE_MEI_SAPLING), has(ModBlocks.DOUBLE_WHITE_MEI_SAPLING))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModBlocks.GREEN_WEEPING_MEI_SAPLING, 1)
                .pattern(" # ")
                .pattern("# #")
                .define('#', ModBlocks.GREEN_CALYX_MEI_SAPLING)
                .unlockedBy(getHasName(ModBlocks.GREEN_CALYX_MEI_SAPLING), has(ModBlocks.GREEN_CALYX_MEI_SAPLING))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModBlocks.PINK_WEEPING_MEI_SAPLING, 1)
                .pattern(" # ")
                .pattern("# #")
                .define('#', ModBlocks.DOUBLE_PINK_MEI_SAPLING)
                .unlockedBy(getHasName(ModBlocks.DOUBLE_PINK_MEI_SAPLING), has(ModBlocks.DOUBLE_PINK_MEI_SAPLING))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.VERSICOLOR_WEEPING_MEI_SAPLING, 1)
                .requires(ModBlocks.PINK_WEEPING_MEI_SAPLING)
                .requires(ModBlocks.WHITE_WEEPING_MEI_SAPLING)
                .unlockedBy(getHasName(ModBlocks.PINK_WEEPING_MEI_SAPLING), has(ModBlocks.PINK_WEEPING_MEI_SAPLING))
                .unlockedBy(getHasName(ModBlocks.WHITE_WEEPING_MEI_SAPLING), has(ModBlocks.WHITE_WEEPING_MEI_SAPLING))
                .save(this.output, OrnPlants.MODID + ":" + "versicolor_weeping_mei_sapling_from_pink_and_white_weeping_mei_sapling");
        shaped(RecipeCategory.MISC, ModBlocks.VERSICOLOR_WEEPING_MEI_SAPLING, 1)
                .pattern(" # ")
                .pattern("# #")
                .define('#', ModBlocks.VERSICOLOR_MEI_SAPLING)
                .unlockedBy(getHasName(ModBlocks.VERSICOLOR_MEI_SAPLING), has(ModBlocks.VERSICOLOR_MEI_SAPLING))
                .save(this.output, OrnPlants.MODID + ":" + "versicolor_weeping_mei_sapling_from_versicolor_mei_sapling");

        shapeless(RecipeCategory.MISC, ModBlocks.GOLDEN_CRABAPPLE_SAPLING, 1)
                .requires(ModBlocks.UPRIGHT_CRABAPPLE_SAPLING)
                .requires(ModItems.GOLDEN_CRABAPPLE)
                .unlockedBy(getHasName(ModItems.GOLDEN_CRABAPPLE), has(ModItems.GOLDEN_CRABAPPLE))
                .unlockedBy(getHasName(ModBlocks.UPRIGHT_CRABAPPLE_SAPLING), has(ModBlocks.UPRIGHT_CRABAPPLE_SAPLING))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.GOLDEN_CRABAPPLE_SAPLING, 1)
                .requires(ModBlocks.WHITE_CRABAPPLE_SAPLING)
                .requires(ModItems.GOLDEN_CRABAPPLE)
                .unlockedBy(getHasName(ModItems.GOLDEN_CRABAPPLE), has(ModItems.GOLDEN_CRABAPPLE))
                .unlockedBy(getHasName(ModBlocks.WHITE_CRABAPPLE_SAPLING), has(ModBlocks.WHITE_CRABAPPLE_SAPLING))
                .save(this.output, OrnPlants.MODID + ":" + "golden_crabapple_sapling_from_white_crabapple_sapling");

        shapeless(RecipeCategory.MISC, ModBlocks.VERSICOLOR_CAMELLIA, 2)
                .requires(ModBlocks.CAMELLIA)
                .requires(ModBlocks.WHITE_CAMELLIA)
                .unlockedBy(getHasName(ModBlocks.CAMELLIA), has(ModBlocks.CAMELLIA))
                .unlockedBy(getHasName(ModBlocks.WHITE_CAMELLIA), has(ModBlocks.WHITE_CAMELLIA))
                .save(this.output, OrnPlants.MODID + ":" + "versicolor_camellia_from_camellia");
        shapeless(RecipeCategory.MISC, ModBlocks.TALL_VERSICOLOR_CAMELLIA, 2)
                .requires(ModBlocks.TALL_CAMELLIA)
                .requires(ModBlocks.TALL_WHITE_CAMELLIA)
                .unlockedBy(getHasName(ModBlocks.TALL_CAMELLIA), has(ModBlocks.TALL_CAMELLIA))
                .unlockedBy(getHasName(ModBlocks.TALL_WHITE_CAMELLIA), has(ModBlocks.TALL_WHITE_CAMELLIA))
                .save(this.output, OrnPlants.MODID + ":" + "tall_versicolor_camellia_from_tall_camellia");
        shapeless(RecipeCategory.MISC, ModBlocks.TALL_CAMELLIA, 2)
                .requires(ModBlocks.CAMELLIA, 2)
                .unlockedBy(getHasName(ModBlocks.CAMELLIA), has(ModBlocks.CAMELLIA))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.CAMELLIA, 2)
                .requires(ModBlocks.TALL_CAMELLIA, 2)
                .unlockedBy(getHasName(ModBlocks.TALL_CAMELLIA), has(ModBlocks.TALL_CAMELLIA))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.TALL_WHITE_CAMELLIA, 2)
                .requires(ModBlocks.WHITE_CAMELLIA, 2)
                .unlockedBy(getHasName(ModBlocks.WHITE_CAMELLIA), has(ModBlocks.WHITE_CAMELLIA))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.WHITE_CAMELLIA, 2)
                .requires(ModBlocks.TALL_WHITE_CAMELLIA, 2)
                .unlockedBy(getHasName(ModBlocks.TALL_WHITE_CAMELLIA), has(ModBlocks.TALL_WHITE_CAMELLIA))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.TALL_PINK_CAMELLIA, 2)
                .requires(ModBlocks.PINK_CAMELLIA, 2)
                .unlockedBy(getHasName(ModBlocks.PINK_CAMELLIA), has(ModBlocks.PINK_CAMELLIA))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.PINK_CAMELLIA, 2)
                .requires(ModBlocks.TALL_PINK_CAMELLIA, 2)
                .unlockedBy(getHasName(ModBlocks.TALL_PINK_CAMELLIA), has(ModBlocks.TALL_PINK_CAMELLIA))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.TALL_VERSICOLOR_CAMELLIA, 2)
                .requires(ModBlocks.VERSICOLOR_CAMELLIA, 2)
                .unlockedBy(getHasName(ModBlocks.VERSICOLOR_CAMELLIA), has(ModBlocks.VERSICOLOR_CAMELLIA))
                .save(this.output, OrnPlants.MODID + ":" + "tall_versicolor_camellia_from_versicolor_camellia");
        shapeless(RecipeCategory.MISC, ModBlocks.VERSICOLOR_CAMELLIA, 2)
                .requires(ModBlocks.TALL_VERSICOLOR_CAMELLIA, 2)
                .unlockedBy(getHasName(ModBlocks.TALL_VERSICOLOR_CAMELLIA), has(ModBlocks.TALL_VERSICOLOR_CAMELLIA))
                .save(this.output, OrnPlants.MODID + ":" + "versicolor_camellia_from_tall_versicolor_camellia");

        shapeless(RecipeCategory.MISC, ModBlocks.GOLD_BACKED_SCARLET_MUM, 2)
                .requires(ModBlocks.CHRYSANTHEMUM)
                .requires(ModBlocks.XIHU_LIUYUE)
                .unlockedBy(getHasName(ModBlocks.CHRYSANTHEMUM), has(ModBlocks.CHRYSANTHEMUM))
                .unlockedBy(getHasName(ModBlocks.XIHU_LIUYUE), has(ModBlocks.XIHU_LIUYUE))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModBlocks.RED_PINK_CHINESE_ROSE, 2)
                .requires(ModBlocks.CHINESE_ROSE)
                .requires(ModBlocks.PINK_CHINESE_ROSE)
                .unlockedBy(getHasName(ModBlocks.CHINESE_ROSE), has(ModBlocks.CHINESE_ROSE))
                .unlockedBy(getHasName(ModBlocks.PINK_CHINESE_ROSE), has(ModBlocks.PINK_CHINESE_ROSE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.RED_YELLOW_CHINESE_ROSE, 2)
                .requires(ModBlocks.CHINESE_ROSE)
                .requires(ModBlocks.YELLOW_CHINESE_ROSE)
                .unlockedBy(getHasName(ModBlocks.CHINESE_ROSE), has(ModBlocks.CHINESE_ROSE))
                .unlockedBy(getHasName(ModBlocks.YELLOW_CHINESE_ROSE), has(ModBlocks.YELLOW_CHINESE_ROSE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.RED_WHITE_CHINESE_ROSE, 2)
                .requires(ModBlocks.CHINESE_ROSE)
                .requires(ModBlocks.WHITE_CHINESE_ROSE)
                .unlockedBy(getHasName(ModBlocks.CHINESE_ROSE), has(ModBlocks.CHINESE_ROSE))
                .unlockedBy(getHasName(ModBlocks.WHITE_CHINESE_ROSE), has(ModBlocks.WHITE_CHINESE_ROSE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.PINK_WHITE_CHINESE_ROSE, 2)
                .requires(ModBlocks.PINK_CHINESE_ROSE)
                .requires(ModBlocks.WHITE_CHINESE_ROSE)
                .unlockedBy(getHasName(ModBlocks.PINK_CHINESE_ROSE), has(ModBlocks.PINK_CHINESE_ROSE))
                .unlockedBy(getHasName(ModBlocks.WHITE_CHINESE_ROSE), has(ModBlocks.WHITE_CHINESE_ROSE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.YELLOW_WHITE_CHINESE_ROSE, 2)
                .requires(ModBlocks.YELLOW_CHINESE_ROSE)
                .requires(ModBlocks.WHITE_CHINESE_ROSE)
                .unlockedBy(getHasName(ModBlocks.YELLOW_CHINESE_ROSE), has(ModBlocks.YELLOW_CHINESE_ROSE))
                .unlockedBy(getHasName(ModBlocks.WHITE_CHINESE_ROSE), has(ModBlocks.WHITE_CHINESE_ROSE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.PURPLE_WHITE_CHINESE_ROSE, 2)
                .requires(ModBlocks.PURPLE_CHINESE_ROSE)
                .requires(ModBlocks.WHITE_CHINESE_ROSE)
                .unlockedBy(getHasName(ModBlocks.PURPLE_CHINESE_ROSE), has(ModBlocks.PURPLE_CHINESE_ROSE))
                .unlockedBy(getHasName(ModBlocks.WHITE_CHINESE_ROSE), has(ModBlocks.WHITE_CHINESE_ROSE))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModBlocks.PINK_PEONY, 3)
                .requires(ModBlocks.PEONY)
                .requires(ModBlocks.LIGHT_PINK_PEONY)
                .requires(ModBlocks.VIOLET_PINK_PEONY)
                .unlockedBy(getHasName(ModBlocks.PEONY), has(ModBlocks.PEONY))
                .unlockedBy(getHasName(ModBlocks.LIGHT_PINK_PEONY), has(ModBlocks.LIGHT_PINK_PEONY))
                .unlockedBy(getHasName(ModBlocks.VIOLET_PINK_PEONY), has(ModBlocks.VIOLET_PINK_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.VERMILION_PEONY, 3)
                .requires(ModBlocks.RED_PEONY)
                .requires(ModBlocks.LIGHT_RED_PEONY)
                .requires(ModBlocks.INK_RED_PEONY)
                .unlockedBy(getHasName(ModBlocks.RED_PEONY), has(ModBlocks.RED_PEONY))
                .unlockedBy(getHasName(ModBlocks.LIGHT_RED_PEONY), has(ModBlocks.LIGHT_RED_PEONY))
                .unlockedBy(getHasName(ModBlocks.INK_RED_PEONY), has(ModBlocks.INK_RED_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.VIOLET_PEONY, 3)
                .requires(ModBlocks.PURPLE_PEONY)
                .requires(ModBlocks.LIGHT_PURPLE_PEONY)
                .requires(ModBlocks.INK_PURPLE_PEONY)
                .unlockedBy(getHasName(ModBlocks.PURPLE_PEONY), has(ModBlocks.PURPLE_PEONY))
                .unlockedBy(getHasName(ModBlocks.LIGHT_PURPLE_PEONY), has(ModBlocks.LIGHT_PURPLE_PEONY))
                .unlockedBy(getHasName(ModBlocks.INK_PURPLE_PEONY), has(ModBlocks.INK_PURPLE_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.GOLDEN_PEONY, 3)
                .requires(ModBlocks.YELLOW_PEONY)
                .requires(ModBlocks.LIGHT_YELLOW_PEONY)
                .requires(ModBlocks.OCHRE_YELLOW_PEONY)
                .unlockedBy(getHasName(ModBlocks.YELLOW_PEONY), has(ModBlocks.YELLOW_PEONY))
                .unlockedBy(getHasName(ModBlocks.LIGHT_YELLOW_PEONY), has(ModBlocks.LIGHT_YELLOW_PEONY))
                .unlockedBy(getHasName(ModBlocks.OCHRE_YELLOW_PEONY), has(ModBlocks.OCHRE_YELLOW_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.COLORFUL_PEONY, 4)
                .requires(ModBlocks.PEONY)
                .requires(ModBlocks.RED_PEONY)
                .requires(ModBlocks.PURPLE_PEONY)
                .requires(ModBlocks.YELLOW_PEONY)
                .unlockedBy(getHasName(ModBlocks.PEONY), has(ModBlocks.PEONY))
                .unlockedBy(getHasName(ModBlocks.RED_PEONY), has(ModBlocks.RED_PEONY))
                .unlockedBy(getHasName(ModBlocks.PURPLE_PEONY), has(ModBlocks.PURPLE_PEONY))
                .unlockedBy(getHasName(ModBlocks.YELLOW_PEONY), has(ModBlocks.YELLOW_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.LIGHT_COLORFUL_PEONY, 4)
                .requires(ModBlocks.LIGHT_PINK_PEONY)
                .requires(ModBlocks.LIGHT_RED_PEONY)
                .requires(ModBlocks.LIGHT_PURPLE_PEONY)
                .requires(ModBlocks.LIGHT_YELLOW_PEONY)
                .unlockedBy(getHasName(ModBlocks.LIGHT_PINK_PEONY), has(ModBlocks.LIGHT_PINK_PEONY))
                .unlockedBy(getHasName(ModBlocks.LIGHT_RED_PEONY), has(ModBlocks.LIGHT_RED_PEONY))
                .unlockedBy(getHasName(ModBlocks.LIGHT_PURPLE_PEONY), has(ModBlocks.LIGHT_PURPLE_PEONY))
                .unlockedBy(getHasName(ModBlocks.LIGHT_YELLOW_PEONY), has(ModBlocks.LIGHT_YELLOW_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.INK_COLORFUL_PEONY, 4)
                .requires(ModBlocks.VIOLET_PINK_PEONY)
                .requires(ModBlocks.INK_RED_PEONY)
                .requires(ModBlocks.INK_PURPLE_PEONY)
                .requires(ModBlocks.OCHRE_YELLOW_PEONY)
                .unlockedBy(getHasName(ModBlocks.VIOLET_PINK_PEONY), has(ModBlocks.VIOLET_PINK_PEONY))
                .unlockedBy(getHasName(ModBlocks.INK_RED_PEONY), has(ModBlocks.INK_RED_PEONY))
                .unlockedBy(getHasName(ModBlocks.INK_PURPLE_PEONY), has(ModBlocks.INK_PURPLE_PEONY))
                .unlockedBy(getHasName(ModBlocks.OCHRE_YELLOW_PEONY), has(ModBlocks.OCHRE_YELLOW_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.RED_WHITE_PEONY, 4)
                .requires(ModBlocks.WHITE_PEONY)
                .requires(ModBlocks.RED_PEONY)
                .requires(ModBlocks.PURPLE_PEONY)
                .requires(ModBlocks.YELLOW_PEONY)
                .unlockedBy(getHasName(ModBlocks.WHITE_PEONY), has(ModBlocks.WHITE_PEONY))
                .unlockedBy(getHasName(ModBlocks.RED_PEONY), has(ModBlocks.RED_PEONY))
                .unlockedBy(getHasName(ModBlocks.PURPLE_PEONY), has(ModBlocks.PURPLE_PEONY))
                .unlockedBy(getHasName(ModBlocks.YELLOW_PEONY), has(ModBlocks.YELLOW_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.PINK_WHITE_PEONY, 4)
                .requires(ModBlocks.PEONY)
                .requires(ModBlocks.WHITE_PEONY)
                .requires(ModBlocks.PURPLE_PEONY)
                .requires(ModBlocks.YELLOW_PEONY)
                .unlockedBy(getHasName(ModBlocks.PEONY), has(ModBlocks.PEONY))
                .unlockedBy(getHasName(ModBlocks.WHITE_PEONY), has(ModBlocks.WHITE_PEONY))
                .unlockedBy(getHasName(ModBlocks.PURPLE_PEONY), has(ModBlocks.PURPLE_PEONY))
                .unlockedBy(getHasName(ModBlocks.YELLOW_PEONY), has(ModBlocks.YELLOW_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.YELLOW_WHITE_PEONY, 4)
                .requires(ModBlocks.PEONY)
                .requires(ModBlocks.RED_PEONY)
                .requires(ModBlocks.WHITE_PEONY)
                .requires(ModBlocks.YELLOW_PEONY)
                .unlockedBy(getHasName(ModBlocks.PEONY), has(ModBlocks.PEONY))
                .unlockedBy(getHasName(ModBlocks.RED_PEONY), has(ModBlocks.RED_PEONY))
                .unlockedBy(getHasName(ModBlocks.WHITE_PEONY), has(ModBlocks.WHITE_PEONY))
                .unlockedBy(getHasName(ModBlocks.YELLOW_PEONY), has(ModBlocks.YELLOW_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.PURPLE_WHITE_PEONY, 4)
                .requires(ModBlocks.PEONY)
                .requires(ModBlocks.RED_PEONY)
                .requires(ModBlocks.PURPLE_PEONY)
                .requires(ModBlocks.WHITE_PEONY)
                .unlockedBy(getHasName(ModBlocks.PEONY), has(ModBlocks.PEONY))
                .unlockedBy(getHasName(ModBlocks.RED_PEONY), has(ModBlocks.RED_PEONY))
                .unlockedBy(getHasName(ModBlocks.PURPLE_PEONY), has(ModBlocks.PURPLE_PEONY))
                .unlockedBy(getHasName(ModBlocks.WHITE_PEONY), has(ModBlocks.WHITE_PEONY))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.WU_HUA_LONG_YU_PEONY, 2)
                .requires(ModBlocks.VIOLET_PINK_PEONY)
                .requires(ModBlocks.WHITE_PEONY)
                .unlockedBy(getHasName(ModBlocks.VIOLET_PINK_PEONY), has(ModBlocks.VIOLET_PINK_PEONY))
                .unlockedBy(getHasName(ModBlocks.WHITE_PEONY), has(ModBlocks.WHITE_PEONY))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModBlocks.TWO_QIAO_PEONY, 2)
                .requires(ModBlocks.WEI_ZI_PEONY)
                .requires(ModBlocks.ZHAO_PINK_PEONY)
                .unlockedBy(getHasName(ModBlocks.WEI_ZI_PEONY), has(ModBlocks.WEI_ZI_PEONY))
                .unlockedBy(getHasName(ModBlocks.ZHAO_PINK_PEONY), has(ModBlocks.ZHAO_PINK_PEONY))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModBlocks.VERSICOLOR_PEONY)
                .pattern(" d ")
                .pattern("zly")
                .pattern(" w ")
                .define('y', ModBlocks.YAO_HUANG_PEONY)
                .define('w', ModBlocks.WEI_ZI_PEONY)
                .define('z', ModBlocks.ZHAO_PINK_PEONY)
                .define('d', ModBlocks.DOU_GREEN_PEONY)
                .define('l', ModBlocks.LUOYANG_RED_PEONY)
                .unlockedBy(getHasName(ModBlocks.YAO_HUANG_PEONY), has(ModBlocks.YAO_HUANG_PEONY))
                .unlockedBy(getHasName(ModBlocks.WEI_ZI_PEONY), has(ModBlocks.WEI_ZI_PEONY))
                .unlockedBy(getHasName(ModBlocks.ZHAO_PINK_PEONY), has(ModBlocks.ZHAO_PINK_PEONY))
                .unlockedBy(getHasName(ModBlocks.DOU_GREEN_PEONY), has(ModBlocks.DOU_GREEN_PEONY))
                .unlockedBy(getHasName(ModBlocks.LUOYANG_RED_PEONY), has(ModBlocks.LUOYANG_RED_PEONY))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModBlocks.CRAPE_MYRTLE, 2)
                .requires(ModBlocks.CRAPE_MYRTLE_SAPLING, 2)
                .unlockedBy(getHasName(ModBlocks.CRAPE_MYRTLE_SAPLING), has(ModBlocks.CRAPE_MYRTLE_SAPLING))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.CRAPE_MYRTLE_SAPLING, 2)
                .requires(ModBlocks.CRAPE_MYRTLE, 2)
                .unlockedBy(getHasName(ModBlocks.CRAPE_MYRTLE), has(ModBlocks.CRAPE_MYRTLE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.RED_CRAPE_MYRTLE, 2)
                .requires(ModBlocks.RED_CRAPE_MYRTLE_SAPLING, 2)
                .unlockedBy(getHasName(ModBlocks.RED_CRAPE_MYRTLE_SAPLING), has(ModBlocks.RED_CRAPE_MYRTLE_SAPLING))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.RED_CRAPE_MYRTLE_SAPLING, 2)
                .requires(ModBlocks.RED_CRAPE_MYRTLE, 2)
                .unlockedBy(getHasName(ModBlocks.RED_CRAPE_MYRTLE), has(ModBlocks.RED_CRAPE_MYRTLE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.PINK_CRAPE_MYRTLE, 2)
                .requires(ModBlocks.PINK_CRAPE_MYRTLE_SAPLING, 2)
                .unlockedBy(getHasName(ModBlocks.PINK_CRAPE_MYRTLE_SAPLING), has(ModBlocks.PINK_CRAPE_MYRTLE_SAPLING))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.PINK_CRAPE_MYRTLE_SAPLING, 2)
                .requires(ModBlocks.PINK_CRAPE_MYRTLE, 2)
                .unlockedBy(getHasName(ModBlocks.PINK_CRAPE_MYRTLE), has(ModBlocks.PINK_CRAPE_MYRTLE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.WHITE_CRAPE_MYRTLE, 2)
                .requires(ModBlocks.WHITE_CRAPE_MYRTLE_SAPLING, 2)
                .unlockedBy(getHasName(ModBlocks.WHITE_CRAPE_MYRTLE_SAPLING), has(ModBlocks.WHITE_CRAPE_MYRTLE_SAPLING))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.WHITE_CRAPE_MYRTLE_SAPLING, 2)
                .requires(ModBlocks.WHITE_CRAPE_MYRTLE, 2)
                .unlockedBy(getHasName(ModBlocks.WHITE_CRAPE_MYRTLE), has(ModBlocks.WHITE_CRAPE_MYRTLE))
                .save(this.output);

        shapeless(RecipeCategory.MISC, Items.RED_DYE)
                .requires(ModTags.Items.RED_DYE)
                .group("red_dye")
                .unlockedBy("has_red_dye_item", has(ModTags.Items.RED_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "red_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.PINK_DYE)
                .requires(ModTags.Items.PINK_DYE)
                .group("pink_dye")
                .unlockedBy("has_pink_dye_item", has(ModTags.Items.PINK_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "pink_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.WHITE_DYE)
                .requires(ModTags.Items.WHITE_DYE)
                .group("white_dye")
                .unlockedBy("has_white_dye_item", has(ModTags.Items.WHITE_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "white_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.YELLOW_DYE)
                .requires(ModTags.Items.YELLOW_DYE)
                .group("yellow_dye")
                .unlockedBy("has_yellow_dye_item", has(ModTags.Items.YELLOW_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "yellow_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.ORANGE_DYE)
                .requires(ModTags.Items.ORANGE_DYE)
                .group("orange_dye")
                .unlockedBy("has_orange_dye_item", has(ModTags.Items.ORANGE_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "orange_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.PURPLE_DYE)
                .requires(ModTags.Items.PURPLE_DYE)
                .group("purple_dye")
                .unlockedBy("has_purple_dye_item", has(ModTags.Items.PURPLE_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "purple_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.MAGENTA_DYE)
                .requires(ModTags.Items.MAGENTA_DYE)
                .group("purple_dye")
                .unlockedBy("has_magenta_dye_item", has(ModTags.Items.MAGENTA_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "magenta_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.LIME_DYE)
                .requires(ModTags.Items.LIME_DYE)
                .group("lime_dye")
                .unlockedBy("has_lime_dye_item", has(ModTags.Items.LIME_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "lime_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.GREEN_DYE)
                .requires(ModTags.Items.GREEN_DYE)
                .group("green_dye")
                .unlockedBy("has_green_dye_item", has(ModTags.Items.GREEN_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "green_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.LIGHT_BLUE_DYE)
                .requires(ModTags.Items.LIGHT_BLUE_DYE)
                .group("light_blue_dye")
                .unlockedBy("has_light_blue_dye_item", has(ModTags.Items.LIGHT_BLUE_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "light_blue_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.BLUE_DYE)
                .requires(ModTags.Items.BLUE_DYE)
                .group("blue_dye")
                .unlockedBy("has_blue_dye_item", has(ModTags.Items.BLUE_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "blue_dye_from_flowers");
        shapeless(RecipeCategory.MISC, Items.BLACK_DYE)
                .requires(ModTags.Items.BLACK_DYE)
                .group("black_dye")
                .unlockedBy("has_black_dye_item", has(ModTags.Items.BLACK_DYE))
                .save(this.output, OrnPlants.MODID + ":" + "black_dye_from_flowers");

        shapeless(RecipeCategory.FOOD, ModItems.BAMBOO_SHOOTS_SOUP)
                .requires(ModItems.PEELED_BAMBOO_SHOOTS)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModItems.PEELED_BAMBOO_SHOOTS), has(ModItems.PEELED_BAMBOO_SHOOTS))
                .save(this.output);
        shapeless(RecipeCategory.FOOD, ModItems.LOTUS_ROOT_SOUP)
                .requires(ModItems.LOTUS_ROOT)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModItems.LOTUS_ROOT), has(ModItems.LOTUS_ROOT))
                .save(this.output);
        shapeless(RecipeCategory.FOOD, ModItems.LOTUS_SEED, 5)
                .requires(ModItems.LOTUS_SEED_POD)
                .unlockedBy(getHasName(ModItems.LOTUS_SEED_POD), has(ModItems.LOTUS_SEED_POD))
                .save(this.output);
        shapeless(RecipeCategory.FOOD, ModItems.LOTUS_SEED_SOUP)
                .requires(ModItems.LOTUS_SEED, 5)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModItems.LOTUS_SEED), has(ModItems.LOTUS_SEED))
                .save(this.output);
        shapeless(RecipeCategory.FOOD, ModItems.MUXUE_SOUP)
                .requires(ModItems.MUXUE_GRASS_BALE, 2)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModItems.MUXUE_GRASS_BALE), has(ModItems.MUXUE_GRASS_BALE))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModItems.MUXUE_GRASS_BALE)
                .requires(ModBlocks.MUXUE_GRASS, 4)
                .unlockedBy(getHasName(ModBlocks.MUXUE_GRASS), has(ModBlocks.MUXUE_GRASS))
                .save(this.output, OrnPlants.MODID + ":" + "muxue_grass_bale_from_muxue_grass");
        shapeless(RecipeCategory.MISC, ModItems.MUXUE_GRASS_BALE)
                .requires(ModBlocks.TALL_MUXUE_GRASS, 2)
                .unlockedBy(getHasName(ModBlocks.TALL_MUXUE_GRASS), has(ModBlocks.TALL_MUXUE_GRASS))
                .save(this.output, OrnPlants.MODID + ":" + "muxue_grass_bale_from_tall_muxue_grass");

        shaped(RecipeCategory.MISC, ModItems.MEI_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', CommonTags.Items.MEI_LEAVES)
                .unlockedBy("has_mei_leaves", has(CommonTags.Items.MEI_LEAVES))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.MEI_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', CommonTags.Items.WEEPING_MEI)
                .unlockedBy("has_weeping_mei", has(CommonTags.Items.WEEPING_MEI))
                .save(this.output, OrnPlants.MODID + ":" + "mei_xiangnang_from_weeping_mei");
        shaped(RecipeCategory.MISC, ModItems.OSMANTHUS_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', CommonTags.Items.OSMANTHUS_LEAVES)
                .unlockedBy("has_osmanthus_leaves", has(CommonTags.Items.OSMANTHUS_LEAVES))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.CYMBIDIUM_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', CommonTags.Items.CYMBIDIUM)
                .unlockedBy("has_cymbidium", has(CommonTags.Items.CYMBIDIUM))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.WINTERSWEET_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', ModBlocks.WINTERSWEET)
                .unlockedBy("has_wintersweet", has(ModBlocks.WINTERSWEET))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.LILAC_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', Items.LILAC)
                .unlockedBy("has_lilac", has(Items.LILAC))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.CHINESE_ROSE_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', CommonTags.Items.CHINESE_ROSE)
                .unlockedBy("has_chinese_rose", has(CommonTags.Items.CHINESE_ROSE))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.RUGOSA_ROSE_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', Items.ROSE_BUSH)
                .unlockedBy("has_rose_bush", has(Items.ROSE_BUSH))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.APRICOT_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', CommonTags.Items.APRICOT_LEAVES)
                .unlockedBy("has_apricot_leaves", has(CommonTags.Items.APRICOT_LEAVES))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.PEACH_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', CommonTags.Items.PEACH_LEAVES)
                .unlockedBy("has_peach_leaves", has(CommonTags.Items.PEACH_LEAVES))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.PEAR_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', ModBlocks.PEAR_LEAVES)
                .unlockedBy("has_pear_leaves", has(ModBlocks.PEAR_LEAVES))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.LOTUS_XIANGNANG)
                .pattern(" # ")
                .pattern("#*#")
                .pattern(" # ")
                .define('#', Items.STRING)
                .define('*', CommonTags.Items.LOTUS)
                .unlockedBy("has_lotus", has(CommonTags.Items.LOTUS))
                .save(this.output);

        shaped(RecipeCategory.MISC, ModItems.PEACH_WOODEN_SWORD)
                .define('#', ModTags.Items.PEACH_LOGS)
                .define('/', Items.STICK)
                .pattern("#")
                .pattern("#")
                .pattern("/")
                .unlockedBy("has_peach_logs", has(ModTags.Items.PEACH_LOGS))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.CAMPHOR_WOODEN_SWORD)
                .define('#', ModTags.Items.CAMPHOR_LOGS)
                .define('/', Items.STICK)
                .pattern("#")
                .pattern("#")
                .pattern("/")
                .unlockedBy("has_camphor_logs", has(ModTags.Items.CAMPHOR_LOGS))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.CHINESE_PARASOL_WOODEN_SWORD)
                .define('#', ModTags.Items.CHINESE_PARASOL_LOGS)
                .define('/', Items.STICK)
                .pattern("#")
                .pattern("#")
                .pattern("/")
                .unlockedBy("has_chinese_parasol_logs", has(ModTags.Items.CHINESE_PARASOL_LOGS))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.ZIYING_SWORD)
                .define('#', ModTags.Items.ZIYING_TOOL_MATERIALS)
                .define('/', Items.STICK)
                .pattern("#")
                .pattern("#")
                .pattern("/")
                .unlockedBy(getHasName(ModItems.ZIYING_BEAD), has(ModTags.Items.ZIYING_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.SUYU_SWORD)
                .define('#', ModTags.Items.SUYU_TOOL_MATERIALS)
                .define('/', Items.STICK)
                .pattern("#")
                .pattern("#")
                .pattern("/")
                .unlockedBy(getHasName(ModItems.SUYU_BEAD), has(ModTags.Items.SUYU_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.ZIYU_YUANYANG_SWORD)
                .define('#', ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS)
                .define('/', Items.STICK)
                .pattern("#")
                .pattern("#")
                .pattern("/")
                .unlockedBy(getHasName(ModItems.ZIYU_YUANYANG_BEAD), has(ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.ZIYING_SPEAR)
                .define('#', ModTags.Items.ZIYING_TOOL_MATERIALS)
                .define('/', Items.STICK)
                .pattern("  #")
                .pattern(" / ")
                .pattern("/  ")
                .unlockedBy(getHasName(ModItems.ZIYING_BEAD), has(ModTags.Items.ZIYING_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.SUYU_SPEAR)
                .define('#', ModTags.Items.SUYU_TOOL_MATERIALS)
                .define('/', Items.STICK)
                .pattern("  #")
                .pattern(" / ")
                .pattern("/  ")
                .unlockedBy(getHasName(ModItems.SUYU_BEAD), has(ModTags.Items.SUYU_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModItems.ZIYU_YUANYANG_SPEAR)
                .define('#', ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS)
                .define('/', Items.STICK)
                .pattern("  #")
                .pattern(" / ")
                .pattern("/  ")
                .unlockedBy(getHasName(ModItems.ZIYU_YUANYANG_BEAD), has(ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.ZIYING_AXE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.ZIYING_TOOL_MATERIALS)
                .pattern("XX")
                .pattern("X#")
                .pattern(" #")
                .unlockedBy(getHasName(ModItems.ZIYING_BEAD), has(ModTags.Items.ZIYING_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.SUYU_AXE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.SUYU_TOOL_MATERIALS)
                .pattern("XX")
                .pattern("X#")
                .pattern(" #")
                .unlockedBy(getHasName(ModItems.SUYU_BEAD), has(ModTags.Items.SUYU_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.ZIYU_YUANYANG_AXE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS)
                .pattern("XX")
                .pattern("X#")
                .pattern(" #")
                .unlockedBy(getHasName(ModItems.ZIYU_YUANYANG_BEAD), has(ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.ZIYING_PICKAXE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.ZIYING_TOOL_MATERIALS)
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .unlockedBy(getHasName(ModItems.ZIYING_BEAD), has(ModTags.Items.ZIYING_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.SUYU_PICKAXE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.SUYU_TOOL_MATERIALS)
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .unlockedBy(getHasName(ModItems.SUYU_BEAD), has(ModTags.Items.SUYU_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.ZIYU_YUANYANG_PICKAXE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS)
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .unlockedBy(getHasName(ModItems.ZIYU_YUANYANG_BEAD), has(ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.ZIYING_HOE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.ZIYING_TOOL_MATERIALS)
                .pattern("XX")
                .pattern(" #")
                .pattern(" #")
                .unlockedBy(getHasName(ModItems.ZIYING_BEAD), has(ModTags.Items.ZIYING_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.SUYU_HOE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.SUYU_TOOL_MATERIALS)
                .pattern("XX")
                .pattern(" #")
                .pattern(" #")
                .unlockedBy(getHasName(ModItems.SUYU_BEAD), has(ModTags.Items.SUYU_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.ZIYU_YUANYANG_HOE)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS)
                .pattern("XX")
                .pattern(" #")
                .pattern(" #")
                .unlockedBy(getHasName(ModItems.ZIYU_YUANYANG_BEAD), has(ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.ZIYING_SHOVEL)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.ZIYING_TOOL_MATERIALS)
                .pattern("X")
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(ModItems.ZIYING_BEAD), has(ModTags.Items.ZIYING_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.SUYU_SHOVEL)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.SUYU_TOOL_MATERIALS)
                .pattern("X")
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(ModItems.SUYU_BEAD), has(ModTags.Items.SUYU_TOOL_MATERIALS))
                .save(this.output);
        shaped(RecipeCategory.TOOLS, ModItems.ZIYU_YUANYANG_SHOVEL)
                .define('#', Items.STICK)
                .define('X', ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS)
                .pattern("X")
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(ModItems.ZIYU_YUANYANG_BEAD), has(ModTags.Items.ZIYU_YUANYANG_TOOL_MATERIALS))
                .save(this.output);

        shaped(RecipeCategory.MISC, ModBlocks.CLOUD_APRICOT_SAPLING)
                .pattern(" P ")
                .pattern("PCW")
                .pattern(" W ")
                .define('P', ModBlocks.PINK_APRICOT_SAPLING)
                .define('W', ModBlocks.WHITE_APRICOT_SAPLING)
                .define('C', ModItems.ZIYU_YUANYANG_BEAD)
                .unlockedBy(getHasName(ModBlocks.PINK_APRICOT_SAPLING), has(ModBlocks.PINK_APRICOT_SAPLING))
                .unlockedBy(getHasName(ModBlocks.WHITE_APRICOT_SAPLING), has(ModBlocks.WHITE_APRICOT_SAPLING))
                .unlockedBy(getHasName(ModItems.ZIYU_YUANYANG_BEAD), has(ModItems.ZIYU_YUANYANG_BEAD))
                .save(this.output);
        shaped(RecipeCategory.MISC, ModBlocks.IMMORTAL_PEACH_SAPLING)
                .pattern(" O ")
                .pattern("WCB")
                .pattern(" O ")
                .define('O', ModBlocks.ORNAMENTAL_PEACH_SAPLING)
                .define('W', ModBlocks.WILD_PEACH_SAPLING)
                .define('B', ModBlocks.WHITE_PEACH_SAPLING)
                .define('C', ModItems.ZIYU_YUANYANG_BEAD)
                .unlockedBy(getHasName(ModBlocks.ORNAMENTAL_PEACH_SAPLING), has(ModBlocks.ORNAMENTAL_PEACH_SAPLING))
                .unlockedBy(getHasName(ModBlocks.WILD_PEACH_SAPLING), has(ModBlocks.WILD_PEACH_SAPLING))
                .unlockedBy(getHasName(ModBlocks.WHITE_PEACH_SAPLING), has(ModBlocks.WHITE_PEACH_SAPLING))
                .unlockedBy(getHasName(ModItems.ZIYU_YUANYANG_BEAD), has(ModItems.ZIYU_YUANYANG_BEAD))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModItems.ZIYU_YUANYANG_BEAD)
                .requires(ModItems.ZIYING_BEAD)
                .requires(ModItems.SUYU_BEAD)
                .unlockedBy(getHasName(ModItems.ZIYING_BEAD), has(ModItems.ZIYING_BEAD))
                .unlockedBy(getHasName(ModItems.SUYU_BEAD), has(ModItems.SUYU_BEAD))
                .save(this.output);

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ZIYING_BEADLIGHT)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.ZIYING_BEAD)
                .unlockedBy(getHasName(ModItems.ZIYING_BEAD), has(ModItems.ZIYING_BEAD))
                .save(this.output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SUYU_BEADLIGHT)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.SUYU_BEAD)
                .unlockedBy(getHasName(ModItems.SUYU_BEAD), has(ModItems.SUYU_BEAD))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModItems.ZIYING_BEAD, 6)
                .requires(ModBlocks.ZIYING_BEADLIGHT)
                .unlockedBy(getHasName(ModBlocks.ZIYING_BEADLIGHT), has(ModBlocks.ZIYING_BEADLIGHT))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModItems.SUYU_BEAD, 6)
                .requires(ModBlocks.SUYU_BEADLIGHT)
                .unlockedBy(getHasName(ModBlocks.SUYU_BEADLIGHT), has(ModBlocks.SUYU_BEADLIGHT))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModBlocks.CRABAPPLE_PLATE)
                .requires(ModItems.CRABAPPLE, 3)
                .unlockedBy(getHasName(ModItems.CRABAPPLE), has(ModItems.CRABAPPLE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.GOLDEN_CRABAPPLE_PLATE)
                .requires(ModItems.GOLDEN_CRABAPPLE, 3)
                .unlockedBy(getHasName(ModItems.GOLDEN_CRABAPPLE), has(ModItems.GOLDEN_CRABAPPLE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.CLOUD_APRICOT_PLATE)
                .requires(ModItems.CLOUD_APRICOT, 4)
                .unlockedBy(getHasName(ModItems.CLOUD_APRICOT), has(ModItems.CLOUD_APRICOT))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.IMMORTAL_PEACH_PLATE)
                .requires(ModItems.IMMORTAL_PEACH, 4)
                .unlockedBy(getHasName(ModItems.IMMORTAL_PEACH), has(ModItems.IMMORTAL_PEACH))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.MEI_PLATE)
                .requires(ModItems.MEI, 4)
                .unlockedBy(getHasName(ModItems.MEI), has(ModItems.MEI))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModBlocks.GOLDEN_MEI_PLATE)
                .requires(ModItems.GOLDEN_MEI, 4)
                .unlockedBy(getHasName(ModItems.GOLDEN_MEI), has(ModItems.GOLDEN_MEI))
                .save(this.output);

        shapeless(RecipeCategory.MISC, ModItems.CRABAPPLE, 3)
                .requires(ModBlocks.CRABAPPLE_PLATE)
                .unlockedBy(getHasName(ModBlocks.CRABAPPLE_PLATE), has(ModBlocks.CRABAPPLE_PLATE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModItems.GOLDEN_CRABAPPLE, 3)
                .requires(ModBlocks.GOLDEN_CRABAPPLE_PLATE)
                .unlockedBy(getHasName(ModBlocks.GOLDEN_CRABAPPLE_PLATE), has(ModBlocks.GOLDEN_CRABAPPLE_PLATE))
                .save(this.output, OrnPlants.MODID + ":" + "golden_crabapple_from_golden_crabapple_plate");
        shapeless(RecipeCategory.MISC, ModItems.CLOUD_APRICOT, 4)
                .requires(ModBlocks.CLOUD_APRICOT_PLATE)
                .unlockedBy(getHasName(ModBlocks.CLOUD_APRICOT_PLATE), has(ModBlocks.CLOUD_APRICOT_PLATE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModItems.IMMORTAL_PEACH, 4)
                .requires(ModBlocks.IMMORTAL_PEACH_PLATE)
                .unlockedBy(getHasName(ModBlocks.IMMORTAL_PEACH_PLATE), has(ModBlocks.IMMORTAL_PEACH_PLATE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModItems.MEI, 4)
                .requires(ModBlocks.MEI_PLATE)
                .unlockedBy(getHasName(ModBlocks.MEI_PLATE), has(ModBlocks.MEI_PLATE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModItems.GOLDEN_MEI, 4)
                .requires(ModBlocks.GOLDEN_MEI_PLATE)
                .unlockedBy(getHasName(ModBlocks.GOLDEN_MEI_PLATE), has(ModBlocks.GOLDEN_MEI_PLATE))
                .save(this.output, OrnPlants.MODID + ":" + "golden_mei_from_golden_mei_plate");

        shapeless(RecipeCategory.MISC, ModBlocks.MUXUE_GRASS_BLOCK)
                .requires(ModItems.MUXUE_GRASS_BALE, 9)
                .unlockedBy(getHasName(ModItems.MUXUE_GRASS_BALE), has(ModItems.MUXUE_GRASS_BALE))
                .save(this.output);
        shapeless(RecipeCategory.MISC, ModItems.MUXUE_GRASS_BALE, 9)
                .requires(ModBlocks.MUXUE_GRASS_BLOCK)
                .unlockedBy(getHasName(ModBlocks.MUXUE_GRASS_BLOCK), has(ModBlocks.MUXUE_GRASS_BLOCK))
                .save(this.output, OrnPlants.MODID + ":" + "muxue_grass_bale_from_muxue_grass_block");
    }

    public static class Runner extends RecipeProvider.Runner {
        protected Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "mod_recipe";
        }
    }
}
