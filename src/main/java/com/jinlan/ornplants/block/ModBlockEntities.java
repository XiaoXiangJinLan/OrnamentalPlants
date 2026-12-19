package com.jinlan.ornplants.block;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.block.entity.ModHangingSignBlockEntity;
import com.jinlan.ornplants.block.entity.ModShelfBlockEntity;
import com.jinlan.ornplants.block.entity.ModSignBlockEntity;
import com.jinlan.ornplants.block.entity.xiangnang.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, OrnPlants.MODID);

    public static final Supplier<BlockEntityType<ModSignBlockEntity>> MOD_SIGN =
            BLOCK_ENTITIES.register("mod_sign", () ->
                    new BlockEntityType<>(ModSignBlockEntity::new,
                            ModBlocks.RED_MEI_SIGN.get(), ModBlocks.RED_MEI_WALL_SIGN.get(), ModBlocks.WHITE_MEI_SIGN.get(), ModBlocks.WHITE_MEI_WALL_SIGN.get(), ModBlocks.GREEN_CALYX_MEI_SIGN.get(), ModBlocks.GREEN_CALYX_MEI_WALL_SIGN.get(), ModBlocks.DOUBLE_PINK_MEI_SIGN.get(), ModBlocks.DOUBLE_PINK_MEI_WALL_SIGN.get(),
                            ModBlocks.CRABAPPLE_SIGN.get(), ModBlocks.CRABAPPLE_WALL_SIGN.get(),
                            ModBlocks.APRICOT_SIGN.get(), ModBlocks.APRICOT_WALL_SIGN.get(),
                            ModBlocks.PEACH_SIGN.get(), ModBlocks.PEACH_WALL_SIGN.get(),
                            ModBlocks.PEAR_SIGN.get(), ModBlocks.PEAR_WALL_SIGN.get(),
                            ModBlocks.PURPLE_LEAF_PLUM_SIGN.get(), ModBlocks.PURPLE_LEAF_PLUM_WALL_SIGN.get(),
                            ModBlocks.OSMANTHUS_SIGN.get(), ModBlocks.OSMANTHUS_WALL_SIGN.get(),
                            ModBlocks.GINKGO_SIGN.get(), ModBlocks.GINKGO_WALL_SIGN.get(),
                            ModBlocks.CHINESE_PARASOL_SIGN.get(), ModBlocks.CHINESE_PARASOL_WALL_SIGN.get(),
                            ModBlocks.SWEETGUM_SIGN.get(), ModBlocks.SWEETGUM_WALL_SIGN.get(),
                            ModBlocks.CAMPHOR_SIGN.get(), ModBlocks.CAMPHOR_WALL_SIGN.get(),
                            ModBlocks.DOVE_TREE_SIGN.get(), ModBlocks.DOVE_TREE_WALL_SIGN.get(),
                            ModBlocks.CHINABERRY_SIGN.get(), ModBlocks.CHINABERRY_WALL_SIGN.get(),
                            ModBlocks.DESERT_POPLAR_SIGN.get(), ModBlocks.DESERT_POPLAR_WALL_SIGN.get(),
                            ModBlocks.CRAPE_MYRTLE_SIGN.get(), ModBlocks.CRAPE_MYRTLE_WALL_SIGN.get()));

    public static final Supplier<BlockEntityType<ModHangingSignBlockEntity>> MOD_HANGING_SIGN =
            BLOCK_ENTITIES.register("mod_hanging_sign", () ->
                    new BlockEntityType<>(ModHangingSignBlockEntity::new,
                            ModBlocks.RED_MEI_HANGING_SIGN.get(), ModBlocks.RED_MEI_WALL_HANGING_SIGN.get(), ModBlocks.WHITE_MEI_HANGING_SIGN.get(), ModBlocks.WHITE_MEI_WALL_HANGING_SIGN.get(), ModBlocks.GREEN_CALYX_MEI_HANGING_SIGN.get(), ModBlocks.GREEN_CALYX_MEI_WALL_HANGING_SIGN.get(), ModBlocks.DOUBLE_PINK_MEI_HANGING_SIGN.get(), ModBlocks.DOUBLE_PINK_MEI_WALL_HANGING_SIGN.get(),
                            ModBlocks.CRABAPPLE_HANGING_SIGN.get(), ModBlocks.CRABAPPLE_WALL_HANGING_SIGN.get(),
                            ModBlocks.APRICOT_HANGING_SIGN.get(), ModBlocks.APRICOT_WALL_HANGING_SIGN.get(),
                            ModBlocks.PEACH_HANGING_SIGN.get(), ModBlocks.PEACH_WALL_HANGING_SIGN.get(),
                            ModBlocks.PEAR_HANGING_SIGN.get(), ModBlocks.PEAR_WALL_HANGING_SIGN.get(),
                            ModBlocks.PURPLE_LEAF_PLUM_HANGING_SIGN.get(), ModBlocks.PURPLE_LEAF_PLUM_WALL_HANGING_SIGN.get(),
                            ModBlocks.OSMANTHUS_HANGING_SIGN.get(), ModBlocks.OSMANTHUS_WALL_HANGING_SIGN.get(),
                            ModBlocks.GINKGO_HANGING_SIGN.get(), ModBlocks.GINKGO_WALL_HANGING_SIGN.get(),
                            ModBlocks.CHINESE_PARASOL_HANGING_SIGN.get(), ModBlocks.CHINESE_PARASOL_WALL_HANGING_SIGN.get(),
                            ModBlocks.SWEETGUM_HANGING_SIGN.get(), ModBlocks.SWEETGUM_WALL_HANGING_SIGN.get(),
                            ModBlocks.CAMPHOR_HANGING_SIGN.get(), ModBlocks.CAMPHOR_WALL_HANGING_SIGN.get(),
                            ModBlocks.DOVE_TREE_HANGING_SIGN.get(), ModBlocks.DOVE_TREE_WALL_HANGING_SIGN.get(),
                            ModBlocks.CHINABERRY_HANGING_SIGN.get(), ModBlocks.CHINABERRY_WALL_HANGING_SIGN.get(),
                            ModBlocks.DESERT_POPLAR_HANGING_SIGN.get(), ModBlocks.DESERT_POPLAR_WALL_HANGING_SIGN.get(),
                            ModBlocks.CRAPE_MYRTLE_HANGING_SIGN.get(), ModBlocks.CRAPE_MYRTLE_WALL_HANGING_SIGN.get()));

    public static final Supplier<BlockEntityType<ModShelfBlockEntity>> MOD_SHELF =
            BLOCK_ENTITIES.register("mod_shelf", () ->
                    new BlockEntityType<>(ModShelfBlockEntity::new,
                            ModBlocks.RED_MEI_SHELF.get(), ModBlocks.WHITE_MEI_SHELF.get(), ModBlocks.GREEN_CALYX_MEI_SHELF.get(), ModBlocks.DOUBLE_PINK_MEI_SHELF.get(),
                            ModBlocks.CRABAPPLE_SHELF.get(), ModBlocks.APRICOT_SHELF.get(), ModBlocks.PEACH_SHELF.get(),
                            ModBlocks.PEAR_SHELF.get(), ModBlocks.PURPLE_LEAF_PLUM_SHELF.get(), ModBlocks.OSMANTHUS_SHELF.get(),
                            ModBlocks.GINKGO_SHELF.get(), ModBlocks.CHINESE_PARASOL_SHELF.get(), ModBlocks.SWEETGUM_SHELF.get(),
                            ModBlocks.CAMPHOR_SHELF.get(), ModBlocks.DOVE_TREE_SHELF.get(), ModBlocks.CHINABERRY_SHELF.get(),
                            ModBlocks.DESERT_POPLAR_SHELF.get(), ModBlocks.CRAPE_MYRTLE_SHELF.get()));

    public static final Supplier<BlockEntityType<MeiXiangnangBlockEntity>> MEI_XIANGNANG =
            BLOCK_ENTITIES.register("mei_xiangnang", () ->
                    new BlockEntityType<>(MeiXiangnangBlockEntity::new,
                            ModBlocks.MEI_XIANGNANG.get()));

    public static final Supplier<BlockEntityType<GuiXiangnangBlockEntity>> GUI_XIANGNANG =
            BLOCK_ENTITIES.register("gui_xiangnang", () ->
                    new BlockEntityType<>(GuiXiangnangBlockEntity::new,
                            ModBlocks.OSMANTHUS_XIANGNANG.get()));

    public static final Supplier<BlockEntityType<LanXiangnangBlockEntity>> LAN_XIANGNANG =
            BLOCK_ENTITIES.register("lan_xiangnang", () ->
                    new BlockEntityType<>(LanXiangnangBlockEntity::new,
                            ModBlocks.CYMBIDIUM_XIANGNANG.get()));

    public static final Supplier<BlockEntityType<LaMeiXiangnangBlockEntity>> LA_MEI_XIANGNANG =
            BLOCK_ENTITIES.register("la_mei_xiangnang", () ->
                    new BlockEntityType<>(LaMeiXiangnangBlockEntity::new,
                            ModBlocks.WINTERSWEET_XIANGNANG.get(), ModBlocks.LILAC_XIANGNANG.get()));

    public static final Supplier<BlockEntityType<TaoXiangnangBlockEntity>> TAO_XIANGNANG =
            BLOCK_ENTITIES.register("tao_xiangnang", () ->
                    new BlockEntityType<>(TaoXiangnangBlockEntity::new,
                            ModBlocks.PEACH_XIANGNANG.get(), ModBlocks.APRICOT_XIANGNANG.get(), ModBlocks.PEAR_XIANGNANG.get(), ModBlocks.LOTUS_XIANGNANG.get()));

    public static final Supplier<BlockEntityType<YueJiXiangnangBlockEntity>> YUE_JI_XIANGNANG =
            BLOCK_ENTITIES.register("yue_ji_xiangnang", () ->
                    new BlockEntityType<>(YueJiXiangnangBlockEntity::new,
                            ModBlocks.CHINESE_ROSE_XIANGNANG.get(), ModBlocks.RUGOSA_ROSE_XIANGNANG.get()));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
