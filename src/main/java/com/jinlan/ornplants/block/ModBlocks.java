package com.jinlan.ornplants.block;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.block.BambooBlocks.BlackBambooSaplingBlock;
import com.jinlan.ornplants.block.BambooBlocks.BlackBambooStalkBlock;
import com.jinlan.ornplants.block.BambooBlocks.MottledBambooSaplingBlock;
import com.jinlan.ornplants.block.BambooBlocks.MottledBambooStalkBlock;
import com.jinlan.ornplants.block.FlowerBlocks.*;
import com.jinlan.ornplants.block.LeavesBlocks.*;
import com.jinlan.ornplants.block.WaterPlantsBlock.MuxueGrassBlock;
import com.jinlan.ornplants.block.WaterPlantsBlock.TallMuxueGrassBlock;
import com.jinlan.ornplants.block.WeepingBlocks.*;
import com.jinlan.ornplants.block.foodBlock.*;
import com.jinlan.ornplants.block.saplingBlocks.*;
import com.jinlan.ornplants.block.tree.ModTreeGrower;
import com.jinlan.ornplants.block.xiangnangBlocks.*;
import com.jinlan.ornplants.init.ModParticleTypes;
import com.jinlan.ornplants.item.ModItems;
import com.jinlan.ornplants.util.ModBlockSetType;
import com.jinlan.ornplants.util.ModWoodTypes;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(OrnPlants.MODID);

    public static final DeferredBlock<Block> RED_MEI_LEAVES =
            registerBlock("red_mei_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.RED_MEI_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> WHITE_MEI_LEAVES =
            registerBlock("white_mei_leaves", p -> new WhiteMeiLeavesBlock(0.1F, ModParticleTypes.WHITE_MEI_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> PINK_MEI_LEAVES =
            registerBlock("pink_mei_leaves", p -> new PinkMeiLeavesBlock(0.1F, ModParticleTypes.PINK_MEI_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> GOLDEN_MEI_LEAVES =
            registerBlock("golden_mei_leaves", p -> new GoldenMeiLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, 0xFFFFD700), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.GOLD), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_LEAVES =
            registerBlock("green_calyx_mei_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.GREEN_CALYX_MEI_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.COLOR_LIGHT_GREEN), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_LEAVES =
            registerBlock("double_pink_mei_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.DOUBLE_PINK_MEI_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> DOUBLE_WHITE_MEI_LEAVES =
            registerBlock("double_white_mei_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.DOUBLE_WHITE_MEI_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> FLAVESCENS_MEI_LEAVES =
            registerBlock("flavescens_mei_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.FLAVESCENS_MEI_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.COLOR_YELLOW), true);
    public static final DeferredBlock<Block> VERSICOLOR_MEI_LEAVES =
            registerBlock("versicolor_mei_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.VERSICOLOR_MEI_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> UPRIGHT_CRABAPPLE_LEAVES =
            registerBlock("upright_crabapple_leaves", p -> new UprightCrabappleLeavesBlock(0.1F, ModParticleTypes.UPRIGHT_CRABAPPLE_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> WHITE_CRABAPPLE_LEAVES =
            registerBlock("white_crabapple_leaves", p -> new WhiteCrabappleLeavesBlock(0.1F, ModParticleTypes.WHITE_CRABAPPLE_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> GOLDEN_CRABAPPLE_LEAVES =
            registerBlock("golden_crabapple_leaves", p -> new GoldenCrabappleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, 0xFFFFD700), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.GOLD), true);
    public static final DeferredBlock<Block> WEEPING_CRABAPPLE_LEAVES =
            registerBlock("weeping_crabapple_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.WEEPING_CRABAPPLE_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.COLOR_MAGENTA), true);
    public static final DeferredBlock<Block> PINK_APRICOT_LEAVES =
            registerBlock("pink_apricot_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.PINK_APRICOT_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> WHITE_APRICOT_LEAVES =
            registerBlock("white_apricot_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.WHITE_APRICOT_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> CLOUD_APRICOT_LEAVES =
            registerBlock("cloud_apricot_leaves", p -> new CloudApricotLeavesBlock(0.1F, ModParticleTypes.CLOUD_APRICOT_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> ORNAMENTAL_PEACH_LEAVES =
            registerBlock("ornamental_peach_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.ORNAMENTAL_PEACH_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> WILD_PEACH_LEAVES =
            registerBlock("wild_peach_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.WILD_PEACH_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> WHITE_PEACH_LEAVES =
            registerBlock("white_peach_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.WHITE_PEACH_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> IMMORTAL_PEACH_LEAVES =
            registerBlock("immortal_peach_leaves", p -> new ImmortalPeachLeavesBlock(0.1F, ModParticleTypes.IMMORTAL_PEACH_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES), true);
    public static final DeferredBlock<Block> PEAR_LEAVES =
            registerBlock("pear_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.PEAR_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> TAIWAN_CHERRY_LEAVES =
            registerBlock("taiwan_cherry_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.TAIWAN_CHERRY_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> FLOWERING_PURPLE_LEAF_PLUM_LEAVES =
            registerBlock("flowering_purple_leaf_plum_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.FLOWERING_PURPLE_LEAF_PLUM_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_LEAVES =
            registerBlock("purple_leaf_plum_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ModParticleTypes.PURPLE_LEAF_PLUM_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_PURPLE), true);
    public static final DeferredBlock<Block> GOLDEN_OSMANTHUS_LEAVES =
            registerBlock("golden_osmanthus_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.GOLDEN_OSMANTHUS_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> ORANGE_OSMANTHUS_LEAVES =
            registerBlock("orange_osmanthus_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.ORANGE_OSMANTHUS_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> WHITE_OSMANTHUS_LEAVES =
            registerBlock("white_osmanthus_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.WHITE_OSMANTHUS_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> GOLDEN_GINKGO_LEAVES =
            registerBlock("golden_ginkgo_leaves", p -> new ModUntintedParticleLeavesBlock(0.05F, ModParticleTypes.GOLDEN_GINKGO_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.GOLD), true);
    public static final DeferredBlock<Block> GREEN_GINKGO_LEAVES =
            registerBlock("green_ginkgo_leaves", p -> new ModTintedParticleLeavesBlock(0, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> YELLOW_CHINESE_PARASOL_LEAVES =
            registerBlock("yellow_chinese_parasol_leaves", p -> new ModUntintedParticleLeavesBlock(0.025F, ModParticleTypes.YELLOW_CHINESE_PARASOL_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_YELLOW), true);
    public static final DeferredBlock<Block> GREEN_CHINESE_PARASOL_LEAVES =
            registerBlock("green_chinese_parasol_leaves", p -> new ModTintedParticleLeavesBlock(0, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> SWEETGUM_LEAVES =
            registerBlock("sweetgum_leaves", p -> new ModUntintedParticleLeavesBlock(0.05F, ModParticleTypes.SWEETGUM_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> CAMPHOR_LEAVES =
            registerBlock("camphor_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ModParticleTypes.CAMPHOR_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> NEW_CAMPHOR_LEAVES =
            registerBlock("new_camphor_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ModParticleTypes.CAMPHOR_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> DOVE_TREE_LEAVES =
            registerBlock("dove_tree_leaves", p -> new ModTintedParticleLeavesBlock(0, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> DOVE_TREE_BLOSSOM_LEAVES =
            registerBlock("dove_tree_blossom_leaves", p -> new ModUntintedParticleLeavesBlock(0.05F, ModParticleTypes.DOVE_TREE_BLOSSOM_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), true);
    public static final DeferredBlock<Block> CHINABERRY_LEAVES =
            registerBlock("chinaberry_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.CHINABERRY_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_YELLOW), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_LEAVES =
            registerBlock("desert_poplar_leaves", p -> new ModUntintedParticleLeavesBlock(0.025F, ModParticleTypes.DESERT_POPLAR_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.TERRACOTTA_PURPLE), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_LEAVES =
            registerBlock("crape_myrtle_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.CRAPE_MYRTLE_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_PURPLE), true);
    public static final DeferredBlock<Block> RED_CRAPE_MYRTLE_LEAVES =
            registerBlock("red_crape_myrtle_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.RED_CRAPE_MYRTLE_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_PURPLE), true);
    public static final DeferredBlock<Block> PINK_CRAPE_MYRTLE_LEAVES =
            registerBlock("pink_crape_myrtle_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.PINK_CRAPE_MYRTLE_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_PINK), true);
    public static final DeferredBlock<Block> WHITE_CRAPE_MYRTLE_LEAVES =
            registerBlock("white_crape_myrtle_leaves", p -> new ModUntintedParticleLeavesBlock(0.1F, ModParticleTypes.WHITE_CRAPE_MYRTLE_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> RED_AZALEA_LEAVES =
            registerBlock("red_azalea_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES).mapColor(MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> MAYING_RHODODENDRON_LEAVES =
            registerBlock("maying_rhododendron_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES).mapColor(MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> DEWDROP_RHODODENDRON_LEAVES =
            registerBlock("dewdrop_rhododendron_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> CHARMING_RHODODENDRON_LEAVES =
            registerBlock("charming_rhododendron_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES).mapColor(MapColor.COLOR_MAGENTA), true);
    public static final DeferredBlock<Block> GREAT_WHITE_RHODODENDRON_LEAVES =
            registerBlock("great_white_rhododendron_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> PURPLE_RHODODENDRON_LEAVES =
            registerBlock("purple_rhododendron_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES).mapColor(MapColor.COLOR_PURPLE), true);
    public static final DeferredBlock<Block> PINK_RHODODENDRON_LEAVES =
            registerBlock("pink_rhododendron_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES).mapColor(MapColor.COLOR_PINK), true);
    public static final DeferredBlock<Block> CHINESE_AZALEA_LEAVES =
            registerBlock("chinese_azalea_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES).mapColor(MapColor.COLOR_YELLOW), true);
    public static final DeferredBlock<Block> CAMELLIA_LEAVES =
            registerBlock("camellia_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ModParticleTypes.CAMELLIA_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES), true);
    public static final DeferredBlock<Block> WHITE_CAMELLIA_LEAVES =
            registerBlock("white_camellia_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ModParticleTypes.WHITE_CAMELLIA_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES), true);
    public static final DeferredBlock<Block> PINK_CAMELLIA_LEAVES =
            registerBlock("pink_camellia_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ModParticleTypes.PINK_CAMELLIA_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES), true);
    public static final DeferredBlock<Block> VERSICOLOR_CAMELLIA_LEAVES =
            registerBlock("versicolor_camellia_leaves", p -> new ModUntintedParticleLeavesBlock(0.01F, ModParticleTypes.VERSICOLOR_CAMELLIA_LEAVES.get(), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES), true);

    public static final DeferredBlock<Block> RED_WEEPING_MEI =
            registerBlock("red_weeping_mei", p -> new RedWeepingMeiBlock(p.mapColor(MapColor.COLOR_RED).noCollision().randomTicks().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_WEEPING_MEI_PLANT =
            registerBlock("red_weeping_mei_plant", p -> new RedWeepingMeiPlantBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> WHITE_WEEPING_MEI =
            registerBlock("white_weeping_mei", p -> new WhiteWeepingMeiBlock(p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_WEEPING_MEI_PLANT =
            registerBlock("white_weeping_mei_plant", p -> new WhiteWeepingMeiPlantBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> GREEN_WEEPING_MEI =
            registerBlock("green_weeping_mei", p -> new GreenWeepingMeiBlock(p.mapColor(MapColor.COLOR_LIGHT_GREEN).noCollision().randomTicks().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREEN_WEEPING_MEI_PLANT =
            registerBlock("green_weeping_mei_plant", p -> new GreenWeepingMeiPlantBlock(p.mapColor(MapColor.COLOR_LIGHT_GREEN).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> PINK_WEEPING_MEI =
            registerBlock("pink_weeping_mei", p -> new PinkWeepingMeiBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_WEEPING_MEI_PLANT =
            registerBlock("pink_weeping_mei_plant", p -> new PinkWeepingMeiPlantBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> VERSICOLOR_WEEPING_MEI =
            registerBlock("versicolor_weeping_mei", p -> new VersicolorWeepingMeiBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VERSICOLOR_WEEPING_MEI_PLANT =
            registerBlock("versicolor_weeping_mei_plant", p -> new VersicolorWeepingMeiPlantBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);

    public static final DeferredBlock<Block> WEEPING_CRABAPPLE =
            registerBlock("weeping_crabapple", p -> new WeepingCrabappleBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.CHERRY_LEAVES).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> HANGING_CRABAPPLE =
            registerBlock("hanging_crabapple", p -> new HangingCrabappleBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.CHERRY_LEAVES).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> HANGING_GOLDEN_CRABAPPLE =
            registerBlock("hanging_golden_crabapple", p -> new HangingCrabappleBlock(p.mapColor(MapColor.GOLD).noCollision().instabreak().sound(SoundType.CHERRY_LEAVES).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY).lightLevel(statex -> 10)), false);
    public static final DeferredBlock<Block> HANGING_CLOUD_APRICOT =
            registerBlock("hanging_cloud_apricot", p -> new HangingApricotBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> HANGING_IMMORTAL_PEACH =
            registerBlock("hanging_immortal_peach", p -> new HangingPeachBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> HANGING_MEI =
            registerBlock("hanging_mei", p -> new HangingMeiBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> HANGING_GOLDEN_MEI =
            registerBlock("hanging_golden_mei", p -> new HangingMeiBlock(p.mapColor(MapColor.GOLD).noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY).lightLevel(statex -> 10)), false);
    public static final DeferredBlock<Block> CRABAPPLE =
            registerBlock("crabapple", p -> new CrabappleBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.CHERRY_LEAVES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> GOLDEN_CRABAPPLE =
            registerBlock("golden_crabapple", p -> new GoldenCrabappleBlock(p.mapColor(MapColor.GOLD).noCollision().instabreak().sound(SoundType.CHERRY_LEAVES).pushReaction(PushReaction.DESTROY).lightLevel(statex -> 10)), false);
    public static final DeferredBlock<Block> CLOUD_APRICOT =
            registerBlock("cloud_apricot", p -> new ApricotBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> IMMORTAL_PEACH =
            registerBlock("immortal_peach", p -> new PeachBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> MEI =
            registerBlock("mei", p -> new MeiBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> GOLDEN_MEI =
            registerBlock("golden_mei", p -> new GoldenMeiBlock(p.mapColor(MapColor.GOLD).noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY).lightLevel(statex -> 10)), false);
    public static final DeferredBlock<Block> CRABAPPLE_PLATE =
            registerBlock("crabapple_plate", p -> new CrabapplePlateBlock(p.mapColor(MapColor.COLOR_RED).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_CRABAPPLE_PLATE =
            registerBlock("golden_crabapple_plate", p -> new GoldenCrabapplePlateBlock(p.mapColor(MapColor.GOLD).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY).lightLevel(statex -> 15)), true);
    public static final DeferredBlock<Block> CLOUD_APRICOT_PLATE =
            registerBlock("cloud_apricot_plate", p -> new ApricotPlateBlock(p.mapColor(MapColor.COLOR_PINK).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> IMMORTAL_PEACH_PLATE =
            registerBlock("immortal_peach_plate", p -> new PeachPlateBlock(p.mapColor(MapColor.COLOR_PINK).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> MEI_PLATE =
            registerBlock("mei_plate", p -> new MeiPlateBlock(p.mapColor(MapColor.PLANT).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_MEI_PLATE =
            registerBlock("golden_mei_plate", p -> new GoldenMeiPlateBlock(p.mapColor(MapColor.GOLD).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY).lightLevel(statex -> 15)), true);

    public static final DeferredBlock<Block> CHINESE_WISTERIA =
            registerBlock("chinese_wisteria", p -> new WisteriaBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CHINESE_WISTERIA_PLANT =
            registerBlock("chinese_wisteria_plant", p -> new WisteriaPlantBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> WHITE_CHINESE_WISTERIA =
            registerBlock("white_chinese_wisteria", p -> new WhiteWisteriaBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_CHINESE_WISTERIA_PLANT =
            registerBlock("white_chinese_wisteria_plant", p -> new WhiteWisteriaPlantBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> BLUE_CHINESE_WISTERIA =
            registerBlock("blue_chinese_wisteria", p -> new BlueWisteriaBlock(p.mapColor(MapColor.COLOR_BLUE).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> BLUE_CHINESE_WISTERIA_PLANT =
            registerBlock("blue_chinese_wisteria_plant", p -> new BlueWisteriaPlantBlock(p.mapColor(MapColor.COLOR_BLUE).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> RED_CHINESE_WISTERIA =
            registerBlock("red_chinese_wisteria", p -> new RedWisteriaBlock(p.mapColor(MapColor.COLOR_MAGENTA).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_CHINESE_WISTERIA_PLANT =
            registerBlock("red_chinese_wisteria_plant", p -> new RedWisteriaPlantBlock(p.mapColor(MapColor.COLOR_MAGENTA).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> NANJING_WISTERIA =
            registerBlock("nanjing_wisteria", p -> new NanjingWisteriaBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> NANJING_WISTERIA_PLANT =
            registerBlock("nanjing_wisteria_plant", p -> new NanjingWisteriaPlantBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.CAVE_VINES).pushReaction(PushReaction.DESTROY)), false);

    public static final DeferredBlock<Block> RED_MEI_LOG =
            registerBlock("red_mei_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_RED, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> WHITE_MEI_LOG =
            registerBlock("white_mei_log", RotatedPillarBlock::new, () -> logProperties(MapColor.SNOW, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_LOG =
            registerBlock("green_calyx_mei_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_LIGHT_GREEN, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_LOG =
            registerBlock("double_pink_mei_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_PINK, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> CRABAPPLE_LOG =
            registerBlock("crabapple_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_MAGENTA, MapColor.COLOR_GRAY), true);
    public static final DeferredBlock<Block> APRICOT_LOG =
            registerBlock("apricot_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_PINK, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> PEACH_LOG =
            registerBlock("peach_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_PINK, MapColor.WOOD), true);
    public static final DeferredBlock<Block> PEAR_LOG =
            registerBlock("pear_log", RotatedPillarBlock::new, () -> logProperties(MapColor.SNOW, MapColor.COLOR_BLACK), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_LOG =
            registerBlock("purple_leaf_plum_log", RotatedPillarBlock::new, () -> logProperties(MapColor.TERRACOTTA_PURPLE, MapColor.COLOR_PURPLE), true);
    public static final DeferredBlock<Block> OSMANTHUS_LOG =
            registerBlock("osmanthus_log", RotatedPillarBlock::new, () -> logProperties(MapColor.WOOD, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> GINKGO_LOG =
            registerBlock("ginkgo_log", RotatedPillarBlock::new, () -> logProperties(MapColor.GOLD, MapColor.COLOR_GRAY), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_LOG =
            registerBlock("chinese_parasol_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_GREEN, MapColor.COLOR_GREEN), true);
    public static final DeferredBlock<Block> SWEETGUM_LOG =
            registerBlock("sweetgum_log", RotatedPillarBlock::new, () -> logProperties(MapColor.TERRACOTTA_RED, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> CAMPHOR_LOG =
            registerBlock("camphor_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_LIGHT_GRAY, MapColor.COLOR_BLACK), true);
    public static final DeferredBlock<Block> DOVE_TREE_LOG =
            registerBlock("dove_tree_log", RotatedPillarBlock::new, () -> logProperties(MapColor.WOOD, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> CHINABERRY_LOG =
            registerBlock("chinaberry_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_RED, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_LOG =
            registerBlock("desert_poplar_log", RotatedPillarBlock::new, () -> logProperties(MapColor.WOOD, MapColor.COLOR_BROWN), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_LOG =
            registerBlock("crape_myrtle_log", RotatedPillarBlock::new, () -> logProperties(MapColor.WOOD, MapColor.WOOD), false);

    public static final DeferredBlock<Block> RED_MEI_WOOD =
            registerBlock("red_mei_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> WHITE_MEI_WOOD =
            registerBlock("white_mei_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_WOOD =
            registerBlock("green_calyx_mei_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_WOOD =
            registerBlock("double_pink_mei_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CRABAPPLE_WOOD =
            registerBlock("crabapple_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> APRICOT_WOOD =
            registerBlock("apricot_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PEACH_WOOD =
            registerBlock("peach_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PEAR_WOOD =
            registerBlock("pear_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_WOOD =
            registerBlock("purple_leaf_plum_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> OSMANTHUS_WOOD =
            registerBlock("osmanthus_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> GINKGO_WOOD =
            registerBlock("ginkgo_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_WOOD =
            registerBlock("chinese_parasol_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> SWEETGUM_WOOD =
            registerBlock("sweetgum_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CAMPHOR_WOOD =
            registerBlock("camphor_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DOVE_TREE_WOOD =
            registerBlock("dove_tree_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CHINABERRY_WOOD =
            registerBlock("chinaberry_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_WOOD =
            registerBlock("desert_poplar_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_WOOD =
            registerBlock("crape_myrtle_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), false);

    public static final DeferredBlock<Block> STRIPPED_RED_MEI_LOG =
            registerBlock("stripped_red_mei_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_RED, MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> STRIPPED_WHITE_MEI_LOG =
            registerBlock("stripped_white_mei_log", RotatedPillarBlock::new, () -> logProperties(MapColor.SNOW, MapColor.SNOW), true);
    public static final DeferredBlock<Block> STRIPPED_GREEN_CALYX_MEI_LOG =
            registerBlock("stripped_green_calyx_mei_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_LIGHT_GREEN, MapColor.COLOR_LIGHT_GREEN), true);
    public static final DeferredBlock<Block> STRIPPED_DOUBLE_PINK_MEI_LOG =
            registerBlock("stripped_double_pink_mei_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_PINK, MapColor.COLOR_PINK), true);
    public static final DeferredBlock<Block> STRIPPED_CRABAPPLE_LOG =
            registerBlock("stripped_crabapple_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_MAGENTA, MapColor.COLOR_MAGENTA), true);
    public static final DeferredBlock<Block> STRIPPED_APRICOT_LOG =
            registerBlock("stripped_apricot_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_PINK, MapColor.COLOR_PINK), true);
    public static final DeferredBlock<Block> STRIPPED_PEACH_LOG =
            registerBlock("stripped_peach_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_PINK, MapColor.COLOR_PINK), true);
    public static final DeferredBlock<Block> STRIPPED_PEAR_LOG =
            registerBlock("stripped_pear_log", RotatedPillarBlock::new, () -> logProperties(MapColor.SNOW, MapColor.SAND), true);
    public static final DeferredBlock<Block> STRIPPED_PURPLE_LEAF_PLUM_LOG =
            registerBlock("stripped_purple_leaf_plum_log", RotatedPillarBlock::new, () -> logProperties(MapColor.TERRACOTTA_PURPLE, MapColor.TERRACOTTA_PURPLE), true);
    public static final DeferredBlock<Block> STRIPPED_OSMANTHUS_LOG =
            registerBlock("stripped_osmanthus_log", RotatedPillarBlock::new, () -> logProperties(MapColor.WOOD, MapColor.WOOD), true);
    public static final DeferredBlock<Block> STRIPPED_GINKGO_LOG =
            registerBlock("stripped_ginkgo_log", RotatedPillarBlock::new, () -> logProperties(MapColor.GOLD, MapColor.GOLD), true);
    public static final DeferredBlock<Block> STRIPPED_CHINESE_PARASOL_LOG =
            registerBlock("stripped_chinese_parasol_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_GREEN, MapColor.COLOR_LIGHT_GREEN), true);
    public static final DeferredBlock<Block> STRIPPED_SWEETGUM_LOG =
            registerBlock("stripped_sweetgum_log", RotatedPillarBlock::new, () -> logProperties(MapColor.TERRACOTTA_RED, MapColor.COLOR_ORANGE), true);
    public static final DeferredBlock<Block> STRIPPED_CAMPHOR_LOG =
            registerBlock("stripped_camphor_log", RotatedPillarBlock::new, () -> logProperties(MapColor.WOOD, MapColor.WOOD), true);
    public static final DeferredBlock<Block> STRIPPED_DOVE_TREE_LOG =
            registerBlock("stripped_dove_tree_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_LIGHT_GRAY, MapColor.WOOD), true);
    public static final DeferredBlock<Block> STRIPPED_CHINABERRY_LOG =
            registerBlock("stripped_chinaberry_log", RotatedPillarBlock::new, () -> logProperties(MapColor.COLOR_RED, MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> STRIPPED_DESERT_POPLAR_LOG =
            registerBlock("stripped_desert_poplar_log", RotatedPillarBlock::new, () -> logProperties(MapColor.WOOD, MapColor.WOOD), true);

    public static final DeferredBlock<Block> STRIPPED_RED_MEI_WOOD =
            registerBlock("stripped_red_mei_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_WHITE_MEI_WOOD =
            registerBlock("stripped_white_mei_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.SNOW).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_GREEN_CALYX_MEI_WOOD =
            registerBlock("stripped_green_calyx_mei_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_DOUBLE_PINK_MEI_WOOD =
            registerBlock("stripped_double_pink_mei_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_CRABAPPLE_WOOD =
            registerBlock("stripped_crabapple_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_APRICOT_WOOD =
            registerBlock("stripped_apricot_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_PEACH_WOOD =
            registerBlock("stripped_peach_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_PEAR_WOOD =
            registerBlock("stripped_pear_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_PURPLE_LEAF_PLUM_WOOD =
            registerBlock("stripped_purple_leaf_plum_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_OSMANTHUS_WOOD =
            registerBlock("stripped_osmanthus_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_GINKGO_WOOD =
            registerBlock("stripped_ginkgo_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_CHINESE_PARASOL_WOOD =
            registerBlock("stripped_chinese_parasol_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_SWEETGUM_WOOD =
            registerBlock("stripped_sweetgum_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_CAMPHOR_WOOD =
            registerBlock("stripped_camphor_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_DOVE_TREE_WOOD =
            registerBlock("stripped_dove_tree_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_CHINABERRY_WOOD =
            registerBlock("stripped_chinaberry_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> STRIPPED_DESERT_POPLAR_WOOD =
            registerBlock("stripped_desert_poplar_wood", p -> new ModRotatedPillarBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()), true);

    public static final DeferredBlock<Block> RED_MEI_PLANKS =
            registerBlock("red_mei_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> WHITE_MEI_PLANKS =
            registerBlock("white_mei_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.SNOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_PLANKS =
            registerBlock("green_calyx_mei_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_PLANKS =
            registerBlock("double_pink_mei_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CRABAPPLE_PLANKS =
            registerBlock("crabapple_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> APRICOT_PLANKS =
            registerBlock("apricot_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PEACH_PLANKS =
            registerBlock("peach_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PEAR_PLANKS =
            registerBlock("pear_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_PLANKS =
            registerBlock("purple_leaf_plum_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> OSMANTHUS_PLANKS =
            registerBlock("osmanthus_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> GINKGO_PLANKS =
            registerBlock("ginkgo_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_PLANKS =
            registerBlock("chinese_parasol_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> SWEETGUM_PLANKS =
            registerBlock("sweetgum_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CAMPHOR_PLANKS =
            registerBlock("camphor_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DOVE_TREE_PLANKS =
            registerBlock("dove_tree_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CHINABERRY_PLANKS =
            registerBlock("chinaberry_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_PLANKS =
            registerBlock("desert_poplar_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_PLANKS =
            registerBlock("crape_myrtle_planks", p -> new ModPlanksBlock(p.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);

    public static final DeferredBlock<Block> RED_MEI_SHELF =
            registerBlock("red_mei_shelf" , p -> new ModShelfBlock(p.mapColor(RED_MEI_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> WHITE_MEI_SHELF =
            registerBlock("white_mei_shelf" , p -> new ModShelfBlock(p.mapColor(WHITE_MEI_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_SHELF =
            registerBlock("green_calyx_mei_shelf" , p -> new ModShelfBlock(p.mapColor(GREEN_CALYX_MEI_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_SHELF =
            registerBlock("double_pink_mei_shelf" , p -> new ModShelfBlock(p.mapColor(DOUBLE_PINK_MEI_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> CRABAPPLE_SHELF =
            registerBlock("crabapple_shelf" , p -> new ModShelfBlock(p.mapColor(CRABAPPLE_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> APRICOT_SHELF =
            registerBlock("apricot_shelf" , p -> new ModShelfBlock(p.mapColor(APRICOT_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> PEACH_SHELF =
            registerBlock("peach_shelf" , p -> new ModShelfBlock(p.mapColor(PEACH_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> PEAR_SHELF =
            registerBlock("pear_shelf" , p -> new ModShelfBlock(p.mapColor(PEAR_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_SHELF =
            registerBlock("purple_leaf_plum_shelf" , p -> new ModShelfBlock(p.mapColor(PURPLE_LEAF_PLUM_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> OSMANTHUS_SHELF =
            registerBlock("osmanthus_shelf" , p -> new ModShelfBlock(p.mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> GINKGO_SHELF =
            registerBlock("ginkgo_shelf" , p -> new ModShelfBlock(p.mapColor(GINKGO_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_SHELF =
            registerBlock("chinese_parasol_shelf" , p -> new ModShelfBlock(p.mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> SWEETGUM_SHELF =
            registerBlock("sweetgum_shelf" , p -> new ModShelfBlock(p.mapColor(SWEETGUM_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> CAMPHOR_SHELF =
            registerBlock("camphor_shelf" , p -> new ModShelfBlock(p.mapColor(CAMPHOR_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> DOVE_TREE_SHELF =
            registerBlock("dove_tree_shelf" , p -> new ModShelfBlock(p.mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> CHINABERRY_SHELF =
            registerBlock("chinaberry_shelf" , p -> new ModShelfBlock(p.mapColor(CHINABERRY_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_SHELF =
            registerBlock("desert_poplar_shelf" , p -> new ModShelfBlock(p.mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_SHELF =
            registerBlock("crape_myrtle_shelf" , p -> new ModShelfBlock(p.mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.SHELF)), true);

    public static final DeferredBlock<Block> RED_MEI_STAIRS =
            registerStair("red_mei_stairs", ModBlocks.RED_MEI_PLANKS);
    public static final DeferredBlock<Block> WHITE_MEI_STAIRS =
            registerStair("white_mei_stairs", ModBlocks.WHITE_MEI_PLANKS);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_STAIRS =
            registerStair("green_calyx_mei_stairs", ModBlocks.GREEN_CALYX_MEI_PLANKS);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_STAIRS =
            registerStair("double_pink_mei_stairs", ModBlocks.DOUBLE_PINK_MEI_PLANKS);
    public static final DeferredBlock<Block> CRABAPPLE_STAIRS =
            registerStair("crabapple_stairs", ModBlocks.CRABAPPLE_PLANKS);
    public static final DeferredBlock<Block> APRICOT_STAIRS =
            registerStair("apricot_stairs", ModBlocks.APRICOT_PLANKS);
    public static final DeferredBlock<Block> PEACH_STAIRS =
            registerStair("peach_stairs", ModBlocks.PEACH_PLANKS);
    public static final DeferredBlock<Block> PEAR_STAIRS =
            registerStair("pear_stairs", ModBlocks.PEAR_PLANKS);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_STAIRS =
            registerStair("purple_leaf_plum_stairs", ModBlocks.PURPLE_LEAF_PLUM_PLANKS);
    public static final DeferredBlock<Block> OSMANTHUS_STAIRS =
            registerStair("osmanthus_stairs", ModBlocks.OSMANTHUS_PLANKS);
    public static final DeferredBlock<Block> GINKGO_STAIRS =
            registerStair("ginkgo_stairs", ModBlocks.GINKGO_PLANKS);
    public static final DeferredBlock<Block> CHINESE_PARASOL_STAIRS =
            registerStair("chinese_parasol_stairs", ModBlocks.CHINESE_PARASOL_PLANKS);
    public static final DeferredBlock<Block> SWEETGUM_STAIRS =
            registerStair("sweetgum_stairs", ModBlocks.SWEETGUM_PLANKS);
    public static final DeferredBlock<Block> CAMPHOR_STAIRS =
            registerStair("camphor_stairs", ModBlocks.CAMPHOR_PLANKS);
    public static final DeferredBlock<Block> DOVE_TREE_STAIRS =
            registerStair("dove_tree_stairs", ModBlocks.DOVE_TREE_PLANKS);
    public static final DeferredBlock<Block> CHINABERRY_STAIRS =
            registerStair("chinaberry_stairs", ModBlocks.CHINABERRY_PLANKS);
    public static final DeferredBlock<Block> DESERT_POPLAR_STAIRS =
            registerStair("desert_poplar_stairs", ModBlocks.DESERT_POPLAR_PLANKS);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_STAIRS =
            registerStair("crape_myrtle_stairs", ModBlocks.CRAPE_MYRTLE_PLANKS);

    public static final DeferredBlock<Block> RED_MEI_SLAB =
            registerBlock("red_mei_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> WHITE_MEI_SLAB =
            registerBlock("white_mei_slab", p -> new ModSlabBlock(p.mapColor(MapColor.SNOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_SLAB =
            registerBlock("green_calyx_mei_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_SLAB =
            registerBlock("double_pink_mei_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CRABAPPLE_SLAB =
            registerBlock("crabapple_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> APRICOT_SLAB =
            registerBlock("apricot_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PEACH_SLAB =
            registerBlock("peach_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PEAR_SLAB =
            registerBlock("pear_slab", p -> new ModSlabBlock(p.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_SLAB =
            registerBlock("purple_leaf_plum_slab", p -> new ModSlabBlock(p.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> OSMANTHUS_SLAB =
            registerBlock("osmanthus_slab", p -> new ModSlabBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> GINKGO_SLAB =
            registerBlock("ginkgo_slab", p -> new ModSlabBlock(p.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_SLAB =
            registerBlock("chinese_parasol_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> SWEETGUM_SLAB =
            registerBlock("sweetgum_slab", p -> new ModSlabBlock(p.mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CAMPHOR_SLAB =
            registerBlock("camphor_slab", p -> new ModSlabBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DOVE_TREE_SLAB =
            registerBlock("dove_tree_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CHINABERRY_SLAB =
            registerBlock("chinaberry_slab", p -> new ModSlabBlock(p.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_SLAB =
            registerBlock("desert_poplar_slab", p -> new ModSlabBlock(p.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_SLAB =
            registerBlock("crape_myrtle_slab", p -> new ModSlabBlock(p.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()), true);

    public static final DeferredBlock<Block> RED_MEI_BUTTON =
            registerBlock("red_mei_button", p -> new ButtonBlock(ModBlockSetType.RED_MEI, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> WHITE_MEI_BUTTON =
            registerBlock("white_mei_button", p -> new ButtonBlock(ModBlockSetType.WHITE_MEI, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_BUTTON =
            registerBlock("green_calyx_mei_button", p -> new ButtonBlock(ModBlockSetType.GREEN_CALYX_MEI, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_BUTTON =
            registerBlock("double_pink_mei_button", p -> new ButtonBlock(ModBlockSetType.DOUBLE_PINK_MEI, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> CRABAPPLE_BUTTON =
            registerBlock("crabapple_button", p -> new ButtonBlock(ModBlockSetType.CRABAPPLE, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> APRICOT_BUTTON =
            registerBlock("apricot_button", p -> new ButtonBlock(ModBlockSetType.APRICOT, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> PEACH_BUTTON =
            registerBlock("peach_button", p -> new ButtonBlock(ModBlockSetType.PEACH, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> PEAR_BUTTON =
            registerBlock("pear_button", p -> new ButtonBlock(ModBlockSetType.PEAR, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_BUTTON =
            registerBlock("purple_leaf_plum_button", p -> new ButtonBlock(ModBlockSetType.PURPLE_LEAF_PLUM, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> OSMANTHUS_BUTTON =
            registerBlock("osmanthus_button", p -> new ButtonBlock(ModBlockSetType.OSMANTHUS, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> GINKGO_BUTTON =
            registerBlock("ginkgo_button", p -> new ButtonBlock(ModBlockSetType.GINKGO, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_BUTTON =
            registerBlock("chinese_parasol_button", p -> new ButtonBlock(ModBlockSetType.CHINESE_PARASOL, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> SWEETGUM_BUTTON =
            registerBlock("sweetgum_button", p -> new ButtonBlock(ModBlockSetType.SWEETGUM, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> CAMPHOR_BUTTON =
            registerBlock("camphor_button", p -> new ButtonBlock(ModBlockSetType.CAMPHOR, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> DOVE_TREE_BUTTON =
            registerBlock("dove_tree_button", p -> new ButtonBlock(ModBlockSetType.DOVE_TREE, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> CHINABERRY_BUTTON =
            registerBlock("chinaberry_button", p -> new ButtonBlock(ModBlockSetType.CHINABERRY, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> DESERT_POPLAR_BUTTON =
            registerBlock("desert_poplar_button", p -> new ButtonBlock(ModBlockSetType.DESERT_POPLAR, 30, p), ModBlocks::buttonProperties, true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_BUTTON =
            registerBlock("crape_myrtle_button", p -> new ButtonBlock(ModBlockSetType.CRAPE_MYRTLE, 30, p), ModBlocks::buttonProperties, true);

    public static final DeferredBlock<Block> RED_MEI_PRESSURE_PLATE =
            registerBlock("red_mei_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.RED_MEI, p.mapColor(RED_MEI_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_MEI_PRESSURE_PLATE =
            registerBlock("white_mei_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.WHITE_MEI, p.mapColor(WHITE_MEI_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_PRESSURE_PLATE =
            registerBlock("green_calyx_mei_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.GREEN_CALYX_MEI, p.mapColor(GREEN_CALYX_MEI_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_PRESSURE_PLATE =
            registerBlock("double_pink_mei_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.DOUBLE_PINK_MEI, p.mapColor(DOUBLE_PINK_MEI_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CRABAPPLE_PRESSURE_PLATE =
            registerBlock("crabapple_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.CRABAPPLE, p.mapColor(CRABAPPLE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> APRICOT_PRESSURE_PLATE =
            registerBlock("apricot_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.APRICOT, p.mapColor(APRICOT_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PEACH_PRESSURE_PLATE =
            registerBlock("peach_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.PEACH, p.mapColor(PEACH_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PEAR_PRESSURE_PLATE =
            registerBlock("pear_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.PEAR, p.mapColor(PEAR_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_PRESSURE_PLATE =
            registerBlock("purple_leaf_plum_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.PURPLE_LEAF_PLUM, p.mapColor(PURPLE_LEAF_PLUM_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> OSMANTHUS_PRESSURE_PLATE =
            registerBlock("osmanthus_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.OSMANTHUS, p.mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GINKGO_PRESSURE_PLATE =
            registerBlock("ginkgo_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.GINKGO, p.mapColor(GINKGO_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_PRESSURE_PLATE =
            registerBlock("chinese_parasol_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.CHINESE_PARASOL, p.mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> SWEETGUM_PRESSURE_PLATE =
            registerBlock("sweetgum_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.SWEETGUM, p.mapColor(SWEETGUM_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CAMPHOR_PRESSURE_PLATE =
            registerBlock("camphor_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.CAMPHOR, p.mapColor(CAMPHOR_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DOVE_TREE_PRESSURE_PLATE =
            registerBlock("dove_tree_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.DOVE_TREE, p.mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CHINABERRY_PRESSURE_PLATE =
            registerBlock("chinaberry_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.CHINABERRY, p.mapColor(CHINABERRY_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_PRESSURE_PLATE =
            registerBlock("desert_poplar_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.DESERT_POPLAR, p.mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_PRESSURE_PLATE =
            registerBlock("crape_myrtle_pressure_plate", p -> new PressurePlateBlock(ModBlockSetType.CRAPE_MYRTLE, p.mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);

    public static final DeferredBlock<Block> RED_MEI_FENCE =
            registerBlock("red_mei_fence" , p -> new ModFenceBlock(p.mapColor(RED_MEI_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> WHITE_MEI_FENCE =
            registerBlock("white_mei_fence" , p -> new ModFenceBlock(p.mapColor(WHITE_MEI_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_FENCE =
            registerBlock("green_calyx_mei_fence" , p -> new ModFenceBlock(p.mapColor(GREEN_CALYX_MEI_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_FENCE =
            registerBlock("double_pink_mei_fence" , p -> new ModFenceBlock(p.mapColor(DOUBLE_PINK_MEI_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> CRABAPPLE_FENCE =
            registerBlock("crabapple_fence" , p -> new ModFenceBlock(p.mapColor(CRABAPPLE_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> APRICOT_FENCE =
            registerBlock("apricot_fence" , p -> new ModFenceBlock(p.mapColor(APRICOT_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> PEACH_FENCE =
            registerBlock("peach_fence" , p -> new ModFenceBlock(p.mapColor(PEACH_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> PEAR_FENCE =
            registerBlock("pear_fence" , p -> new ModFenceBlock(p.mapColor(PEAR_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_FENCE =
            registerBlock("purple_leaf_plum_fence" , p -> new ModFenceBlock(p.mapColor(PURPLE_LEAF_PLUM_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> OSMANTHUS_FENCE =
            registerBlock("osmanthus_fence" , p -> new ModFenceBlock(p.mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> GINKGO_FENCE =
            registerBlock("ginkgo_fence" , p -> new ModFenceBlock(p.mapColor(GINKGO_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_FENCE =
            registerBlock("chinese_parasol_fence" , p -> new ModFenceBlock(p.mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> SWEETGUM_FENCE =
            registerBlock("sweetgum_fence" , p -> new ModFenceBlock(p.mapColor(SWEETGUM_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> CAMPHOR_FENCE =
            registerBlock("camphor_fence" , p -> new ModFenceBlock(p.mapColor(CAMPHOR_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> DOVE_TREE_FENCE =
            registerBlock("dove_tree_fence" , p -> new ModFenceBlock(p.mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> CHINABERRY_FENCE =
            registerBlock("chinaberry_fence" , p -> new ModFenceBlock(p.mapColor(CHINABERRY_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_FENCE =
            registerBlock("desert_poplar_fence" , p -> new ModFenceBlock(p.mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_FENCE =
            registerBlock("crape_myrtle_fence" , p -> new ModFenceBlock(p.mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava().sound(SoundType.WOOD)), true);

    public static final DeferredBlock<Block> RED_MEI_FENCE_GATE =
            registerBlock("red_mei_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.RED_MEI, p.mapColor(RED_MEI_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> WHITE_MEI_FENCE_GATE =
            registerBlock("white_mei_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.WHITE_MEI, p.mapColor(WHITE_MEI_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_FENCE_GATE =
            registerBlock("green_calyx_mei_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.GREEN_CALYX_MEI, p.mapColor(GREEN_CALYX_MEI_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_FENCE_GATE =
            registerBlock("double_pink_mei_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.DOUBLE_PINK_MEI, p.mapColor(DOUBLE_PINK_MEI_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> CRABAPPLE_FENCE_GATE =
            registerBlock("crabapple_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.CRABAPPLE, p.mapColor(CRABAPPLE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> APRICOT_FENCE_GATE =
            registerBlock("apricot_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.APRICOT, p.mapColor(APRICOT_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> PEACH_FENCE_GATE =
            registerBlock("peach_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.PEACH, p.mapColor(PEACH_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> PEAR_FENCE_GATE =
            registerBlock("pear_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.PEAR, p.mapColor(PEAR_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_FENCE_GATE =
            registerBlock("purple_leaf_plum_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.PURPLE_LEAF_PLUM, p.mapColor(PURPLE_LEAF_PLUM_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> OSMANTHUS_FENCE_GATE =
            registerBlock("osmanthus_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.OSMANTHUS, p.mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> GINKGO_FENCE_GATE =
            registerBlock("ginkgo_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.GINKGO, p.mapColor(GINKGO_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_FENCE_GATE =
            registerBlock("chinese_parasol_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.CHINESE_PARASOL, p.mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> SWEETGUM_FENCE_GATE =
            registerBlock("sweetgum_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.SWEETGUM, p.mapColor(SWEETGUM_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> CAMPHOR_FENCE_GATE =
            registerBlock("camphor_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.CAMPHOR, p.mapColor(CAMPHOR_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> DOVE_TREE_FENCE_GATE =
            registerBlock("dove_tree_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.DOVE_TREE, p.mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> CHINABERRY_FENCE_GATE =
            registerBlock("chinaberry_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.CHINABERRY, p.mapColor(CHINABERRY_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_FENCE_GATE =
            registerBlock("desert_poplar_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.DESERT_POPLAR, p.mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_FENCE_GATE =
            registerBlock("crape_myrtle_fence_gate", p -> new ModFenceGateBlock(ModWoodTypes.CRAPE_MYRTLE, p.mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava()), true);

    public static final DeferredBlock<Block> RED_MEI_DOOR =
            registerBlock("red_mei_door", p -> new DoorBlock(ModBlockSetType.RED_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(RED_MEI_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> WHITE_MEI_DOOR =
            registerBlock("white_mei_door", p -> new DoorBlock(ModBlockSetType.WHITE_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(WHITE_MEI_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_DOOR =
            registerBlock("green_calyx_mei_door", p -> new DoorBlock(ModBlockSetType.GREEN_CALYX_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(GREEN_CALYX_MEI_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_DOOR =
            registerBlock("double_pink_mei_door", p -> new DoorBlock(ModBlockSetType.DOUBLE_PINK_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DOUBLE_PINK_MEI_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> CRABAPPLE_DOOR =
            registerBlock("crabapple_door", p -> new DoorBlock(ModBlockSetType.CRABAPPLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(CRABAPPLE_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> APRICOT_DOOR =
            registerBlock("apricot_door", p -> new DoorBlock(ModBlockSetType.APRICOT, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(APRICOT_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> PEACH_DOOR =
            registerBlock("peach_door", p -> new DoorBlock(ModBlockSetType.PEACH, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(PEACH_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> PEAR_DOOR =
            registerBlock("pear_door", p -> new DoorBlock(ModBlockSetType.PEAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(PEAR_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_DOOR =
            registerBlock("purple_leaf_plum_door", p -> new DoorBlock(ModBlockSetType.PURPLE_LEAF_PLUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(PURPLE_LEAF_PLUM_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> OSMANTHUS_DOOR =
            registerBlock("osmanthus_door", p -> new DoorBlock(ModBlockSetType.OSMANTHUS, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> GINKGO_DOOR =
            registerBlock("ginkgo_door", p -> new DoorBlock(ModBlockSetType.GINKGO, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(GINKGO_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_DOOR =
            registerBlock("chinese_parasol_door", p -> new DoorBlock(ModBlockSetType.CHINESE_PARASOL, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> SWEETGUM_DOOR =
            registerBlock("sweetgum_door", p -> new DoorBlock(ModBlockSetType.SWEETGUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(SWEETGUM_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> CAMPHOR_DOOR =
            registerBlock("camphor_door", p -> new DoorBlock(ModBlockSetType.CAMPHOR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(CAMPHOR_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> DOVE_TREE_DOOR =
            registerBlock("dove_tree_door", p -> new DoorBlock(ModBlockSetType.DOVE_TREE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> CHINABERRY_DOOR =
            registerBlock("chinaberry_door", p -> new DoorBlock(ModBlockSetType.CHINABERRY, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(CHINABERRY_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_DOOR =
            registerBlock("desert_poplar_door", p -> new DoorBlock(ModBlockSetType.DESERT_POPLAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_DOOR =
            registerBlock("crape_myrtle_door", p -> new DoorBlock(ModBlockSetType.CRAPE_MYRTLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()), true);

    public static final DeferredBlock<Block> RED_MEI_TRAPDOOR =
            registerBlock("red_mei_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.RED_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> WHITE_MEI_TRAPDOOR =
            registerBlock("white_mei_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.WHITE_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.SNOW), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_TRAPDOOR =
            registerBlock("green_calyx_mei_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.GREEN_CALYX_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_LIGHT_GREEN), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_TRAPDOOR =
            registerBlock("double_pink_mei_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.DOUBLE_PINK_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_PINK), true);
    public static final DeferredBlock<Block> CRABAPPLE_TRAPDOOR =
            registerBlock("crabapple_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.CRABAPPLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_MAGENTA), true);
    public static final DeferredBlock<Block> APRICOT_TRAPDOOR =
            registerBlock("apricot_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.APRICOT, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_PINK), true);
    public static final DeferredBlock<Block> PEACH_TRAPDOOR =
            registerBlock("peach_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.PEACH, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_PINK), true);
    public static final DeferredBlock<Block> PEAR_TRAPDOOR =
            registerBlock("pear_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.PEAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.SAND), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_TRAPDOOR =
            registerBlock("purple_leaf_plum_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.PURPLE_LEAF_PLUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.TERRACOTTA_PURPLE), true);
    public static final DeferredBlock<Block> OSMANTHUS_TRAPDOOR =
            registerBlock("osmanthus_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.OSMANTHUS, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.WOOD), true);
    public static final DeferredBlock<Block> GINKGO_TRAPDOOR =
            registerBlock("ginkgo_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.GINKGO, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.GOLD), true);
    public static final DeferredBlock<Block> CHINESE_PARASOL_TRAPDOOR =
            registerBlock("chinese_parasol_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.CHINESE_PARASOL, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_GREEN), true);
    public static final DeferredBlock<Block> SWEETGUM_TRAPDOOR =
            registerBlock("sweetgum_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.SWEETGUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.TERRACOTTA_RED), true);
    public static final DeferredBlock<Block> CAMPHOR_TRAPDOOR =
            registerBlock("camphor_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.CAMPHOR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.WOOD), true);
    public static final DeferredBlock<Block> DOVE_TREE_TRAPDOOR =
            registerBlock("dove_tree_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.DOVE_TREE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_LIGHT_GRAY), true);
    public static final DeferredBlock<Block> CHINABERRY_TRAPDOOR =
            registerBlock("chinaberry_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.CHINABERRY, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.COLOR_RED), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_TRAPDOOR =
            registerBlock("desert_poplar_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.DESERT_POPLAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.WOOD), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_TRAPDOOR =
            registerBlock("crape_myrtle_trapdoor", p -> new TrapDoorBlock(ModBlockSetType.CRAPE_MYRTLE,p), () ->  BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(MapColor.SAND), true);

    public static final DeferredBlock<Block> RED_MEI_SIGN =
            registerBlock("red_mei_sign", p -> new ModStandingSignBlock(ModWoodTypes.RED_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.COLOR_RED), false);
    public static final DeferredBlock<Block> WHITE_MEI_SIGN =
            registerBlock("white_mei_sign", p -> new ModStandingSignBlock(ModWoodTypes.WHITE_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.SNOW), false);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_SIGN =
            registerBlock("green_calyx_mei_sign", p -> new ModStandingSignBlock(ModWoodTypes.GREEN_CALYX_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.COLOR_LIGHT_GREEN), false);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_SIGN =
            registerBlock("double_pink_mei_sign", p -> new ModStandingSignBlock(ModWoodTypes.DOUBLE_PINK_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.COLOR_PINK), false);
    public static final DeferredBlock<Block> CRABAPPLE_SIGN =
            registerBlock("crabapple_sign", p -> new ModStandingSignBlock(ModWoodTypes.CRABAPPLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.COLOR_MAGENTA), false);
    public static final DeferredBlock<Block> APRICOT_SIGN =
            registerBlock("apricot_sign", p -> new ModStandingSignBlock(ModWoodTypes.APRICOT, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.COLOR_PINK), false);
    public static final DeferredBlock<Block> PEACH_SIGN =
            registerBlock("peach_sign", p -> new ModStandingSignBlock(ModWoodTypes.PEACH, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.COLOR_PINK), false);
    public static final DeferredBlock<Block> PEAR_SIGN =
            registerBlock("pear_sign", p -> new ModStandingSignBlock(ModWoodTypes.PEAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.SAND), false);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_SIGN =
            registerBlock("purple_leaf_plum_sign", p -> new ModStandingSignBlock(ModWoodTypes.PURPLE_LEAF_PLUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.TERRACOTTA_PURPLE), false);
    public static final DeferredBlock<Block> OSMANTHUS_SIGN =
            registerBlock("osmanthus_sign", p -> new ModStandingSignBlock(ModWoodTypes.OSMANTHUS, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> GINKGO_SIGN =
            registerBlock("ginkgo_sign", p -> new ModStandingSignBlock(ModWoodTypes.GINKGO, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(GINKGO_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CHINESE_PARASOL_SIGN =
            registerBlock("chinese_parasol_sign", p -> new ModStandingSignBlock(ModWoodTypes.CHINESE_PARASOL, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> SWEETGUM_SIGN =
            registerBlock("sweetgum_sign", p -> new ModStandingSignBlock(ModWoodTypes.SWEETGUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(SWEETGUM_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CAMPHOR_SIGN =
            registerBlock("camphor_sign", p -> new ModStandingSignBlock(ModWoodTypes.CAMPHOR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(CAMPHOR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DOVE_TREE_SIGN =
            registerBlock("dove_tree_sign", p -> new ModStandingSignBlock(ModWoodTypes.DOVE_TREE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CHINABERRY_SIGN =
            registerBlock("chinaberry_sign", p -> new ModStandingSignBlock(ModWoodTypes.CHINABERRY, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(CHINABERRY_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DESERT_POPLAR_SIGN =
            registerBlock("desert_poplar_sign", p -> new ModStandingSignBlock(ModWoodTypes.DESERT_POPLAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_SIGN =
            registerBlock("crape_myrtle_sign", p -> new ModStandingSignBlock(ModWoodTypes.CRAPE_MYRTLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()), false);

    public static final DeferredBlock<Block> RED_MEI_WALL_SIGN =
            registerBlock("red_mei_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.RED_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(RED_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> WHITE_MEI_WALL_SIGN =
            registerBlock("white_mei_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.WHITE_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(WHITE_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_WALL_SIGN =
            registerBlock("green_calyx_mei_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.GREEN_CALYX_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(GREEN_CALYX_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_WALL_SIGN =
            registerBlock("double_pink_mei_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.DOUBLE_PINK_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DOUBLE_PINK_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CRABAPPLE_WALL_SIGN =
            registerBlock("crabapple_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.CRABAPPLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(CRABAPPLE_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> APRICOT_WALL_SIGN =
            registerBlock("apricot_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.APRICOT, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(APRICOT_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PEACH_WALL_SIGN =
            registerBlock("peach_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.PEACH, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(PEACH_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PEAR_WALL_SIGN =
            registerBlock("pear_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.PEAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(PEAR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_WALL_SIGN =
            registerBlock("purple_leaf_plum_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.PURPLE_LEAF_PLUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(PURPLE_LEAF_PLUM_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> OSMANTHUS_WALL_SIGN =
            registerBlock("osmanthus_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.OSMANTHUS, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> GINKGO_WALL_SIGN =
            registerBlock("ginkgo_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.GINKGO, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(GINKGO_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CHINESE_PARASOL_WALL_SIGN =
            registerBlock("chinese_parasol_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.CHINESE_PARASOL, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> SWEETGUM_WALL_SIGN =
            registerBlock("sweetgum_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.SWEETGUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(SWEETGUM_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CAMPHOR_WALL_SIGN =
            registerBlock("camphor_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.CAMPHOR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(CAMPHOR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DOVE_TREE_WALL_SIGN =
            registerBlock("dove_tree_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.DOVE_TREE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CHINABERRY_WALL_SIGN =
            registerBlock("chinaberry_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.CHINABERRY, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(CHINABERRY_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DESERT_POPLAR_WALL_SIGN =
            registerBlock("desert_poplar_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.DESERT_POPLAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_WALL_SIGN =
            registerBlock("crape_myrtle_wall_sign", p -> new ModWallSignBlock(ModWoodTypes.CRAPE_MYRTLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()), false);

    public static final DeferredBlock<Block> RED_MEI_HANGING_SIGN =
            registerBlock("red_mei_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.RED_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(RED_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> WHITE_MEI_HANGING_SIGN =
            registerBlock("white_mei_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.WHITE_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(WHITE_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_HANGING_SIGN =
            registerBlock("green_calyx_mei_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.GREEN_CALYX_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(GREEN_CALYX_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_HANGING_SIGN =
            registerBlock("double_pink_mei_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.DOUBLE_PINK_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DOUBLE_PINK_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CRABAPPLE_HANGING_SIGN =
            registerBlock("crabapple_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.CRABAPPLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(CRABAPPLE_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> APRICOT_HANGING_SIGN =
            registerBlock("apricot_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.APRICOT, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(APRICOT_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PEACH_HANGING_SIGN =
            registerBlock("peach_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.PEACH, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(PEACH_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PEAR_HANGING_SIGN =
            registerBlock("pear_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.PEAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(PEAR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_HANGING_SIGN =
            registerBlock("purple_leaf_plum_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.PURPLE_LEAF_PLUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(PURPLE_LEAF_PLUM_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> OSMANTHUS_HANGING_SIGN =
            registerBlock("osmanthus_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.OSMANTHUS, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> GINKGO_HANGING_SIGN =
            registerBlock("ginkgo_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.GINKGO, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(GINKGO_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CHINESE_PARASOL_HANGING_SIGN =
            registerBlock("chinese_parasol_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.CHINESE_PARASOL, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> SWEETGUM_HANGING_SIGN =
            registerBlock("sweetgum_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.SWEETGUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(SWEETGUM_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CAMPHOR_HANGING_SIGN =
            registerBlock("camphor_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.CAMPHOR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(CAMPHOR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DOVE_TREE_HANGING_SIGN =
            registerBlock("dove_tree_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.DOVE_TREE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CHINABERRY_HANGING_SIGN =
            registerBlock("chinaberry_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.CHINABERRY, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(CHINABERRY_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DESERT_POPLAR_HANGING_SIGN =
            registerBlock("desert_poplar_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.DESERT_POPLAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_HANGING_SIGN =
            registerBlock("crape_myrtle_hanging_sign", p -> new ModHangingSignBlock(ModWoodTypes.CRAPE_MYRTLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()), false);

    public static final DeferredBlock<Block> RED_MEI_WALL_HANGING_SIGN =
            registerBlock("red_mei_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.RED_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(RED_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> WHITE_MEI_WALL_HANGING_SIGN =
            registerBlock("white_mei_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.WHITE_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(WHITE_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_WALL_HANGING_SIGN =
            registerBlock("green_calyx_mei_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.GREEN_CALYX_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(GREEN_CALYX_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_WALL_HANGING_SIGN =
            registerBlock("double_pink_mei_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.DOUBLE_PINK_MEI, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DOUBLE_PINK_MEI_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CRABAPPLE_WALL_HANGING_SIGN =
            registerBlock("crabapple_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.CRABAPPLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(CRABAPPLE_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> APRICOT_WALL_HANGING_SIGN =
            registerBlock("apricot_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.APRICOT, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(APRICOT_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PEACH_WALL_HANGING_SIGN =
            registerBlock("peach_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.PEACH, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(PEACH_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PEAR_WALL_HANGING_SIGN =
            registerBlock("pear_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.PEAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(PEAR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_WALL_HANGING_SIGN =
            registerBlock("purple_leaf_plum_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.PURPLE_LEAF_PLUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(PURPLE_LEAF_PLUM_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> OSMANTHUS_WALL_HANGING_SIGN =
            registerBlock("osmanthus_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.OSMANTHUS, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(OSMANTHUS_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> GINKGO_WALL_HANGING_SIGN =
            registerBlock("ginkgo_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.GINKGO, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(GINKGO_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CHINESE_PARASOL_WALL_HANGING_SIGN =
            registerBlock("chinese_parasol_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.CHINESE_PARASOL, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(CHINESE_PARASOL_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> SWEETGUM_WALL_HANGING_SIGN =
            registerBlock("sweetgum_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.SWEETGUM, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(SWEETGUM_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CAMPHOR_WALL_HANGING_SIGN =
            registerBlock("camphor_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.CAMPHOR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(CAMPHOR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DOVE_TREE_WALL_HANGING_SIGN =
            registerBlock("dove_tree_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.DOVE_TREE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DOVE_TREE_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CHINABERRY_WALL_HANGING_SIGN =
            registerBlock("chinaberry_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.CHINABERRY, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(CHINABERRY_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> DESERT_POPLAR_WALL_HANGING_SIGN =
            registerBlock("desert_poplar_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.DESERT_POPLAR, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DESERT_POPLAR_PLANKS.get().defaultMapColor()), false);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_WALL_HANGING_SIGN =
            registerBlock("crape_myrtle_wall_hanging_sign", p -> new ModWallHangingSignBlock(ModWoodTypes.CRAPE_MYRTLE, p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(CRAPE_MYRTLE_PLANKS.get().defaultMapColor()), false);

    public static final DeferredBlock<Block> RED_MEI_SAPLING =
            registerBlock("red_mei_sapling", p -> new SaplingBlock(ModTreeGrower.RED_MEI, p.mapColor(MapColor.COLOR_RED).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_MEI_SAPLING =
            registerBlock("white_mei_sapling", p -> new SaplingBlock(ModTreeGrower.WHITE_MEI, p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_MEI_SAPLING =
            registerBlock("pink_mei_sapling", p -> new SaplingBlock(ModTreeGrower.PINK_MEI, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_MEI_SAPLING =
            registerBlock("golden_mei_sapling", p -> new DesertSaplingBlock(ModTreeGrower.GOLDEN_MEI, p.mapColor(MapColor.GOLD).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREEN_CALYX_MEI_SAPLING =
            registerBlock("green_calyx_mei_sapling", p -> new SaplingBlock(ModTreeGrower.GREEN_CALYX_MEI, p.mapColor(MapColor.COLOR_LIGHT_GREEN).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DOUBLE_PINK_MEI_SAPLING =
            registerBlock("double_pink_mei_sapling", p -> new SaplingBlock(ModTreeGrower.DOUBLE_PINK_MEI, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DOUBLE_WHITE_MEI_SAPLING =
            registerBlock("double_white_mei_sapling", p -> new SaplingBlock(ModTreeGrower.DOUBLE_WHITE_MEI, p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> FLAVESCENS_MEI_SAPLING =
            registerBlock("flavescens_mei_sapling", p -> new SaplingBlock(ModTreeGrower.FLAVESCENS_MEI, p.mapColor(MapColor.COLOR_YELLOW).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VERSICOLOR_MEI_SAPLING =
            registerBlock("versicolor_mei_sapling", p -> new SaplingBlock(ModTreeGrower.VERSICOLOR_MEI, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_WEEPING_MEI_SAPLING =
            registerBlock("red_weeping_mei_sapling", p -> new SaplingBlock(ModTreeGrower.RED_WEEPING_MEI, p.mapColor(MapColor.COLOR_RED).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_WEEPING_MEI_SAPLING =
            registerBlock("white_weeping_mei_sapling", p -> new SaplingBlock(ModTreeGrower.WHITE_WEEPING_MEI, p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREEN_WEEPING_MEI_SAPLING =
            registerBlock("green_weeping_mei_sapling", p -> new SaplingBlock(ModTreeGrower.GREEN_WEEPING_MEI, p.mapColor(MapColor.COLOR_LIGHT_GREEN).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_WEEPING_MEI_SAPLING =
            registerBlock("pink_weeping_mei_sapling", p -> new SaplingBlock(ModTreeGrower.PINK_WEEPING_MEI, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VERSICOLOR_WEEPING_MEI_SAPLING =
            registerBlock("versicolor_weeping_mei_sapling", p -> new SaplingBlock(ModTreeGrower.VERSICOLOR_WEEPING_MEI, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> UPRIGHT_CRABAPPLE_SAPLING =
            registerBlock("upright_crabapple_sapling", p -> new SaplingBlock(ModTreeGrower.UPRIGHT_CRABAPPLE, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_CRABAPPLE_SAPLING =
            registerBlock("white_crabapple_sapling", p -> new SaplingBlock(ModTreeGrower.WHITE_CRABAPPLE, p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_CRABAPPLE_SAPLING =
            registerBlock("golden_crabapple_sapling", p -> new DesertSaplingBlock(ModTreeGrower.GOLDEN_CRABAPPLE, p.mapColor(MapColor.GOLD).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WEEPING_CRABAPPLE_SAPLING =
            registerBlock("weeping_crabapple_sapling", p -> new SaplingBlock(ModTreeGrower.WEEPING_CRABAPPLE, p.mapColor(MapColor.COLOR_MAGENTA).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_APRICOT_SAPLING =
            registerBlock("pink_apricot_sapling", p -> new SaplingBlock(ModTreeGrower.PINK_APRICOT, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_APRICOT_SAPLING =
            registerBlock("white_apricot_sapling", p -> new SaplingBlock(ModTreeGrower.WHITE_APRICOT, p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CLOUD_APRICOT_SAPLING =
            registerBlock("cloud_apricot_sapling", p -> new SaplingBlock(ModTreeGrower.CLOUD_APRICOT, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> ORNAMENTAL_PEACH_SAPLING =
            registerBlock("ornamental_peach_sapling", p -> new SaplingBlock(ModTreeGrower.ORNAMENTAL_PEACH, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WILD_PEACH_SAPLING =
            registerBlock("wild_peach_sapling", p -> new SaplingBlock(ModTreeGrower.WILD_PEACH, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_PEACH_SAPLING =
            registerBlock("white_peach_sapling", p -> new SaplingBlock(ModTreeGrower.WHITE_PEACH, p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> IMMORTAL_PEACH_SAPLING =
            registerBlock("immortal_peach_sapling", p -> new SaplingBlock(ModTreeGrower.IMMORTAL_PEACH, p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PEAR_SAPLING =
            registerBlock("pear_sapling", p -> new SaplingBlock(ModTreeGrower.PEAR, p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> TAIWAN_CHERRY_SAPLING =
            registerBlock("taiwan_cherry_sapling", p -> new SaplingBlock(ModTreeGrower.TAIWAN_CHERRY, p.mapColor(MapColor.COLOR_RED).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> FLOWERING_PURPLE_LEAF_PLUM_SAPLING =
            registerBlock("flowering_purple_leaf_plum_sapling", p -> new SaplingBlock(ModTreeGrower.FLOWERING_PURPLE_LEAF_PLUM, p.mapColor(MapColor.TERRACOTTA_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_LEAF_PLUM_SAPLING =
            registerBlock("purple_leaf_plum_sapling", p -> new SaplingBlock(ModTreeGrower.PURPLE_LEAF_PLUM, p.mapColor(MapColor.COLOR_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_OSMANTHUS_SAPLING =
            registerBlock("golden_osmanthus_sapling", p -> new SaplingBlock(ModTreeGrower.GOLDEN_OSMANTHUS, p.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> ORANGE_OSMANTHUS_SAPLING =
            registerBlock("orange_osmanthus_sapling", p -> new SaplingBlock(ModTreeGrower.ORANGE_OSMANTHUS, p.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_OSMANTHUS_SAPLING =
            registerBlock("white_osmanthus_sapling", p -> new SaplingBlock(ModTreeGrower.WHITE_OSMANTHUS, p.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_GINKGO_SAPLING =
            registerBlock("golden_ginkgo_sapling", p -> new SaplingBlock(ModTreeGrower.GOLDEN_GINKGO, p.mapColor(MapColor.GOLD).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREEN_GINKGO_SAPLING =
            registerBlock("green_ginkgo_sapling", p -> new SaplingBlock(ModTreeGrower.GREEN_GINKGO, p.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> YELLOW_CHINESE_PARASOL_SAPLING =
            registerBlock("yellow_chinese_parasol_sapling", p -> new SaplingBlock(ModTreeGrower.YELLOW_CHINESE_PARASOL, p.mapColor(MapColor.COLOR_YELLOW).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREEN_CHINESE_PARASOL_SAPLING =
            registerBlock("green_chinese_parasol_sapling", p -> new SaplingBlock(ModTreeGrower.GREEN_CHINESE_PARASOL, p.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> SWEETGUM_SAPLING =
            registerBlock("sweetgum_sapling", p -> new SaplingBlock(ModTreeGrower.SWEETGUM, p.mapColor(MapColor.COLOR_RED).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CAMPHOR_SAPLING =
            registerBlock("camphor_sapling", p -> new SaplingBlock(ModTreeGrower.CAMPHOR, p.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DOVE_TREE_SAPLING =
            registerBlock("dove_tree_sapling", p -> new SaplingBlock(ModTreeGrower.DOVE_TREE, p.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CHINABERRY_SAPLING =
            registerBlock("chinaberry_sapling", p -> new SaplingBlock(ModTreeGrower.CHINABERRY, p.mapColor(MapColor.TERRACOTTA_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DESERT_POPLAR_SAPLING =
            registerBlock("desert_poplar_sapling", p -> new DesertSaplingBlock(ModTreeGrower.DESERT_POPLAR, p.mapColor(MapColor.COLOR_YELLOW).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE_SAPLING =
            registerBlock("crape_myrtle_sapling", p -> new CrapeMyrtleSaplingBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_CRAPE_MYRTLE_SAPLING =
            registerBlock("red_crape_myrtle_sapling", p -> new RedCrapeMyrtleSaplingBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_CRAPE_MYRTLE_SAPLING =
            registerBlock("pink_crape_myrtle_sapling", p -> new PinkCrapeMyrtleSaplingBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_CRAPE_MYRTLE_SAPLING =
            registerBlock("white_crape_myrtle_sapling", p -> new WhiteCrapeMyrtleSaplingBlock(p.mapColor(MapColor.SNOW).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)), true);

    public static final DeferredBlock<Block> POTTED_RED_MEI_SAPLING =
            registerBlock("potted_red_mei_sapling", p -> new FlowerPotBlock(RED_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_MEI_SAPLING =
            registerBlock("potted_white_mei_sapling", p -> new FlowerPotBlock(WHITE_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_MEI_SAPLING =
            registerBlock("potted_pink_mei_sapling", p -> new FlowerPotBlock(PINK_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLDEN_MEI_SAPLING =
            registerBlock("potted_golden_mei_sapling", p -> new FlowerPotBlock(GOLDEN_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GREEN_CALYX_MEI_SAPLING =
            registerBlock("potted_green_calyx_mei_sapling", p -> new FlowerPotBlock(GREEN_CALYX_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_DOUBLE_PINK_MEI_SAPLING =
            registerBlock("potted_double_pink_mei_sapling", p -> new FlowerPotBlock(DOUBLE_PINK_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_DOUBLE_WHITE_MEI_SAPLING =
            registerBlock("potted_double_white_mei_sapling", p -> new FlowerPotBlock(DOUBLE_WHITE_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_FLAVESCENS_MEI_SAPLING =
            registerBlock("potted_flavescens_mei_sapling", p -> new FlowerPotBlock(FLAVESCENS_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_VERSICOLOR_MEI_SAPLING =
            registerBlock("potted_versicolor_mei_sapling", p -> new FlowerPotBlock(VERSICOLOR_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_RED_WEEPING_MEI_SAPLING =
            registerBlock("potted_red_weeping_mei_sapling", p -> new FlowerPotBlock(RED_WEEPING_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_WEEPING_MEI_SAPLING =
            registerBlock("potted_white_weeping_mei_sapling", p -> new FlowerPotBlock(WHITE_WEEPING_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GREEN_WEEPING_MEI_SAPLING =
            registerBlock("potted_green_weeping_mei_sapling", p -> new FlowerPotBlock(GREEN_WEEPING_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_WEEPING_MEI_SAPLING =
            registerBlock("potted_pink_weeping_mei_sapling", p -> new FlowerPotBlock(PINK_WEEPING_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_VERSICOLOR_WEEPING_MEI_SAPLING =
            registerBlock("potted_versicolor_weeping_mei_sapling", p -> new FlowerPotBlock(VERSICOLOR_WEEPING_MEI_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_UPRIGHT_CRABAPPLE_SAPLING =
            registerBlock("potted_upright_crabapple_sapling", p -> new FlowerPotBlock(UPRIGHT_CRABAPPLE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_CRABAPPLE_SAPLING =
            registerBlock("potted_white_crabapple_sapling", p -> new FlowerPotBlock(WHITE_CRABAPPLE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLDEN_CRABAPPLE_SAPLING =
            registerBlock("potted_golden_crabapple_sapling", p -> new FlowerPotBlock(GOLDEN_CRABAPPLE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WEEPING_CRABAPPLE_SAPLING =
            registerBlock("potted_weeping_crabapple_sapling", p -> new FlowerPotBlock(WEEPING_CRABAPPLE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_APRICOT_SAPLING =
            registerBlock("potted_pink_apricot_sapling", p -> new FlowerPotBlock(PINK_APRICOT_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_APRICOT_SAPLING =
            registerBlock("potted_white_apricot_sapling", p -> new FlowerPotBlock(WHITE_APRICOT_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CLOUD_APRICOT_SAPLING =
            registerBlock("potted_cloud_apricot_sapling", p -> new FlowerPotBlock(CLOUD_APRICOT_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_ORNAMENTAL_PEACH_SAPLING =
            registerBlock("potted_ornamental_peach_sapling", p -> new FlowerPotBlock(ORNAMENTAL_PEACH_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WILD_PEACH_SAPLING =
            registerBlock("potted_wild_peach_sapling", p -> new FlowerPotBlock(WILD_PEACH_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_PEACH_SAPLING =
            registerBlock("potted_white_peach_sapling", p -> new FlowerPotBlock(WHITE_PEACH_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_IMMORTAL_PEACH_SAPLING =
            registerBlock("potted_immortal_peach_sapling", p -> new FlowerPotBlock(IMMORTAL_PEACH_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PEAR_SAPLING =
            registerBlock("potted_pear_sapling", p -> new FlowerPotBlock(PEAR_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_TAIWAN_CHERRY_SAPLING =
            registerBlock("potted_taiwan_cherry_sapling", p -> new FlowerPotBlock(TAIWAN_CHERRY_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_FLOWERING_PURPLE_LEAF_PLUM_SAPLING =
            registerBlock("potted_flowering_purple_leaf_plum_sapling", p -> new FlowerPotBlock(FLOWERING_PURPLE_LEAF_PLUM_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_LEAF_PLUM_SAPLING =
            registerBlock("potted_purple_leaf_plum_sapling", p -> new FlowerPotBlock(PURPLE_LEAF_PLUM_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLDEN_OSMANTHUS_SAPLING =
            registerBlock("potted_golden_osmanthus_sapling", p -> new FlowerPotBlock(GOLDEN_OSMANTHUS_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_ORANGE_OSMANTHUS_SAPLING =
            registerBlock("potted_orange_osmanthus_sapling", p -> new FlowerPotBlock(ORANGE_OSMANTHUS_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_OSMANTHUS_SAPLING =
            registerBlock("potted_white_osmanthus_sapling", p -> new FlowerPotBlock(WHITE_OSMANTHUS_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLDEN_GINKGO_SAPLING =
            registerBlock("potted_golden_ginkgo_sapling", p -> new FlowerPotBlock(GOLDEN_GINKGO_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GREEN_GINKGO_SAPLING =
            registerBlock("potted_green_ginkgo_sapling", p -> new FlowerPotBlock(GREEN_GINKGO_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_YELLOW_CHINESE_PARASOL_SAPLING =
            registerBlock("potted_yellow_chinese_parasol_sapling", p -> new FlowerPotBlock(YELLOW_CHINESE_PARASOL_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GREEN_CHINESE_PARASOL_SAPLING =
            registerBlock("potted_green_chinese_parasol_sapling", p -> new FlowerPotBlock(GREEN_CHINESE_PARASOL_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_SWEETGUM_SAPLING =
            registerBlock("potted_sweetgum_sapling", p -> new FlowerPotBlock(SWEETGUM_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CAMPHOR_SAPLING =
            registerBlock("potted_camphor_sapling", p -> new FlowerPotBlock(CAMPHOR_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_DOVE_TREE_SAPLING =
            registerBlock("potted_dove_tree_sapling", p -> new FlowerPotBlock(DOVE_TREE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CHINABERRY_SAPLING =
            registerBlock("potted_chinaberry_sapling", p -> new FlowerPotBlock(CHINABERRY_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_DESERT_POPLAR_SAPLING =
            registerBlock("potted_desert_poplar_sapling", p -> new FlowerPotBlock(DESERT_POPLAR_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CRAPE_MYRTLE_SAPLING =
            registerBlock("potted_crape_myrtle_sapling", p -> new FlowerPotBlock(CRAPE_MYRTLE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_RED_CRAPE_MYRTLE_SAPLING =
            registerBlock("potted_red_crape_myrtle_sapling", p -> new FlowerPotBlock(RED_CRAPE_MYRTLE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_CRAPE_MYRTLE_SAPLING =
            registerBlock("potted_pink_crape_myrtle_sapling", p -> new FlowerPotBlock(PINK_CRAPE_MYRTLE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_CRAPE_MYRTLE_SAPLING =
            registerBlock("potted_white_crape_myrtle_sapling", p -> new FlowerPotBlock(WHITE_CRAPE_MYRTLE_SAPLING.get(), p), ModBlocks::flowerPotProperties, false);

    public static final DeferredBlock<Block> CHRYSANTHEMUM =
            registerBlock("chrysanthemum", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> XIHU_LIUYUE =
            registerBlock("xihu_liuyue", p -> new ModFlowerBlock(p.mapColor(MapColor.GOLD).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLD_BACKED_SCARLET_MUM =
            registerBlock("gold_backed_scarlet_mum", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_CHRYSANTHEMUM =
            registerBlock("white_chrysanthemum", p -> new ModFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> BLACK_CHRYSANTHEMUM =
            registerBlock("black_chrysanthemum", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_BLACK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREEN_CHRYSANTHEMUM =
            registerBlock("green_chrysanthemum", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_CHRYSANTHEMUM =
            registerBlock("purple_chrysanthemum", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VIOLET_PINK_CHRYSANTHEMUM =
            registerBlock("violet_pink_chrysanthemum", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_MAGENTA).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_CHRYSANTHEMUM =
            registerBlock("pink_chrysanthemum", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> LIGHT_PINK_CHRYSANTHEMUM =
            registerBlock("light_pink_chrysanthemum", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> SPRING_CYMBIDIUM =
            registerBlock("spring_cymbidium", p -> new FlowerBlock(MobEffects.LUCK, 7, p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> SUMMER_CYMBIDIUM =
            registerBlock("summer_cymbidium", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> AUTUMN_CYMBIDIUM =
            registerBlock("autumn_cymbidium", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WINTER_CYMBIDIUM =
            registerBlock("winter_cymbidium", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PEONY =
            registerBlock("peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> LIGHT_PINK_PEONY =
            registerBlock("light_pink_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VIOLET_PINK_PEONY =
            registerBlock("violet_pink_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_PEONY =
            registerBlock("pink_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_PEONY =
            registerBlock("red_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> LIGHT_RED_PEONY =
            registerBlock("light_red_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> INK_RED_PEONY =
            registerBlock("ink_red_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VERMILION_PEONY =
            registerBlock("vermilion_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_PEONY =
            registerBlock("purple_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> LIGHT_PURPLE_PEONY =
            registerBlock("light_purple_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> INK_PURPLE_PEONY =
            registerBlock("ink_purple_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VIOLET_PEONY =
            registerBlock("violet_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> YELLOW_PEONY =
            registerBlock("yellow_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> LIGHT_YELLOW_PEONY =
            registerBlock("light_yellow_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> OCHRE_YELLOW_PEONY =
            registerBlock("ochre_yellow_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_PEONY =
            registerBlock("golden_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_PEONY =
            registerBlock("white_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> INK_PEONY =
            registerBlock("ink_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_BLACK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> BLUE_PEONY =
            registerBlock("blue_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_LIGHT_BLUE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREEN_PEONY =
            registerBlock("green_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> COLORFUL_PEONY =
            registerBlock("colorful_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> LIGHT_COLORFUL_PEONY =
            registerBlock("light_colorful_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> INK_COLORFUL_PEONY =
            registerBlock("ink_colorful_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_WHITE_PEONY =
            registerBlock("red_white_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_WHITE_PEONY =
            registerBlock("pink_white_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> YELLOW_WHITE_PEONY =
            registerBlock("yellow_white_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_WHITE_PEONY =
            registerBlock("purple_white_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WU_HUA_LONG_YU_PEONY =
            registerBlock("wu_hua_long_yu_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> MAUVE_PEONY =
            registerBlock("mauve_peony", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CAMELLIA =
            registerBlock("camellia", p -> new CamelliaSaplingBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_CAMELLIA =
            registerBlock("white_camellia", p -> new WhiteCamelliaSaplingBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_CAMELLIA =
            registerBlock("pink_camellia", p -> new PinkCamelliaSaplingBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VERSICOLOR_CAMELLIA =
            registerBlock("versicolor_camellia", p -> new VersicolorCamelliaSaplingBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_AZALEA =
            registerBlock("red_azalea", p -> new RedAzaleaSaplingBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> MAYING_RHODODENDRON =
            registerBlock("maying_rhododendron", p -> new MayingRhododendronSaplingBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DEWDROP_RHODODENDRON =
            registerBlock("dewdrop_rhododendron", p -> new DewdropRhododendronSaplingBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CHARMING_RHODODENDRON =
            registerBlock("charming_rhododendron", p -> new CharmingRhododendronSaplingBlock(p.mapColor(MapColor.COLOR_MAGENTA).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GREAT_WHITE_RHODODENDRON =
            registerBlock("great_white_rhododendron", p -> new GreatWhiteRhododendronSaplingBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_RHODODENDRON =
            registerBlock("purple_rhododendron", p -> new PurpleRhododendronSaplingBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_RHODODENDRON =
            registerBlock("pink_rhododendron", p -> new PinkRhododendronSaplingBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CHINESE_AZALEA =
            registerBlock("chinese_azalea", p -> new ChineseAzaleaSaplingBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CHINESE_NARCISSUS =
            registerBlock("chinese_narcissus", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_CHINESE_NARCISSUS =
            registerBlock("golden_chinese_narcissus", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_MOTH_ORCHID =
            registerBlock("white_moth_orchid", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_MOTH_ORCHID =
            registerBlock("pink_moth_orchid", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_MOTH_ORCHID =
            registerBlock("purple_moth_orchid", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_MOTH_ORCHID =
            registerBlock("golden_moth_orchid", p -> new ModFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> BRANCHY_TAMARISK =
            registerBlock("branchy_tamarisk", p -> new DesertPlantBlock(p.mapColor(MapColor.COLOR_MAGENTA).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_BRANCHY_TAMARISK =
            registerBlock("golden_branchy_tamarisk", p -> new DryVegetationBlock(p.mapColor(MapColor.GOLD).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY).lightLevel(statex -> 2)), true);
    public static final DeferredBlock<Block> FOUNTAIN_GRASS =
            registerBlock("fountain_grass", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_FOUNTAIN_GRASS =
            registerBlock("purple_fountain_grass", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_FOUNTAIN_GRASS =
            registerBlock("pink_fountain_grass", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_FOUNTAIN_GRASS =
            registerBlock("white_fountain_grass", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> BAMBOO_STICK =
            registerBlock("bamboo_stick", p -> new ModFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), false);

    public static final DeferredBlock<Block> POTTED_CHRYSANTHEMUM =
            registerBlock("potted_chrysanthemum", p -> new FlowerPotBlock(CHRYSANTHEMUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_XIHU_LIUYUE =
            registerBlock("potted_xihu_liuyue", p -> new FlowerPotBlock(XIHU_LIUYUE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLD_BACKED_SCARLET_MUM =
            registerBlock("potted_gold_backed_scarlet_mum", p -> new FlowerPotBlock(GOLD_BACKED_SCARLET_MUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_CHRYSANTHEMUM =
            registerBlock("potted_white_chrysanthemum", p -> new FlowerPotBlock(WHITE_CHRYSANTHEMUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_BLACK_CHRYSANTHEMUM =
            registerBlock("potted_black_chrysanthemum", p -> new FlowerPotBlock(BLACK_CHRYSANTHEMUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GREEN_CHRYSANTHEMUM =
            registerBlock("potted_green_chrysanthemum", p -> new FlowerPotBlock(GREEN_CHRYSANTHEMUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_CHRYSANTHEMUM =
            registerBlock("potted_purple_chrysanthemum", p -> new FlowerPotBlock(PURPLE_CHRYSANTHEMUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_VIOLET_PINK_CHRYSANTHEMUM =
            registerBlock("potted_violet_pink_chrysanthemum", p -> new FlowerPotBlock(VIOLET_PINK_CHRYSANTHEMUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_CHRYSANTHEMUM =
            registerBlock("potted_pink_chrysanthemum", p -> new FlowerPotBlock(PINK_CHRYSANTHEMUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_LIGHT_PINK_CHRYSANTHEMUM =
            registerBlock("potted_light_pink_chrysanthemum", p -> new FlowerPotBlock(LIGHT_PINK_CHRYSANTHEMUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_SPRING_CYMBIDIUM =
            registerBlock("potted_spring_cymbidium", p -> new FlowerPotBlock(SPRING_CYMBIDIUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_SUMMER_CYMBIDIUM =
            registerBlock("potted_summer_cymbidium", p -> new FlowerPotBlock(SUMMER_CYMBIDIUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_AUTUMN_CYMBIDIUM =
            registerBlock("potted_autumn_cymbidium", p -> new FlowerPotBlock(AUTUMN_CYMBIDIUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WINTER_CYMBIDIUM =
            registerBlock("potted_winter_cymbidium", p -> new FlowerPotBlock(WINTER_CYMBIDIUM.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PEONY =
            registerBlock("potted_peony", p -> new FlowerPotBlock(PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_LIGHT_PINK_PEONY =
            registerBlock("potted_light_pink_peony", p -> new FlowerPotBlock(LIGHT_PINK_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_VIOLET_PINK_PEONY =
            registerBlock("potted_violet_pink_peony", p -> new FlowerPotBlock(VIOLET_PINK_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_PEONY =
            registerBlock("potted_pink_peony", p -> new FlowerPotBlock(PINK_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_RED_PEONY =
            registerBlock("potted_red_peony", p -> new FlowerPotBlock(RED_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_LIGHT_RED_PEONY =
            registerBlock("potted_light_red_peony", p -> new FlowerPotBlock(LIGHT_RED_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_INK_RED_PEONY =
            registerBlock("potted_ink_red_peony", p -> new FlowerPotBlock(INK_RED_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_VERMILION_PEONY =
            registerBlock("potted_vermilion_peony", p -> new FlowerPotBlock(VERMILION_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_PEONY =
            registerBlock("potted_purple_peony", p -> new FlowerPotBlock(PURPLE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_LIGHT_PURPLE_PEONY =
            registerBlock("potted_light_purple_peony", p -> new FlowerPotBlock(LIGHT_PURPLE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_INK_PURPLE_PEONY =
            registerBlock("potted_ink_purple_peony", p -> new FlowerPotBlock(INK_PURPLE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_VIOLET_PEONY =
            registerBlock("potted_violet_peony", p -> new FlowerPotBlock(VIOLET_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_YELLOW_PEONY =
            registerBlock("potted_yellow_peony", p -> new FlowerPotBlock(YELLOW_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_LIGHT_YELLOW_PEONY =
            registerBlock("potted_light_yellow_peony", p -> new FlowerPotBlock(LIGHT_YELLOW_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_OCHRE_YELLOW_PEONY =
            registerBlock("potted_ochre_yellow_peony", p -> new FlowerPotBlock(OCHRE_YELLOW_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLDEN_PEONY =
            registerBlock("potted_golden_peony", p -> new FlowerPotBlock(GOLDEN_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_PEONY =
            registerBlock("potted_white_peony", p -> new FlowerPotBlock(WHITE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_INK_PEONY =
            registerBlock("potted_ink_peony", p -> new FlowerPotBlock(INK_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_BLUE_PEONY =
            registerBlock("potted_blue_peony", p -> new FlowerPotBlock(BLUE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GREEN_PEONY =
            registerBlock("potted_green_peony", p -> new FlowerPotBlock(GREEN_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_COLORFUL_PEONY =
            registerBlock("potted_colorful_peony", p -> new FlowerPotBlock(COLORFUL_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_LIGHT_COLORFUL_PEONY =
            registerBlock("potted_light_colorful_peony", p -> new FlowerPotBlock(LIGHT_COLORFUL_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_INK_COLORFUL_PEONY =
            registerBlock("potted_ink_colorful_peony", p -> new FlowerPotBlock(INK_COLORFUL_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_RED_WHITE_PEONY =
            registerBlock("potted_red_white_peony", p -> new FlowerPotBlock(RED_WHITE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_WHITE_PEONY =
            registerBlock("potted_pink_white_peony", p -> new FlowerPotBlock(PINK_WHITE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_YELLOW_WHITE_PEONY =
            registerBlock("potted_yellow_white_peony", p -> new FlowerPotBlock(YELLOW_WHITE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_WHITE_PEONY =
            registerBlock("potted_purple_white_peony", p -> new FlowerPotBlock(PURPLE_WHITE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WU_HUA_LONG_YU_PEONY =
            registerBlock("potted_wu_hua_long_yu_peony", p -> new FlowerPotBlock(WU_HUA_LONG_YU_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_MAUVE_PEONY =
            registerBlock("potted_mauve_peony", p -> new FlowerPotBlock(MAUVE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CAMELLIA =
            registerBlock("potted_camellia", p -> new FlowerPotBlock(CAMELLIA.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_CAMELLIA =
            registerBlock("potted_white_camellia", p -> new FlowerPotBlock(WHITE_CAMELLIA.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_CAMELLIA =
            registerBlock("potted_pink_camellia", p -> new FlowerPotBlock(PINK_CAMELLIA.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_VERSICOLOR_CAMELLIA =
            registerBlock("potted_versicolor_camellia", p -> new FlowerPotBlock(VERSICOLOR_CAMELLIA.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_RED_AZALEA =
            registerBlock("potted_red_azalea", p -> new FlowerPotBlock(RED_AZALEA.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_MAYING_RHODODENDRON =
            registerBlock("potted_maying_rhododendron", p -> new FlowerPotBlock(MAYING_RHODODENDRON.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_DEWDROP_RHODODENDRON =
            registerBlock("potted_dewdrop_rhododendron", p -> new FlowerPotBlock(DEWDROP_RHODODENDRON.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CHARMING_RHODODENDRON =
            registerBlock("potted_charming_rhododendron", p -> new FlowerPotBlock(CHARMING_RHODODENDRON.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GREAT_WHITE_RHODODENDRON =
            registerBlock("potted_great_white_rhododendron", p -> new FlowerPotBlock(GREAT_WHITE_RHODODENDRON.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_RHODODENDRON =
            registerBlock("potted_purple_rhododendron", p -> new FlowerPotBlock(PURPLE_RHODODENDRON.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_RHODODENDRON =
            registerBlock("potted_pink_rhododendron", p -> new FlowerPotBlock(PINK_RHODODENDRON.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CHINESE_AZALEA =
            registerBlock("potted_chinese_azalea", p -> new FlowerPotBlock(CHINESE_AZALEA.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CHINESE_NARCISSUS =
            registerBlock("potted_chinese_narcissus", p -> new FlowerPotBlock(CHINESE_NARCISSUS.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLDEN_CHINESE_NARCISSUS =
            registerBlock("potted_golden_chinese_narcissus", p -> new FlowerPotBlock(GOLDEN_CHINESE_NARCISSUS.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_MOTH_ORCHID =
            registerBlock("potted_white_moth_orchid", p -> new FlowerPotBlock(WHITE_MOTH_ORCHID.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_MOTH_ORCHID =
            registerBlock("potted_pink_moth_orchid", p -> new FlowerPotBlock(PINK_MOTH_ORCHID.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_MOTH_ORCHID =
            registerBlock("potted_purple_moth_orchid", p -> new FlowerPotBlock(PURPLE_MOTH_ORCHID.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLDEN_MOTH_ORCHID =
            registerBlock("potted_golden_moth_orchid", p -> new FlowerPotBlock(GOLDEN_MOTH_ORCHID.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_BRANCHY_TAMARISK =
            registerBlock("potted_branchy_tamarisk", p -> new FlowerPotBlock(BRANCHY_TAMARISK.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_GOLDEN_BRANCHY_TAMARISK =
            registerBlock("potted_golden_branchy_tamarisk", p -> new FlowerPotBlock(GOLDEN_BRANCHY_TAMARISK.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_FOUNTAIN_GRASS =
            registerBlock("potted_fountain_grass", p -> new FlowerPotBlock(FOUNTAIN_GRASS.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_FOUNTAIN_GRASS =
            registerBlock("potted_purple_fountain_grass", p -> new FlowerPotBlock(PURPLE_FOUNTAIN_GRASS.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_FOUNTAIN_GRASS =
            registerBlock("potted_pink_fountain_grass", p -> new FlowerPotBlock(PINK_FOUNTAIN_GRASS.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_FOUNTAIN_GRASS =
            registerBlock("potted_white_fountain_grass", p -> new FlowerPotBlock(WHITE_FOUNTAIN_GRASS.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_BAMBOO_STICK =
            registerBlock("potted_bamboo_stick", p -> new FlowerPotBlock(BAMBOO_STICK.get(), p), ModBlocks::flowerPotProperties, false);

    public static final DeferredBlock<Block> WINTERSWEET =
            registerBlock("wintersweet", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> YAO_HUANG_PEONY =
            registerBlock("yao_huang_peony", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WEI_ZI_PEONY =
            registerBlock("wei_zi_peony", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> ZHAO_PINK_PEONY =
            registerBlock("zhao_pink_peony", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> DOU_GREEN_PEONY =
            registerBlock("dou_green_peony", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> LUOYANG_RED_PEONY =
            registerBlock("luoyang_red_peony", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> TWO_QIAO_PEONY =
            registerBlock("two_qiao_peony", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> VERSICOLOR_PEONY =
            registerBlock("versicolor_peony", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CHINESE_ROSE =
            registerBlock("chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_CHINESE_ROSE =
            registerBlock("pink_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> YELLOW_CHINESE_ROSE =
            registerBlock("yellow_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_CHINESE_ROSE =
            registerBlock("white_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_CHINESE_ROSE =
            registerBlock("purple_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_PINK_CHINESE_ROSE =
            registerBlock("red_pink_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_YELLOW_CHINESE_ROSE =
            registerBlock("red_yellow_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_WHITE_CHINESE_ROSE =
            registerBlock("red_white_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_RED).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_WHITE_CHINESE_ROSE =
            registerBlock("pink_white_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> YELLOW_WHITE_CHINESE_ROSE =
            registerBlock("yellow_white_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PURPLE_WHITE_CHINESE_ROSE =
            registerBlock("purple_white_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> BAOHUA_CHINESE_ROSE =
            registerBlock("baohua_chinese_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> TALL_CAMELLIA =
            registerBlock("tall_camellia", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> TALL_WHITE_CAMELLIA =
            registerBlock("tall_white_camellia", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> TALL_PINK_CAMELLIA =
            registerBlock("tall_pink_camellia", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> TALL_VERSICOLOR_CAMELLIA =
            registerBlock("tall_versicolor_camellia", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> CRAPE_MYRTLE =
            registerBlock("crape_myrtle", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> RED_CRAPE_MYRTLE =
            registerBlock("red_crape_myrtle", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_PURPLE).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_CRAPE_MYRTLE =
            registerBlock("pink_crape_myrtle", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_CRAPE_MYRTLE =
            registerBlock("white_crape_myrtle", p -> new ModTallFlowerBlock(p.mapColor(MapColor.SNOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> COTTON_ROSE =
            registerBlock("cotton_rose", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> HOLLYHOCK =
            registerBlock("hollyhock", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_HOLLYHOCK =
            registerBlock("pink_hollyhock", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> ORANGE_HOLLYHOCK =
            registerBlock("orange_hollyhock", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_HOLLYHOCK =
            registerBlock("white_hollyhock", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> MISCANTHUS =
            registerBlock("miscanthus", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> GOLDEN_MISCANTHUS =
            registerBlock("golden_miscanthus", p -> new ModTallFlowerBlock(p.mapColor(MapColor.COLOR_YELLOW).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> HARDY_BANANA =
            registerBlock("hardy_banana", p -> new ModTallFlowerBlock(p.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)), true);

    public static final DeferredBlock<Block> POTTED_WINTERSWEET =
            registerBlock("potted_wintersweet", p -> new FlowerPotBlock(WINTERSWEET.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CHINESE_ROSE =
            registerBlock("potted_chinese_rose", p -> new FlowerPotBlock(CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_CHINESE_ROSE =
            registerBlock("potted_pink_chinese_rose", p -> new FlowerPotBlock(PINK_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_YELLOW_CHINESE_ROSE =
            registerBlock("potted_yellow_chinese_rose", p -> new FlowerPotBlock(YELLOW_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_WHITE_CHINESE_ROSE =
            registerBlock("potted_white_chinese_rose", p -> new FlowerPotBlock(WHITE_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_CHINESE_ROSE =
            registerBlock("potted_purple_chinese_rose", p -> new FlowerPotBlock(PURPLE_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_RED_PINK_CHINESE_ROSE =
            registerBlock("potted_red_pink_chinese_rose", p -> new FlowerPotBlock(RED_PINK_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_RED_YELLOW_CHINESE_ROSE =
            registerBlock("potted_red_yellow_chinese_rose", p -> new FlowerPotBlock(RED_YELLOW_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_RED_WHITE_CHINESE_ROSE =
            registerBlock("potted_red_white_chinese_rose", p -> new FlowerPotBlock(RED_WHITE_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PINK_WHITE_CHINESE_ROSE =
            registerBlock("potted_pink_white_chinese_rose", p -> new FlowerPotBlock(PINK_WHITE_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_YELLOW_WHITE_CHINESE_ROSE =
            registerBlock("potted_yellow_white_chinese_rose", p -> new FlowerPotBlock(YELLOW_WHITE_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_PURPLE_WHITE_CHINESE_ROSE =
            registerBlock("potted_purple_white_chinese_rose", p -> new FlowerPotBlock(PURPLE_WHITE_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_BAOHUA_CHINESE_ROSE =
            registerBlock("potted_baohua_chinese_rose", p -> new FlowerPotBlock(BAOHUA_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);

    public static final DeferredBlock<Block> CUT_PEONY =
            registerBlock("cut_peony", p -> new CutFlowerBlock(ModBlocks.PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_LIGHT_PINK_PEONY =
            registerBlock("cut_light_pink_peony", p -> new CutFlowerBlock(ModBlocks.LIGHT_PINK_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_VIOLET_PINK_PEONY =
            registerBlock("cut_violet_pink_peony", p -> new CutFlowerBlock(ModBlocks.VIOLET_PINK_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_RED_PEONY =
            registerBlock("cut_red_peony", p -> new CutFlowerBlock(ModBlocks.RED_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_LIGHT_RED_PEONY =
            registerBlock("cut_light_red_peony", p -> new CutFlowerBlock(ModBlocks.LIGHT_RED_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_INK_RED_PEONY =
            registerBlock("cut_ink_red_peony", p -> new CutFlowerBlock(ModBlocks.INK_RED_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_PURPLE_PEONY =
            registerBlock("cut_purple_peony", p -> new CutFlowerBlock(ModBlocks.PURPLE_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_LIGHT_PURPLE_PEONY =
            registerBlock("cut_light_purple_peony", p -> new CutFlowerBlock(ModBlocks.LIGHT_PURPLE_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_INK_PURPLE_PEONY =
            registerBlock("cut_ink_purple_peony", p -> new CutFlowerBlock(ModBlocks.INK_PURPLE_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_YELLOW_PEONY =
            registerBlock("cut_yellow_peony", p -> new CutFlowerBlock(ModBlocks.YELLOW_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_LIGHT_YELLOW_PEONY =
            registerBlock("cut_light_yellow_peony", p -> new CutFlowerBlock(ModBlocks.LIGHT_YELLOW_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_OCHRE_YELLOW_PEONY =
            registerBlock("cut_ochre_yellow_peony", p -> new CutFlowerBlock(ModBlocks.OCHRE_YELLOW_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_WHITE_PEONY =
            registerBlock("cut_white_peony", p -> new CutFlowerBlock(ModBlocks.WHITE_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_INK_PEONY =
            registerBlock("cut_ink_peony", p -> new CutFlowerBlock(ModBlocks.INK_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_BLUE_PEONY =
            registerBlock("cut_blue_peony", p -> new CutFlowerBlock(ModBlocks.BLUE_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_GREEN_PEONY =
            registerBlock("cut_green_peony", p -> new CutFlowerBlock(ModBlocks.GREEN_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_WU_HUA_LONG_YU_PEONY =
            registerBlock("cut_wu_hua_long_yu_peony", p -> new CutFlowerBlock(ModBlocks.WU_HUA_LONG_YU_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_MAUVE_PEONY =
            registerBlock("cut_mauve_peony", p -> new CutFlowerBlock(ModBlocks.MAUVE_PEONY.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_CHINESE_ROSE =
            registerBlock("cut_chinese_rose", p -> new CutFlowerBlock(ModBlocks.CHINESE_ROSE.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_PINK_ROSE =
            registerBlock("cut_pink_rose", p -> new CutFlowerBlock(ModBlocks.PINK_CHINESE_ROSE.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_YELLOW_ROSE =
            registerBlock("cut_yellow_rose", p -> new CutFlowerBlock(ModBlocks.YELLOW_CHINESE_ROSE.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_WHITE_ROSE =
            registerBlock("cut_white_rose", p -> new CutFlowerBlock(ModBlocks.WHITE_CHINESE_ROSE.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_PURPLE_ROSE =
            registerBlock("cut_purple_rose", p -> new CutFlowerBlock(ModBlocks.PURPLE_CHINESE_ROSE.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_BAOHUA_CHINESE_ROSE =
            registerBlock("cut_baohua_chinese_rose", p -> new CutFlowerBlock(ModBlocks.BAOHUA_CHINESE_ROSE.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_WINTERSWEET =
            registerBlock("cut_wintersweet", p -> new CutFlowerBlock(ModBlocks.WINTERSWEET.get(), p), ModBlocks::cutFlowerProperties, true);
    public static final DeferredBlock<Block> CUT_COTTON_ROSE =
            registerBlock("cut_cotton_rose", p -> new CutFlowerBlock(ModBlocks.COTTON_ROSE.get(), p), ModBlocks::cutFlowerProperties, true);

    public static final DeferredBlock<Block> POTTED_CUT_PEONY =
            registerBlock("potted_cut_peony", p -> new FlowerPotBlock(CUT_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_LIGHT_PINK_PEONY =
            registerBlock("potted_cut_light_pink_peony", p -> new FlowerPotBlock(CUT_LIGHT_PINK_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_VIOLET_PINK_PEONY =
            registerBlock("potted_cut_violet_pink_peony", p -> new FlowerPotBlock(CUT_VIOLET_PINK_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_RED_PEONY =
            registerBlock("potted_cut_red_peony", p -> new FlowerPotBlock(CUT_RED_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_LIGHT_RED_PEONY =
            registerBlock("potted_cut_light_red_peony", p -> new FlowerPotBlock(CUT_LIGHT_RED_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_INK_RED_PEONY =
            registerBlock("potted_cut_ink_red_peony", p -> new FlowerPotBlock(CUT_INK_RED_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_PURPLE_PEONY =
            registerBlock("potted_cut_purple_peony", p -> new FlowerPotBlock(CUT_PURPLE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_LIGHT_PURPLE_PEONY =
            registerBlock("potted_cut_light_purple_peony", p -> new FlowerPotBlock(CUT_LIGHT_PURPLE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_INK_PURPLE_PEONY =
            registerBlock("potted_cut_ink_purple_peony", p -> new FlowerPotBlock(CUT_INK_PURPLE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_YELLOW_PEONY =
            registerBlock("potted_cut_yellow_peony", p -> new FlowerPotBlock(CUT_YELLOW_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_LIGHT_YELLOW_PEONY =
            registerBlock("potted_cut_light_yellow_peony", p -> new FlowerPotBlock(CUT_LIGHT_YELLOW_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_OCHRE_YELLOW_PEONY =
            registerBlock("potted_cut_ochre_yellow_peony", p -> new FlowerPotBlock(CUT_OCHRE_YELLOW_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_WHITE_PEONY =
            registerBlock("potted_cut_white_peony", p -> new FlowerPotBlock(CUT_WHITE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_INK_PEONY =
            registerBlock("potted_cut_ink_peony", p -> new FlowerPotBlock(CUT_INK_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_BLUE_PEONY =
            registerBlock("potted_cut_blue_peony", p -> new FlowerPotBlock(CUT_BLUE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_GREEN_PEONY =
            registerBlock("potted_cut_green_peony", p -> new FlowerPotBlock(CUT_GREEN_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_WU_HUA_LONG_YU_PEONY =
            registerBlock("potted_cut_wu_hua_long_yu_peony", p -> new FlowerPotBlock(CUT_WU_HUA_LONG_YU_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_MAUVE_PEONY =
            registerBlock("potted_cut_mauve_peony", p -> new FlowerPotBlock(CUT_MAUVE_PEONY.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_CHINESE_ROSE =
            registerBlock("potted_cut_chinese_rose", p -> new FlowerPotBlock(CUT_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_PINK_ROSE =
            registerBlock("potted_cut_pink_rose", p -> new FlowerPotBlock(CUT_PINK_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_YELLOW_ROSE =
            registerBlock("potted_cut_yellow_rose", p -> new FlowerPotBlock(CUT_YELLOW_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_WHITE_ROSE =
            registerBlock("potted_cut_white_rose", p -> new FlowerPotBlock(CUT_WHITE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_PURPLE_ROSE =
            registerBlock("potted_cut_purple_rose", p -> new FlowerPotBlock(CUT_PURPLE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_BAOHUA_CHINESE_ROSE =
            registerBlock("potted_cut_baohua_chinese_rose", p -> new FlowerPotBlock(CUT_BAOHUA_CHINESE_ROSE.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_WINTERSWEET =
            registerBlock("potted_cut_wintersweet", p -> new FlowerPotBlock(CUT_WINTERSWEET.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> POTTED_CUT_COTTON_ROSE =
            registerBlock("potted_cut_cotton_rose", p -> new FlowerPotBlock(CUT_COTTON_ROSE.get(), p), ModBlocks::flowerPotProperties, false);

    public static final DeferredBlock<Block> PEACH_PINK_PETALS =
            registerBlock("peach_pink_petals", p -> new ModFlowerBedBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> FRAGRANT_SNOW_PETALS =
            registerBlock("fragrant_snow_petals", p -> new ModFlowerBedBlock(p.mapColor(MapColor.SNOW).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> SPRING_PETALS =
            registerBlock("spring_petals", p -> new ModFlowerBedBlock(p.mapColor(MapColor.COLOR_PINK).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WOOD_SORREL =
            registerBlock("wood_sorrel", p -> new ModFlowerBedBlock(p.mapColor(MapColor.PLANT).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> PINK_WOOD_SORREL =
            registerBlock("pink_wood_sorrel", p -> new ModFlowerBedBlock(p.mapColor(MapColor.PLANT).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> WHITE_WOOD_SORREL =
            registerBlock("white_wood_sorrel", p -> new ModFlowerBedBlock(p.mapColor(MapColor.PLANT).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)), true);
    public static final DeferredBlock<Block> ORANGE_WOOD_SORREL =
            registerBlock("orange_wood_sorrel", p -> new ModFlowerBedBlock(p.mapColor(MapColor.PLANT).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)), true);

    public static final DeferredBlock<Block> MOTTLED_BAMBOO_SAPLING =
            registerBlock("mottled_bamboo_sapling", MottledBambooSaplingBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_SAPLING), false);
    public static final DeferredBlock<Block> MOTTLED_BAMBOO =
            registerBlock("mottled_bamboo", MottledBambooStalkBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO), false);
    public static final DeferredBlock<Block> POTTED_MOTTLED_BAMBOO =
            registerBlock("potted_mottled_bamboo", p -> new FlowerPotBlock(MOTTLED_BAMBOO.get(), p), ModBlocks::flowerPotProperties, false);
    public static final DeferredBlock<Block> BLACK_BAMBOO_SAPLING =
            registerBlock("black_bamboo_sapling", BlackBambooSaplingBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_SAPLING), false);
    public static final DeferredBlock<Block> BLACK_BAMBOO =
            registerBlock("black_bamboo", BlackBambooStalkBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO), false);
    public static final DeferredBlock<Block> POTTED_BLACK_BAMBOO =
            registerBlock("potted_black_bamboo", p -> new FlowerPotBlock(BLACK_BAMBOO.get(), p), ModBlocks::flowerPotProperties, false);

    public static final DeferredBlock<Block> LOTUS =
            registerBlock("lotus", LotusBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).mapColor(MapColor.COLOR_PINK).noCollision().offsetType(BlockBehaviour.OffsetType.XZ), false);
    public static final DeferredBlock<Block> WHITE_LOTUS =
            registerBlock("white_lotus", LotusBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).mapColor(MapColor.SNOW).noCollision().offsetType(BlockBehaviour.OffsetType.XZ), false);
    public static final DeferredBlock<Block> RED_LOTUS =
            registerBlock("red_lotus", LotusBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).mapColor(MapColor.COLOR_RED).noCollision().offsetType(BlockBehaviour.OffsetType.XZ), false);
    public static final DeferredBlock<Block> BLACK_LOTUS =
            registerBlock("black_lotus", LotusBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).mapColor(MapColor.COLOR_BLACK).noCollision().offsetType(BlockBehaviour.OffsetType.XZ), false);
    public static final DeferredBlock<Block> GREEN_LOTUS =
            registerBlock("green_lotus", LotusBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).mapColor(MapColor.PLANT).noCollision().offsetType(BlockBehaviour.OffsetType.XZ), false);
    public static final DeferredBlock<Block> LOTUS_LEAF =
            registerBlock("lotus_leaf", LotusBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).noCollision().offsetType(BlockBehaviour.OffsetType.XZ), false);
    public static final DeferredBlock<Block> MUXUE_GRASS =
            registerBlock("muxue_grass", MuxueGrassBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SEAGRASS).lightLevel(statex -> 12), true);
    public static final DeferredBlock<Block> TALL_MUXUE_GRASS =
            registerBlock("tall_muxue_grass", TallMuxueGrassBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_SEAGRASS).lightLevel(statex -> 12), true);

    public static final DeferredBlock<Block> ORNAMENTAL_PEACH_PETALS =
            registerBlock("ornamental_peach_petals", PeachPetalsBlock::new, () -> leafPileProperties(MapColor.COLOR_PINK), false);
    public static final DeferredBlock<Block> WILD_PEACH_PETALS =
            registerBlock("wild_peach_petals", PeachPetalsBlock::new, () -> leafPileProperties(MapColor.COLOR_PINK), false);
    public static final DeferredBlock<Block> CHINESE_PARASOL_LEAF_0 =
            registerBlock("chinese_parasol_leaf_0", LeafPileBlock::new, () -> leafPileProperties(MapColor.COLOR_YELLOW), false);
    public static final DeferredBlock<Block> CHINESE_PARASOL_LEAF_1 =
            registerBlock("chinese_parasol_leaf_1", LeafPileBlock::new, () -> leafPileProperties(MapColor.COLOR_ORANGE), false);
    public static final DeferredBlock<Block> SWEETGUM_LEAF_0 =
            registerBlock("sweetgum_leaf_0", LeafPileBlock::new, () -> leafPileProperties(MapColor.COLOR_RED), false);
    public static final DeferredBlock<Block> SWEETGUM_LEAF_1 =
            registerBlock("sweetgum_leaf_1", LeafPileBlock::new, () -> leafPileProperties(MapColor.COLOR_RED), false);
    public static final DeferredBlock<Block> GINKGO_LEAF =
            registerBlock("ginkgo_leaf", PeachPetalsBlock::new, () -> leafPileProperties(MapColor.COLOR_YELLOW), false);

    public static final DeferredBlock<Block> MEI_XIANGNANG =
            registerBlock("mei_xiangnang", p -> new MeiXiangnangBlock(p.mapColor(MapColor.COLOR_PINK).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> OSMANTHUS_XIANGNANG =
            registerBlock("osmanthus_xiangnang", p -> new GuiXiangnangBlock(p.mapColor(MapColor.COLOR_YELLOW).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> CYMBIDIUM_XIANGNANG =
            registerBlock("cymbidium_xiangnang", p -> new LanXiangnangBlock(p.mapColor(MapColor.PLANT).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> WINTERSWEET_XIANGNANG =
            registerBlock("wintersweet_xiangnang", p -> new LaMeiXiangnangBlock(p.mapColor(MapColor.COLOR_YELLOW).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> LILAC_XIANGNANG =
            registerBlock("lilac_xiangnang", p -> new LaMeiXiangnangBlock(p.mapColor(MapColor.COLOR_YELLOW).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> CHINESE_ROSE_XIANGNANG =
            registerBlock("chinese_rose_xiangnang", p -> new YueJiXiangnangBlock(p.mapColor(MapColor.COLOR_RED).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> RUGOSA_ROSE_XIANGNANG =
            registerBlock("rugosa_rose_xiangnang", p -> new YueJiXiangnangBlock(p.mapColor(MapColor.COLOR_RED).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> APRICOT_XIANGNANG =
            registerBlock("apricot_xiangnang", p -> new TaoXiangnangBlock(p.mapColor(MapColor.COLOR_PINK).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> PEACH_XIANGNANG =
            registerBlock("peach_xiangnang", p -> new TaoXiangnangBlock(p.mapColor(MapColor.COLOR_PINK).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> PEAR_XIANGNANG =
            registerBlock("pear_xiangnang", p -> new TaoXiangnangBlock(p.mapColor(MapColor.COLOR_PINK).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> LOTUS_XIANGNANG =
            registerBlock("lotus_xiangnang", p -> new TaoXiangnangBlock(p.mapColor(MapColor.COLOR_PINK).noOcclusion().instabreak().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), false);

    public static final DeferredBlock<Block> ZIYING_BEADLIGHT =
            registerBlock("ziying_beadlight", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.PEARLESCENT_FROGLIGHT).sound(SoundType.METAL), true);
    public static final DeferredBlock<Block> SUYU_BEADLIGHT =
            registerBlock("suyu_beadlight", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.VERDANT_FROGLIGHT).sound(SoundType.METAL), true);
    public static final DeferredBlock<Block> GOLD_SAND =
            registerBlock("gold_sand", p -> new ColoredFallingBlock(new ColorRGBA(16766720), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.GOLD), true);

    public static final DeferredBlock<Block> BAMBOO_SHOOTS_SOUP =
            registerBlock("bamboo_shoots_soup", p -> new SoupBlock(p.mapColor(MapColor.WOOD).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> LOTUS_ROOT_SOUP =
            registerBlock("lotus_root_soup", p -> new SoupBlock(p.mapColor(MapColor.WOOD).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> LOTUS_SEED_SOUP =
            registerBlock("lotus_seed_soup", p -> new SoupBlock(p.mapColor(MapColor.WOOD).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)), false);
    public static final DeferredBlock<Block> MUXUE_SOUP =
            registerBlock("muxue_soup", p -> new MuxueSoupBlock(p.mapColor(MapColor.WOOD).instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)), false);

    public static final DeferredBlock<Block> MUXUE_GRASS_BLOCK =
            registerBlock("muxue_grass_block", HayBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(MapColor.SNOW), true);

    public static final DeferredBlock<Block> QUNFANG_SCROLL =
            registerBlock("qunfang_scroll", p -> new QunfangPortalBlock(p.mapColor(MapColor.SAND).noCollision().randomTicks().instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.BLOCK)), false);

    private static BlockBehaviour.Properties logProperties(MapColor topColor, MapColor sideColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? topColor : sideColor)
                .instrument(NoteBlockInstrument.BASS)
                .strength(2.0F)
                .sound(SoundType.WOOD)
                .ignitedByLava();
    }

    private static BlockBehaviour.Properties buttonProperties() {
        return BlockBehaviour.Properties.of().noCollision().strength(0.5F).pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties cutFlowerProperties() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties flowerPotProperties() {
        return BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY);
    }

    private static BlockBehaviour.Properties leafPileProperties(MapColor color) {
        return BlockBehaviour.Properties.of().mapColor(color).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY);
    }

    private static DeferredBlock<Block> registerStair(String name, Supplier<? extends Block> base) {
        DeferredBlock<Block> block = BLOCKS.registerBlock(
                name, properties -> new ModStairBlock(base.get().defaultBlockState(), properties), () -> BlockBehaviour.Properties.ofFullCopy(base.get()));
        ModItems.ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> func, Supplier<BlockBehaviour.Properties> properties, boolean registerItem) {
        DeferredBlock<T> block = BLOCKS.registerBlock(name, func, properties);
        if (registerItem) ModItems.ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> func, boolean registerItem) {
        DeferredBlock<T> block = BLOCKS.registerBlock(name, func);
        if (registerItem) ModItems.ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
