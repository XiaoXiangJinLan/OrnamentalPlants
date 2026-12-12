package com.jinlan.ornplants;

import com.jinlan.ornplants.block.ModBlocks;
import com.jinlan.ornplants.entity.ModEntities;
import com.jinlan.ornplants.entity.client.BaihuaCatRenderer;
import com.jinlan.ornplants.entity.client.SuyuFoxRenderer;
import com.jinlan.ornplants.entity.client.ZiyingFoxRenderer;
import com.jinlan.ornplants.entity.custom.ModBoat;
import com.jinlan.ornplants.init.ModParticleTypes;
import com.jinlan.ornplants.particle.*;
import com.jinlan.ornplants.util.ModWoodTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import java.util.List;

@Mod(value = OrnPlants.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = OrnPlants.MODID, value = Dist.CLIENT)
public class OrnPlantsClient {
    public OrnPlantsClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    private static FallingLeavesParticle blossomLeaf(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        return new FallingLeavesParticle(level, x, y, z, sprite,
                0.25F, 2.0F, false, true, 1.0F, 0.0F);
    }

    private static FallingLeavesParticle peachLeaf(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        return new FallingLeavesParticle(level, x, y, z, sprite,
                0.25F, 2.0F, false, true, 1.5F, 0.0F);
    }

    private static FallingLeavesParticle doveLeaf(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        return new FallingLeavesParticle(level, x, y, z, sprite,
                0.25F, 2.0F, false, true, 2.0F, 0.0F);
    }

    private static FallingLeavesParticle leaf(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        return new FallingLeavesParticle(level, x, y, z, sprite,
                0.07F, 10.0F, true, false, 2.0F, 0.021F);
    }

    private static FallingLeavesParticle ginkgoLeaf(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        return new FallingLeavesParticle(level, x, y, z, sprite,
                0.07F, 10.0F, true, false, 1.0F, 0.021F);
    }

    private static FallingLeavesParticle camphorLeaf(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        return new FallingLeavesParticle(level, x, y, z, sprite,
                0.07F, 10.0F, true, false, 1.5F, 0.021F);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticleTypes.RED_MEI_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WHITE_MEI_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.PINK_MEI_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.GREEN_CALYX_MEI_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.DOUBLE_PINK_MEI_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.DOUBLE_WHITE_MEI_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.FLAVESCENS_MEI_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.VERSICOLOR_MEI_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.UPRIGHT_CRABAPPLE_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WHITE_CRABAPPLE_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WEEPING_CRABAPPLE_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.PINK_APRICOT_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WHITE_APRICOT_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.CLOUD_APRICOT_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.ORNAMENTAL_PEACH_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> peachLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WILD_PEACH_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> peachLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WHITE_PEACH_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> peachLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.IMMORTAL_PEACH_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> peachLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.PEAR_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.FLOWERING_PURPLE_LEAF_PLUM_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.PURPLE_LEAF_PLUM_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.GOLDEN_OSMANTHUS_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.ORANGE_OSMANTHUS_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WHITE_OSMANTHUS_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.GOLDEN_GINKGO_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> ginkgoLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.YELLOW_CHINESE_PARASOL_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> leaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.SWEETGUM_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> leaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.CAMPHOR_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> camphorLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.DOVE_TREE_BLOSSOM_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> doveLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.CHINABERRY_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.DESERT_POPLAR_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> ginkgoLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.CRAPE_MYRTLE_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.RED_CRAPE_MYRTLE_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.PINK_CRAPE_MYRTLE_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WHITE_CRAPE_MYRTLE_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.CAMELLIA_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> peachLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.WHITE_CAMELLIA_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> peachLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.PINK_CAMELLIA_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> peachLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.VERSICOLOR_CAMELLIA_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> peachLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.TAIWAN_CHERRY_LEAVES.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.BAIHUA_CAT.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.BAIHUA_CAT_PINK.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.BAIHUA_CAT_BLUE.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.BAIHUA_CAT_PURPLE.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.ZIYING_FOX.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.SUYU_FOX.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.ZIYU_YUANYANG.get(),
                (sp) -> (opt, level, x, y, z, xa, ya, za, random) -> blossomLeaf(level, x, y, z, sp.get(random)));
        event.registerSpriteSet(ModParticleTypes.MUXUE.get(),
                (sp) -> (options, level, x, y, z, xa, ya, za, random) ->
                        new SnowParticle(level, x, y, z, sp.get(random))
        );
    }

    public static class ModBoatRenderer extends BoatRenderer {
        public ModBoatRenderer(EntityRendererProvider.Context ctx, ModBoat.Type type, boolean chest) {
            super(ctx, getLayerFor(type, chest));
        }

        private static ModelLayerLocation getLayerFor(ModBoat.Type type, boolean chest) {
            return switch (type) {
                case RED_MEI -> chest ? ModModelLayers.RED_MEI_CHEST_BOAT_LAYER : ModModelLayers.RED_MEI_BOAT_LAYER;
                case WHITE_MEI -> chest ? ModModelLayers.WHITE_MEI_CHEST_BOAT_LAYER : ModModelLayers.WHITE_MEI_BOAT_LAYER;
                case GREEN_CALYX_MEI -> chest ? ModModelLayers.GREEN_CALYX_MEI_CHEST_BOAT_LAYER : ModModelLayers.GREEN_CALYX_MEI_BOAT_LAYER;
                case DOUBLE_PINK_MEI -> chest ? ModModelLayers.DOUBLE_PINK_MEI_CHEST_BOAT_LAYER : ModModelLayers.DOUBLE_PINK_MEI_BOAT_LAYER;
                case CRABAPPLE -> chest ? ModModelLayers.CRABAPPLE_CHEST_BOAT_LAYER : ModModelLayers.CRABAPPLE_BOAT_LAYER;
                case APRICOT -> chest ? ModModelLayers.APRICOT_CHEST_BOAT_LAYER : ModModelLayers.APRICOT_BOAT_LAYER;
                case PEACH -> chest ? ModModelLayers.PEACH_CHEST_BOAT_LAYER : ModModelLayers.PEACH_BOAT_LAYER;
                case PEAR -> chest ? ModModelLayers.PEAR_CHEST_BOAT_LAYER : ModModelLayers.PEAR_BOAT_LAYER;
                case PURPLE_LEAF_PLUM -> chest ? ModModelLayers.PURPLE_LEAF_PLUM_CHEST_BOAT_LAYER : ModModelLayers.PURPLE_LEAF_PLUM_BOAT_LAYER;
                case OSMANTHUS -> chest ? ModModelLayers.OSMANTHUS_CHEST_BOAT_LAYER : ModModelLayers.OSMANTHUS_BOAT_LAYER;
                case GINKGO -> chest ? ModModelLayers.GINKGO_CHEST_BOAT_LAYER : ModModelLayers.GINKGO_BOAT_LAYER;
                case SWEETGUM -> chest ? ModModelLayers.SWEETGUM_CHEST_BOAT_LAYER : ModModelLayers.SWEETGUM_BOAT_LAYER;
                case CHINESE_PARASOL -> chest ? ModModelLayers.CHINESE_PARASOL_CHEST_BOAT_LAYER : ModModelLayers.CHINESE_PARASOL_BOAT_LAYER;
                case CAMPHOR -> chest ? ModModelLayers.CAMPHOR_CHEST_BOAT_LAYER : ModModelLayers.CAMPHOR_BOAT_LAYER;
                case DOVE_TREE -> chest ? ModModelLayers.DOVE_TREE_CHEST_BOAT_LAYER : ModModelLayers.DOVE_TREE_BOAT_LAYER;
                case CHINABERRY -> chest ? ModModelLayers.CHINABERRY_CHEST_BOAT_LAYER : ModModelLayers.CHINABERRY_BOAT_LAYER;
                case DESERT_POPLAR -> chest ? ModModelLayers.DESERT_POPLAR_CHEST_BOAT_LAYER : ModModelLayers.DESERT_POPLAR_BOAT_LAYER;
                case CRAPE_MYRTLE -> chest ? ModModelLayers.CRAPE_MYRTLE_CHEST_BOAT_LAYER : ModModelLayers.CRAPE_MYRTLE_BOAT_LAYER;
            };
        }
    }

    public static class ModModelLayers {
        public static final ModelLayerLocation RED_MEI_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/red_mei"), "main");
        public static final ModelLayerLocation RED_MEI_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/red_mei"), "main");

        public static final ModelLayerLocation WHITE_MEI_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/white_mei"), "main");
        public static final ModelLayerLocation WHITE_MEI_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/white_mei"), "main");

        public static final ModelLayerLocation GREEN_CALYX_MEI_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/green_calyx_mei"), "main");
        public static final ModelLayerLocation GREEN_CALYX_MEI_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/green_calyx_mei"), "main");

        public static final ModelLayerLocation DOUBLE_PINK_MEI_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/double_pink_mei"), "main");
        public static final ModelLayerLocation DOUBLE_PINK_MEI_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/double_pink_mei"), "main");

        public static final ModelLayerLocation CRABAPPLE_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/crabapple"), "main");
        public static final ModelLayerLocation CRABAPPLE_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/crabapple"), "main");

        public static final ModelLayerLocation APRICOT_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/apricot"), "main");
        public static final ModelLayerLocation APRICOT_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/apricot"), "main");

        public static final ModelLayerLocation PEACH_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/peach"), "main");
        public static final ModelLayerLocation PEACH_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/peach"), "main");

        public static final ModelLayerLocation PEAR_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/pear"), "main");
        public static final ModelLayerLocation PEAR_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/pear"), "main");

        public static final ModelLayerLocation PURPLE_LEAF_PLUM_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/purple_leaf_plum"), "main");
        public static final ModelLayerLocation PURPLE_LEAF_PLUM_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/purple_leaf_plum"), "main");

        public static final ModelLayerLocation OSMANTHUS_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/osmanthus"), "main");
        public static final ModelLayerLocation OSMANTHUS_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/osmanthus"), "main");

        public static final ModelLayerLocation GINKGO_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/ginkgo"), "main");
        public static final ModelLayerLocation GINKGO_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/ginkgo"), "main");

        public static final ModelLayerLocation SWEETGUM_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/sweetgum"), "main");
        public static final ModelLayerLocation SWEETGUM_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/sweetgum"), "main");

        public static final ModelLayerLocation CHINESE_PARASOL_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/chinese_parasol"), "main");
        public static final ModelLayerLocation CHINESE_PARASOL_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/chinese_parasol"), "main");

        public static final ModelLayerLocation CAMPHOR_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/camphor"), "main");
        public static final ModelLayerLocation CAMPHOR_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/camphor"), "main");

        public static final ModelLayerLocation DOVE_TREE_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/dove_tree"), "main");
        public static final ModelLayerLocation DOVE_TREE_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/dove_tree"), "main");

        public static final ModelLayerLocation CHINABERRY_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/chinaberry"), "main");
        public static final ModelLayerLocation CHINABERRY_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/chinaberry"), "main");

        public static final ModelLayerLocation DESERT_POPLAR_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/desert_poplar"), "main");
        public static final ModelLayerLocation DESERT_POPLAR_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/desert_poplar"), "main");

        public static final ModelLayerLocation CRAPE_MYRTLE_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "boat/crape_myrtle"), "main");
        public static final ModelLayerLocation CRAPE_MYRTLE_CHEST_BOAT_LAYER = new ModelLayerLocation(
                Identifier.parse(OrnPlants.MODID + ":" + "chest_boat/crape_myrtle"), "main");

    }

    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(BlockTintSources.doubleTallGrass()), ModBlocks.MISCANTHUS.get());
        event.register(List.of(BlockTintSources.foliage()), ModBlocks.GREEN_GINKGO_LEAVES.get());
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

        Sheets.addWoodType(ModWoodTypes.RED_MEI);
        Sheets.addWoodType(ModWoodTypes.WHITE_MEI);
        Sheets.addWoodType(ModWoodTypes.GREEN_CALYX_MEI);
        Sheets.addWoodType(ModWoodTypes.DOUBLE_PINK_MEI);
        Sheets.addWoodType(ModWoodTypes.CRABAPPLE);
        Sheets.addWoodType(ModWoodTypes.APRICOT);
        Sheets.addWoodType(ModWoodTypes.PEACH);
        Sheets.addWoodType(ModWoodTypes.PEAR);
        Sheets.addWoodType(ModWoodTypes.PURPLE_LEAF_PLUM);
        Sheets.addWoodType(ModWoodTypes.OSMANTHUS);
        Sheets.addWoodType(ModWoodTypes.GINKGO);
        Sheets.addWoodType(ModWoodTypes.CHINESE_PARASOL);
        Sheets.addWoodType(ModWoodTypes.SWEETGUM);
        Sheets.addWoodType(ModWoodTypes.CAMPHOR);
        Sheets.addWoodType(ModWoodTypes.DOVE_TREE);
        Sheets.addWoodType(ModWoodTypes.CHINABERRY);
        Sheets.addWoodType(ModWoodTypes.DESERT_POPLAR);
        Sheets.addWoodType(ModWoodTypes.CRAPE_MYRTLE);

        EntityRenderers.register(ModEntities.RED_MEI_BOAT.get(), ctx  -> new ModBoatRenderer(ctx, ModBoat.Type.RED_MEI, false));
        EntityRenderers.register(ModEntities.RED_MEI_CHEST_BOAT.get(), ctx  -> new ModBoatRenderer(ctx, ModBoat.Type.RED_MEI, true));
        EntityRenderers.register(ModEntities.WHITE_MEI_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.WHITE_MEI, false));
        EntityRenderers.register(ModEntities.WHITE_MEI_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.WHITE_MEI, true));
        EntityRenderers.register(ModEntities.GREEN_CALYX_MEI_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.GREEN_CALYX_MEI, false));
        EntityRenderers.register(ModEntities.GREEN_CALYX_MEI_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.GREEN_CALYX_MEI, true));
        EntityRenderers.register(ModEntities.DOUBLE_PINK_MEI_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.DOUBLE_PINK_MEI, false));
        EntityRenderers.register(ModEntities.DOUBLE_PINK_MEI_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.DOUBLE_PINK_MEI, true));
        EntityRenderers.register(ModEntities.CRABAPPLE_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CRABAPPLE, false));
        EntityRenderers.register(ModEntities.CRABAPPLE_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CRABAPPLE, true));
        EntityRenderers.register(ModEntities.APRICOT_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.APRICOT, false));
        EntityRenderers.register(ModEntities.APRICOT_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.APRICOT, true));
        EntityRenderers.register(ModEntities.PEACH_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.PEACH, false));
        EntityRenderers.register(ModEntities.PEACH_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.PEACH, true));
        EntityRenderers.register(ModEntities.PEAR_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.PEAR, false));
        EntityRenderers.register(ModEntities.PEAR_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.PEAR, true));
        EntityRenderers.register(ModEntities.PURPLE_LEAF_PLUM_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.PURPLE_LEAF_PLUM, false));
        EntityRenderers.register(ModEntities.PURPLE_LEAF_PLUM_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.PURPLE_LEAF_PLUM, true));
        EntityRenderers.register(ModEntities.OSMANTHUS_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.OSMANTHUS, false));
        EntityRenderers.register(ModEntities.OSMANTHUS_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.OSMANTHUS, true));
        EntityRenderers.register(ModEntities.GINKGO_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.GINKGO, false));
        EntityRenderers.register(ModEntities.GINKGO_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.GINKGO, true));
        EntityRenderers.register(ModEntities.CHINESE_PARASOL_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CHINESE_PARASOL, false));
        EntityRenderers.register(ModEntities.CHINESE_PARASOL_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CHINESE_PARASOL, true));
        EntityRenderers.register(ModEntities.SWEETGUM_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.SWEETGUM, false));
        EntityRenderers.register(ModEntities.SWEETGUM_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.SWEETGUM, true));
        EntityRenderers.register(ModEntities.CAMPHOR_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CAMPHOR, false));
        EntityRenderers.register(ModEntities.CAMPHOR_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CAMPHOR, true));
        EntityRenderers.register(ModEntities.DOVE_TREE_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.DOVE_TREE, false));
        EntityRenderers.register(ModEntities.DOVE_TREE_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.DOVE_TREE, true));
        EntityRenderers.register(ModEntities.CHINABERRY_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CHINABERRY, false));
        EntityRenderers.register(ModEntities.CHINABERRY_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CHINABERRY, true));
        EntityRenderers.register(ModEntities.DESERT_POPLAR_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.DESERT_POPLAR, false));
        EntityRenderers.register(ModEntities.DESERT_POPLAR_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.DESERT_POPLAR, true));
        EntityRenderers.register(ModEntities.CRAPE_MYRTLE_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CRAPE_MYRTLE, false));
        EntityRenderers.register(ModEntities.CRAPE_MYRTLE_CHEST_BOAT.get(), ctx -> new ModBoatRenderer(ctx, ModBoat.Type.CRAPE_MYRTLE, true));
        EntityRenderers.register(ModEntities.ZIYING_FOX.get(), ZiyingFoxRenderer::new);
        EntityRenderers.register(ModEntities.SUYU_FOX.get(), SuyuFoxRenderer::new);
        EntityRenderers.register(ModEntities.BAIHUA_CAT.get(), BaihuaCatRenderer::new);
        // Some client setup code
        OrnPlants.LOGGER.info("HELLO FROM CLIENT SETUP");
        OrnPlants.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
