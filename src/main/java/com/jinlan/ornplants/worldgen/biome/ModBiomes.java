package com.jinlan.ornplants.worldgen.biome;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.entity.ModEntities;
import com.jinlan.ornplants.worldgen.placement.ModTreePlacement;
import com.jinlan.ornplants.worldgen.placement.ModVegetationPlacement;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.AquaticPlacements;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;

public class ModBiomes {
    public static final ResourceKey<Biome> WHITE_SNOW_RED_MEI = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "white_snow_red_mei"));
    public static final ResourceKey<Biome> FRAGRANT_SNOW_SEA = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "fragrant_snow_sea"));
    public static final ResourceKey<Biome> SNOW_GREETS_SPRING = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "snow_greets_spring"));
    public static final ResourceKey<Biome> HANDONG_LAYUE = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "handong_layue"));
    public static final ResourceKey<Biome> THE_PEACH_BLOSSOM_SPRING = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "the_peach_blossom_spring"));
    public static final ResourceKey<Biome> EVERGREEN_FOREST = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "evergreen_forest"));
    public static final ResourceKey<Biome> LONGEVITY_FOREST = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "longevity_forest"));
    public static final ResourceKey<Biome> COLORED_FOREST = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "colored_forest"));
    public static final ResourceKey<Biome> WUTONG_FOREST = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "wutong_forest"));
    public static final ResourceKey<Biome> FLOWERS_GROVE = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "flowers_grove"));
    public static final ResourceKey<Biome> FLOWERS_FIELDS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "flowers_fields"));
    public static final ResourceKey<Biome> CRABAPPLE_GROVE = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "crabapple_grove"));
    public static final ResourceKey<Biome> CAMELLIA_VALLEY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "camellia_valley"));
    public static final ResourceKey<Biome> RED_CAMELLIA_VALLEY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "red_camellia_valley"));
    public static final ResourceKey<Biome> PINK_CAMELLIA_VALLEY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "pink_camellia_valley"));
    public static final ResourceKey<Biome> RED_HIGHLANDS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "red_highlands"));
    public static final ResourceKey<Biome> PEONY_SEA = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "peony_sea"));
    public static final ResourceKey<Biome> PEONY_MEADOWS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "peony_meadows"));
    public static final ResourceKey<Biome> FURONG_GUO = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "furong_guo"));
    public static final ResourceKey<Biome> YUNMENG_MARSH = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "yunmeng_marsh"));
    public static final ResourceKey<Biome> DESERT_POPLAR_WOODS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "desert_poplar_woods"));
    public static final ResourceKey<Biome> TAMARISK_FIELDS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "tamarisk_fields"));
    public static final ResourceKey<Biome> GOLD_COUNTRY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "gold_country"));
    public static final ResourceKey<Biome> CHINESE_ROSE_FIELDS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "chinese_rose_fields"));
    public static final ResourceKey<Biome> SWEETGUM_WOODS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "sweetgum_woods"));
    public static final ResourceKey<Biome> CHINABERRY_WOODS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "chinaberry_woods"));
    public static final ResourceKey<Biome> SNOW_WOODS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "snow_woods"));
    public static final ResourceKey<Biome> MISCANTHUS_FIELDS = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "miscanthus_fields"));
    public static final ResourceKey<Biome> GINKGO_FOREST = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "ginkgo_forest"));
    public static final ResourceKey<Biome> CROPS_GREEN = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "crops_green"));
    public static final ResourceKey<Biome> DONGLI_SCENERY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "dongli_scenery"));
    public static final ResourceKey<Biome> CRAPE_MYRTLE_GARDEN = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "crape_myrtle_garden"));
    public static final ResourceKey<Biome> PINK_LAND = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "pink_land"));
    public static final ResourceKey<Biome> WHITE_LAND = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "white_land"));
    public static final ResourceKey<Biome> PURPLE_LAND = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "purple_land"));
    public static final ResourceKey<Biome> YELLOW_LAND = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "yellow_land"));
    public static final ResourceKey<Biome> TIANFU_GUO = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "tianfu_guo"));
    public static final ResourceKey<Biome> PURPLE_CLOUD = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "purple_cloud"));
    public static final ResourceKey<Biome> SPRING_RIVER = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "spring_river"));
    public static final ResourceKey<Biome> LOTUS_RIVER = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "lotus_river"));
    public static final ResourceKey<Biome> AUTUMN_RIVER = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "autumn_river"));
    public static final ResourceKey<Biome> JIANGTIAN_MUXUE = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "jiangtian_muxue"));
    public static final ResourceKey<Biome> PENGLAI = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "penglai"));
    public static final ResourceKey<Biome> MOUNT_MEI = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "mount_mei"));
    public static final ResourceKey<Biome> THE_APRICOT_SPRING_PLATEAU = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "the_apricot_spring_plateau"));
    public static final ResourceKey<Biome> AZALEA_FOREST = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "azalea_forest"));
    public static final ResourceKey<Biome> TEN_MILE_GALLERY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "ten_mile_gallery"));
    public static final ResourceKey<Biome> WISTERIA_VALLEY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "wisteria_valley"));
    public static final ResourceKey<Biome> WHITE_WISTERIA_VALLEY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "white_wisteria_valley"));
    public static final ResourceKey<Biome> BLUE_WISTERIA_VALLEY = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "blue_wisteria_valley"));
    public static final ResourceKey<Biome> ZIYING_CAVES = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "ziying_caves"));
    public static final ResourceKey<Biome> SUYU_CAVES = ResourceKey.create(Registries.BIOME,
            Identifier.parse(OrnPlants.MODID + ":" + "suyu_caves"));

    public static void bootstrap(BootstrapContext<Biome> context) {
        context.register(WHITE_SNOW_RED_MEI, meiForest(context, true, false));
        context.register(FRAGRANT_SNOW_SEA, meiForest(context, false, false));
        context.register(SNOW_GREETS_SPRING, meiForest(context, false, true));
        context.register(HANDONG_LAYUE, coldBiome(context));
        context.register(THE_PEACH_BLOSSOM_SPRING, thePeachBlossomSpring(context));
        context.register(EVERGREEN_FOREST, evergreenForest(context, false));
        context.register(LONGEVITY_FOREST, evergreenForest(context, true));
        context.register(COLORED_FOREST, coloredForest(context, true));
        context.register(WUTONG_FOREST, coloredForest(context, false));
        context.register(FLOWERS_GROVE, flowersGrove(context, false, false));
        context.register(FLOWERS_FIELDS, flowersGrove(context, false, true));
        context.register(CRABAPPLE_GROVE, flowersGrove(context, true, false));
        context.register(CAMELLIA_VALLEY, camelliaValley(context, false, false));
        context.register(RED_CAMELLIA_VALLEY, camelliaValley(context, true, false));
        context.register(PINK_CAMELLIA_VALLEY, camelliaValley(context, false, true));
        context.register(RED_HIGHLANDS, redHighlands(context));
        context.register(PEONY_SEA, peonyBiome(context, true));
        context.register(PEONY_MEADOWS, peonyBiome(context, false));
        context.register(FURONG_GUO, wetBiome(context, false));
        context.register(YUNMENG_MARSH, wetBiome(context, true));
        context.register(DESERT_POPLAR_WOODS, desertBiome(context, false, false));
        context.register(TAMARISK_FIELDS, desertBiome(context, false, true));
        context.register(GOLD_COUNTRY, desertBiome(context, true, false));
        context.register(CHINESE_ROSE_FIELDS, roseBiome(context, false));
        context.register(SWEETGUM_WOODS, roseBiome(context, true));
        context.register(DONGLI_SCENERY, flowersFields(context, false));
        context.register(CRAPE_MYRTLE_GARDEN, flowersFields(context, true));
        context.register(CHINABERRY_WOODS, flowersWoods(context, false));
        context.register(SNOW_WOODS, flowersWoods(context, true));
        context.register(MISCANTHUS_FIELDS, miscanthusFields(context, false));
        context.register(GINKGO_FOREST, miscanthusFields(context, true));
        context.register(CROPS_GREEN, plainBiome(context, true));
        context.register(TIANFU_GUO, plainBiome(context, false));
        context.register(PINK_LAND, landBiome(context, true, false, false));
        context.register(WHITE_LAND, landBiome(context, false, true, false));
        context.register(PURPLE_LAND, landBiome(context, false, false, true));
        context.register(YELLOW_LAND, landBiome(context, false, false, false));
        context.register(PURPLE_CLOUD, purpleCloud(context));
        context.register(SPRING_RIVER, riverBiome(context, false, false, false));
        context.register(LOTUS_RIVER, riverBiome(context, true, false, false));
        context.register(AUTUMN_RIVER, riverBiome(context, false, true, false));
        context.register(JIANGTIAN_MUXUE, riverBiome(context, true, false, true));
        context.register(PENGLAI, penglai(context));
        context.register(MOUNT_MEI, mountMei(context));
        context.register(THE_APRICOT_SPRING_PLATEAU, theApricotSpringPlateau(context));
        context.register(AZALEA_FOREST, azaleaForest(context));
        context.register(TEN_MILE_GALLERY, tenMileGallery(context));
        context.register(WISTERIA_VALLEY, wisteriaBiome(context, false, false));
        context.register(WHITE_WISTERIA_VALLEY, wisteriaBiome(context, true, false));
        context.register(BLUE_WISTERIA_VALLEY, wisteriaBiome(context, false, true));
        context.register(ZIYING_CAVES, cavesBiome(context, false));
        context.register(SUYU_CAVES, cavesBiome(context, true));
    }

    private static Biome.BiomeBuilder baseBiome(float temperature, float downfall, int waterFogColor, int skyColor, int fogColor) {
        return new Biome.BiomeBuilder()
                .hasPrecipitation(true)
                .temperature(temperature)
                .downfall(downfall)
                .setAttribute(EnvironmentAttributes.WATER_FOG_COLOR, waterFogColor)
                .setAttribute(EnvironmentAttributes.SKY_COLOR, skyColor)
                .setAttribute(EnvironmentAttributes.FOG_COLOR, fogColor)
                .specialEffects(new BiomeSpecialEffects.Builder().waterColor(4159204).build());
    }

    public static void globalOverworldGeneration(BiomeGenerationSettings.Builder builder) {
        BiomeDefaultFeatures.addDefaultCarversAndLakes(builder);
        BiomeDefaultFeatures.addDefaultCrystalFormations(builder);
        BiomeDefaultFeatures.addDefaultMonsterRoom(builder);
        BiomeDefaultFeatures.addDefaultUndergroundVariety(builder);
        BiomeDefaultFeatures.addDefaultSprings(builder);
        BiomeDefaultFeatures.addSurfaceFreezing(builder);
    }

    private static Biome meiForest(BootstrapContext<Biome> context, boolean isRed, boolean isSpring) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.caveSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 4, 6))
                .addSpawn(MobCategory.CREATURE, 2, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 2, 4))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4));
        if (isSpring) {
            spawnBuilder.addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));
        }

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        if (isRed) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_RED_MEI_SNOW_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.RED_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WINTERSWEET_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FERN);
        } else if (isSpring) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SNOW_RED_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SNOW_DOUBLE_PINK_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SNOW_DOUBLE_WHITE_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SNOW_PINK_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SNOW_WHITE_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SNOW_GREEN_CALYX_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SNOW_FLAVESCENS_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SNOW_VERSICOLOR_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FLOWER_SNOW_SPRING_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FERN_3);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DOUBLE_WHITE_MEI_SNOW);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_MEI_SNOW);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_WEEPING_MEI_SNOW);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GREEN_WEEPING_MEI_SNOW);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FRAGRANT_SNOW_PETALS_PATCH_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FERN_1);
        }
        float f = isSpring ? 0.05f : 0.0f;
        return baseBiome(f,0.8f, 329011, 8560639, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build()).build();
    }

    private static Biome coldBiome(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.caveSpawns(spawnBuilder);
        BiomeDefaultFeatures.monsters(spawnBuilder, 95, 5, 0, 20, false);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 10, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 2, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 2, 4))
                .addSpawn(MobCategory.MONSTER, 80, new MobSpawnSettings.SpawnerData(EntityType.STRAY, 4, 4));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addMossyStoneBlock(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS, ModVegetationPlacement.STONE_PLACED);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WINTERSWEET_COLD);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FERN_1);
        return baseBiome(-0.4f, 0.4f, 329011, 8560639, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build()).build();
    }

    private static Biome thePeachBlossomSpring(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.caveSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4))
                .addSpawn(MobCategory.CREATURE, 3, new MobSpawnSettings.SpawnerData(EntityType.FROG, 2, 3))
                .addSpawn(MobCategory.CREATURE, 8, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 2, 3))
                .addSpawn(MobCategory.WATER_CREATURE, 2, new MobSpawnSettings.SpawnerData(EntityType.SQUID, 1, 4))
                .addSpawn(MobCategory.WATER_AMBIENT, 5, new MobSpawnSettings.SpawnerData(EntityType.SALMON, 1, 5));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WILD_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ORNAMENTAL_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CAMPHOR_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_WILD_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEACH_PINK_PETALS_PATCH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SMALL_FLOWERS_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_FLOWERS_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BAMBOO_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FOREST_3);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, AquaticPlacements.SEAGRASS_RIVER);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEACH_PETALS);

        return baseBiome(0.6f, 0.8f, 0x925F9B, 0xFFCCDD, 0xFFE5EA)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder()).waterColor(0x93A0F3).build())
                .build();
    }

    private static Biome evergreenForest(BootstrapContext<Biome> context, boolean isLongevity) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4));
        if (isLongevity) {
            spawnBuilder.addSpawn(MobCategory.CREATURE, 8, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4));
        } else {
            spawnBuilder.addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4));
        }

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        if (isLongevity) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_CAMPHOR_LONGEVITY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_GREEN_GINKGO_LONGEVITY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.MEGA_PINE_LONGEVITY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_FOREST_PLACED);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_CAMPHOR_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CAMPHOR_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GREEN_CHINESE_PARASOL_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GREEN_GINKGO_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DOVE_TREE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.HARDY_BANANA_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LILY_OF_THE_VALLEY_FOREST_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.ORCHID_FOREST_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LOTUS_PLACED);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SPRING_CYMBIDIUM_FOREST_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SUMMER_CYMBIDIUM_FOREST_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WINTER_CYMBIDIUM_FOREST_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FOREST_1);

        return baseBiome(0.7f, 0.8f, 329011, 7972607, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FOREST))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .build();
    }

    private static Biome coloredForest(BootstrapContext<Biome> context, boolean isColored) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, ModVegetationPlacement.COARSE_DIRT_PATCH_PLACED);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        if (isColored) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.YELLOW_CHINESE_PARASOL_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_GINKGO_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SWEETGUM_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_OSMANTHUS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PURPLE_LEAF_PLUM_PLACED);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.YELLOW_CHINESE_PARASOL_PLACED2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GREEN_CHINESE_PARASOL_PLACED2);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.XIHU_LIUYUE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_CHRYSANTHEMUM_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BLACK_CHRYSANTHEMUM_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_CHRYSANTHEMUM_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_CHRYSANTHEMUM_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.COTTON_ROSE_FOREST_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LEAF_RIVER_0);
        if (isColored) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LEAF_RIVER_1);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LEAF_RIVER_2);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FOREST_2);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);

        return baseBiome(0.5f, 0.6f, 329011, 7972607, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(4159204).grassColorOverride(isColored ? 16763904 : 0xFFAF00).foliageColorOverride(0xF58931).build())
                .build();
    }

    private static Biome flowersGrove(BootstrapContext<Biome> context, boolean isCrabapple, boolean isFields) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.caveSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4));
        if (isCrabapple) {
            spawnBuilder.addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));
        } else {
            spawnBuilder.addSpawn(MobCategory.CREATURE, 10, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));
        }

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        if (isCrabapple) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WEEPING_CRABAPPLE_GROVE);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.UPRIGHT_CRABAPPLE_GROVE);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_PINK_GROVE);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WU_HUA_LONG_YU_PEONY_GROVE);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_TREE_PINK_GROVE);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_PETALS_CRABAPPLE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEACH_PETALS_RIVER);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
        } else {
            if (isFields) {
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_CRABAPPLE_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WEEPING_CRABAPPLE_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_APRICOT_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ORNAMENTAL_PEACH_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ORANGE_OSMANTHUS_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PEAR_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.FLOWERING_PURPLE_LEAF_PLUM_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHINABERRY_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WISTERIA_TREE_FIELDS);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TAIWAN_CHERRY_FIELDS);
            } else {
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_CRABAPPLE_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WEEPING_CRABAPPLE_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_APRICOT_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ORNAMENTAL_PEACH_GROVE_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ORANGE_OSMANTHUS_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PEAR_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.FLOWERING_PURPLE_LEAF_PLUM_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHINABERRY_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WISTERIA_TREE_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TAIWAN_CHERRY_PLACED);
            }
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CYMBIDIUM_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LIGHT_PEONY_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.INK_PEONY_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.AZALEA_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_NARCISSUS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.MOTH_ORCHID_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FOUNTAIN_GRASS_GROVE);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BRANCHY_TAMARISK_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_TREE_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_ROSE_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CAMELLIA_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_CAMELLIA_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_CAMELLIA_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CRAPE_MYRTLE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.COTTON_ROSE_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.HOLLYHOCK_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WINTERSWEET_GROVE);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WOOD_SORREL_PATCH_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SMALL_FLOWERS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SMALL_BLUE_FLOWERS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SMALL_WHITE_FLOWERS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TULIP_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_FLOWERS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_FLOWERS_GROVE_2_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEACH_PINK_PETALS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FRAGRANT_SNOW_PETALS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SPRING_PETALS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_PETALS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WILDFLOWERS_GROVE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LOTUS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LOTUS_RIVER_PLACED);
        }
        if (isFields) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_GROVE);
        }

        return baseBiome(0.7f, 0.8f, 6141935, 8103167, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(6141935).foliageColorOverride(0xFFB0B0).build())
                .build();
    }

    private static Biome camelliaValley(BootstrapContext<Biome> context, boolean isRed, boolean isPink) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 1, new MobSpawnSettings.SpawnerData(EntityType.DONKEY, 1, 3))
                .addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        if (isRed) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.RED_CAMELLIA_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_RED_CAMELLIA_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CAMELLIA_TREE_PLACED);
        } else if (isPink) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_CAMELLIA_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_PINK_CAMELLIA_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_CAMELLIA_TREE_PLACED);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_CAMELLIA_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_WHITE_CAMELLIA_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_CAMELLIA_TREE_PLACED);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_APRICOT_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CAMPHOR_VALLEY_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LOTUS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_VALLY);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);

        return baseBiome(0.7f, 0.8f, 329011, 8103167, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build()).build();
    }

    private static Biome redHighlands(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.caveSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addExtraEmeralds(biomeBuilder);
        BiomeDefaultFeatures.addInfestedStone(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.RED_AZALEA_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.MAYING_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.RED_AZALEA_RED_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.MAYING_RHODODENDRON_RED_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.RED_MEI_RED_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ORNAMENTAL_PEACH_RED_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_HIGHLAND);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);

        return baseBiome(0.5f, 0.4f, 329011, 8103167, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build()).build();
    }

    private static Biome peonyBiome(BootstrapContext<Biome> context, boolean isTreePeony) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.plainsSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.HORSE, 2, 6))
                .addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        if (isTreePeony) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WEEPING_CRABAPPLE_PEONY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_SEA_HERBACEOUS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_SEA_YELLOW);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_SEA_PURPLE);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_SEA_PINK);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_SEA_RED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_SEA_GREEN);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.UPRIGHT_CRABAPPLE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_CRABAPPLE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_PINK_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_LIGHT_PINK_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_RED_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_PURPLE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_YELLOW_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_WHITE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_BLUE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_GREEN_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_MEADOWS);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);

        return baseBiome(0.7f, 0.4f, 329011, 7907327, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(4159204).foliageColorOverride(0xFFCDEB).build())
                .build();
    }

    private static Biome landBiome(BootstrapContext<Biome> context, boolean isPink, boolean isWhite, boolean isPurple) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.plainsSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        if (isPink) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BRANCHY_TAMARISK_LAND_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_MOTH_ORCHID_LAND_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_CHRYSANTHEMUM_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_FOUNTAIN_GRASS_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_WOOD_SORREL_PATCH_PLACED);
        } else if (isWhite) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_MOTH_ORCHID_LAND_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_CHRYSANTHEMUM_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_FOUNTAIN_GRASS_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_TULIP_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_WOOD_SORREL_PATCH_PLACED);
        } else if (isPurple) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_FOUNTAIN_GRASS_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_MOTH_ORCHID_LAND_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_CHRYSANTHEMUM_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.ALLIUM_LAND);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GOLDEN_MOTH_ORCHID_LAND_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GOLDEN_CHINESE_NARCISSUS_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.DANDELION_LAND);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.YELLOW_WOOD_SORREL_PATCH_PLACED);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);

        return baseBiome(0.7f, 0.4f, 329011, 7907327, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build()).build();
    }

    private static Biome wetBiome(BootstrapContext<Biome> context, boolean isYunmeng) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 1, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4))
                .addSpawn(MobCategory.CREATURE, 1, new MobSpawnSettings.SpawnerData(EntityType.FOX, 1, 2))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FROG, 2, 3))
                .addSpawn(MobCategory.WATER_CREATURE, 2, new MobSpawnSettings.SpawnerData(EntityType.SQUID, 1, 4))
                .addSpawn(MobCategory.WATER_AMBIENT, 5, new MobSpawnSettings.SpawnerData(EntityType.SALMON, 1, 5));
        if (isYunmeng) {
            BiomeDefaultFeatures.swampSpawns(spawnBuilder, 70);
            spawnBuilder.addSpawn(MobCategory.CREATURE, 40, new MobSpawnSettings.SpawnerData(EntityType.PARROT, 1, 2));
        } else {
            BiomeDefaultFeatures.caveSpawns(spawnBuilder);
        }

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_PUMPKIN);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_SUGAR_CANE);
        BiomeDefaultFeatures.addMangroveSwampExtraVegetation(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LOTUS_PLACED);
        if (isYunmeng) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SUMMER_CYMBIDIUM_YUNMENG_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DOUBLE_PINK_MEI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CAMPHOR_YUNMENG_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.COTTON_ROSE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.MOTTLED_BAMBOO_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BLACK_BAMBOO_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FURONG);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_FERN_2);

        return baseBiome(0.5f, 0.8f, 329011, 8233983, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_SWAMP))
                .setAttribute(EnvironmentAttributes.INCREASED_FIRE_BURNOUT, true)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .build();
    }

    private static Biome desertBiome(BootstrapContext<Biome> context, boolean isGold, boolean isTamarisk) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.desertSpawns(spawnBuilder);
        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        BiomeDefaultFeatures.addFossilDecoration(biomeBuilder);
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        if (isGold) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_MEI_GOLD_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_CRABAPPLE_GOLD_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GOLDEN_BRANCHY_TAMARISK_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GOLDEN_BRANCHY_TAMARISK_PLACED_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GOLDEN_DANDELION);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_DESERT);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DESERT_POPLAR_0_PLACED);
            if (isTamarisk) {
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BRANCHY_TAMARISK_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BRANCHY_TAMARISK_PLACED_2);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BRANCHY_TAMARISK_PLACED_3);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DESERT_POPLAR_4_PLACED);
            } else {
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DESERT_POPLAR_1_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DESERT_POPLAR_2_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DESERT_POPLAR_3_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.DEAD_BUSH);
            }
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BRANCHY_TAMARISK_PLACED_4);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.DRY_GRASS);
        }
        float t = isGold ? 1.5f : 2.0f;
        float f = isTamarisk ? 0.2f : 0.0f;
        return baseBiome(t, f, 329011, 7254527, 12638463)
                .hasPrecipitation(false)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_DESERT))
                .setAttribute(EnvironmentAttributes.SNOW_GOLEM_MELTS, true)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .build();
    }

    private static Biome roseBiome(BootstrapContext<Biome> context, boolean isWoods) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        if (isWoods) {
            BiomeDefaultFeatures.farmAnimals(spawnBuilder);
            BiomeDefaultFeatures.commonSpawns(spawnBuilder);
            spawnBuilder.addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4));
        } else {
            BiomeDefaultFeatures.plainsSpawns(spawnBuilder);
            spawnBuilder.addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.HORSE, 2, 6));
        }
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        if (isWoods) {
            biomeBuilder.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, ModVegetationPlacement.COARSE_DIRT_PATCH_PLACED);
            BiomeDefaultFeatures.addBushes(biomeBuilder);
            BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
            BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BERRY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SWEETGUM_ROSE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CAMPHOR_ROSE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_ROSE_WOODS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FLOWER_WOODS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LEAF_RIVER_1);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_ROSE_PLACED_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_ROSE_PLACED_3);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_ROSE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_CHINESE_ROSE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.YELLOW_CHINESE_ROSE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_CHINESE_ROSE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_CHINESE_ROSE_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.ROSE_BUSH);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);

        return baseBiome(0.7f, 0.4f, 329011, 7907327, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(4159204).foliageColorOverride(0xE00A0A).build())
                .build();
    }

    private static Biome flowersFields(BootstrapContext<Biome> context, boolean isCrapeMyrtle) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4))
                .addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        if (isCrapeMyrtle) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CRAPE_MYRTLE_TREE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.RED_CRAPE_MYRTLE_TREE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_CRAPE_MYRTLE_TREE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_CRAPE_MYRTLE_TREE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SMALL_CRAPE_MYRTLE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SMALL_RED_CRAPE_MYRTLE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SMALL_PINK_CRAPE_MYRTLE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SMALL_WHITE_CRAPE_MYRTLE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CRAPE_MYRTLE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.RED_CRAPE_MYRTLE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_CRAPE_MYRTLE_GARDEN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_CRAPE_MYRTLE_GARDEN);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_DONGLI_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_DONGLI_PLACED_1);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_DONGLI_PLACED_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_DONGLI_PLACED_3);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);

        return baseBiome(0.7f, 0.4f, 329011, 7907327, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(4159204).grassColorOverride(11983713).foliageColorOverride(11983713).build())
                .build();
    }

    private static Biome flowersWoods(BootstrapContext<Biome> context, boolean isPear) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        if (isPear) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PEAR_WOODS);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_NARCISSUS_WOODS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LILY_OF_THE_VALLEY_WOODS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_MOTH_ORCHID_WOODS_PLACED);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.AUTUMN_CYMBIDIUM_PlAIN_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FOUNTAIN_GRASS_WOODS);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FOUNTAIN_GRASS_WOODS_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_FOUNTAIN_GRASS_WOODS);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_FOUNTAIN_GRASS_WOODS_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHINABERRY_WOODS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHINABERRY_SMALL_PLACED);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CAMPHOR_WOODS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.SMALL_CAMPHOR_WOODS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_WOODS);

        return baseBiome(0.6f, 0.8f, 329011, 7972607, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .build();
    }

    private static Biome miscanthusFields(BootstrapContext<Biome> context, boolean isForest) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.plainsSpawns(spawnBuilder);
        if (isForest) {
            spawnBuilder.addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4));
        }
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, ModVegetationPlacement.COARSE_DIRT_PATCH_PLACED);
        if (isForest) {
            BiomeDefaultFeatures.addBushes(biomeBuilder);
            BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
            BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_GINKGO_FOREST);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GOLDEN_MISCANTHUS_FOREST);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GINKGO_FOREST_FLOWER);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LEAF_RIVER_2);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GOLDEN_MISCANTHUS);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);

        return baseBiome(0.7f, 0.7f, 329011, 7907327, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(4159204).grassColorOverride(0xEBE17D).foliageColorOverride(0xECC333).build())
                .build();
    }

    private static Biome plainBiome(BootstrapContext<Biome> context, boolean isCrops) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.caveSpawns(spawnBuilder);
        if (!isCrops) {
            spawnBuilder.addSpawn(MobCategory.CREATURE, 80, new MobSpawnSettings.SpawnerData(EntityType.PANDA, 1, 2));
        }
        spawnBuilder.addSpawn(MobCategory.CREATURE, 1, new MobSpawnSettings.SpawnerData(EntityType.DONKEY, 1, 3))
                .addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        if (isCrops) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FOUNTAIN_GRASS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.AUTUMN_CYMBIDIUM_PlAIN_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_ROSE_PLAIN_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.MISCANTHUS);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.FLOWERS_PLAIN);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CAMPHOR_PLAIN_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHINABERRY_PLAIN_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_WHITE_OSMANTHUS_PLAIN);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DOVE_TREE_TIANFU);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.COTTON_ROSE_TIANFU_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.HOLLYHOCK_TIANFU_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BLACK_BAMBOO_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BAMBOO_PLACED);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);

        return baseBiome(0.8f, 0.8f, 329011, 7907327, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build()).build();
    }

    private static Biome wisteriaBiome(BootstrapContext<Biome> context, boolean isWhite, boolean isBlue) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 40, new MobSpawnSettings.SpawnerData(EntityType.PARROT, 1, 2))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, ModVegetationPlacement.COARSE_DIRT_PATCH_PLACED_2);
        biomeBuilder.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, ModVegetationPlacement.ROOTED_DIRT_PATCH_PLACE);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        if (isWhite) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_WHITE_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_WHITE_WISTERIA_TREE_VALLEY_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_MOTH_ORCHID_VALLEY_PLACED);
        } else if (isBlue) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.BLUE_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_BLUE_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_BLUE_WISTERIA_TREE_VALLEY_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BLUE_ORCHID_VALLEY);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PURPLE_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.RED_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_PURPLE_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_RED_WISTERIA_TREE_VALLEY);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_WISTERIA_TREE_VALLEY_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_PURPLE_WISTERIA_TREE_VALLEY_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.TALL_RED_WISTERIA_TREE_VALLEY_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_MOTH_ORCHID_VALLEY_PLACED);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_VALLY);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
        biomeBuilder.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS, ModVegetationPlacement.GLOWSTONE_LOGS);
        biomeBuilder.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS, ModVegetationPlacement.GLOWSTONE_GRASS);

        BiomeSpecialEffects.Builder effectsBuilder = new BiomeSpecialEffects.Builder();
        effectsBuilder.waterColor(4159204);
        if (isBlue) {
            effectsBuilder.foliageColorOverride(0xA7A7E9);
        } else if (!isWhite) {
            effectsBuilder.foliageColorOverride(0xAF8EDA);
        }
        return baseBiome(0.9f, 0.9f, 329011, 7842047, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .setAttribute(EnvironmentAttributes.INCREASED_FIRE_BURNOUT, true)
                .specialEffects(effectsBuilder.build())
                .build();
    }

    private static Biome purpleCloud(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        BiomeDefaultFeatures.addExtraEmeralds(biomeBuilder);
        BiomeDefaultFeatures.addInfestedStone(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PURPLE_LEAF_PLUM_CLOUD_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.FLOWERING_PURPLE_LEAF_PLUM_CLOUD_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_CHRYSANTHEMUM_WOODS);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_MOTH_ORCHID_CLOUD_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_WOODS);

        return baseBiome(0.7f, 0.6f, 329011, 0xCAA8E5, 0xEFD7F7)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(4159204).foliageColorOverride(0xD06E96).build())
                .build();
    }

    private static Biome riverBiome(BootstrapContext<Biome> context, boolean isLotus, boolean isAutumn, boolean isSnow) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        spawnBuilder.addSpawn(MobCategory.WATER_CREATURE, 2, new MobSpawnSettings.SpawnerData(EntityType.SQUID, 1, 4))
                .addSpawn(MobCategory.WATER_AMBIENT, 5, new MobSpawnSettings.SpawnerData(EntityType.SALMON, 1, 5));
        BiomeDefaultFeatures.caveSpawns(spawnBuilder);

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        if (isSnow) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.MUXUE_GRASS_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_MUXUE_GRASS_PLACED);
        } else {
            if (isLotus) {
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.ORCHID_FOREST_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LOTUS_RIVER_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WATERLILY_RIVER);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SUMMER_CYMBIDIUM_FOREST_PLACED);
            } else if (isAutumn) {
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_GROVE_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.COTTON_ROSE_FOREST_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.AUTUMN_CYMBIDIUM_PlAIN_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LEAF_RIVER_0);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LEAF_RIVER_1);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.LEAF_RIVER_2);
            } else {
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_MEI_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_MEI_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CYMBIDIUM_RIVER_PLACED);
                biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEACH_PETALS_RIVER);
            }
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, AquaticPlacements.SEAGRASS_RIVER);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);

        float f = isSnow ? 0.0f : 0.5f;
        BiomeSpecialEffects.Builder effectsBuilder = new BiomeSpecialEffects.Builder();
        effectsBuilder.waterColor(isSnow ? 3750089 : 4159204);
        if (isAutumn) {
            effectsBuilder.grassColorOverride(0xFFE050);
            effectsBuilder.foliageColorOverride(0xE03010);
        }
        return baseBiome(f, 0.6f, 329011, isSnow ? 0xA3C0FF : 8103167, 12638463)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects(effectsBuilder.build())
                .build();
    }

    private static Biome penglai(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 4, 6))
                .addSpawn(MobCategory.CREATURE, 3, new MobSpawnSettings.SpawnerData(EntityType.FROG, 2, 3))
                .addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_WEEPING_MEI_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GREEN_WEEPING_MEI_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.VERSICOLOR_WEEPING_MEI_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.IMMORTAL_PEACH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CLOUD_APRICOT_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.UPRIGHT_CRABAPPLE_PENGLAI);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WEEPING_CRABAPPLE_PENGLAI);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_PENGLAI_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PEONY_TREE_PENGLAI_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_ROSE_PENGLAI_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_WOODS);

        return baseBiome(0.5f, 0.5f, 329011, 8103167, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST))
                .setAttribute(EnvironmentAttributes.INCREASED_FIRE_BURNOUT, true)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .build();
    }

    private static Biome mountMei(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.caveSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 5, new MobSpawnSettings.SpawnerData(EntityType.GOAT, 1, 3))
                .addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 4, 6))
                .addSpawn(MobCategory.CREATURE, 2, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 2, 4))
                .addSpawn(MobCategory.CREATURE, 2, new MobSpawnSettings.SpawnerData(EntityType.FOX, 2, 4));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addFrozenSprings(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, true);
        BiomeDefaultFeatures.addExtraEmeralds(biomeBuilder);
        BiomeDefaultFeatures.addInfestedStone(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GREEN_CALYX_MEI_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.FLAVESCENS_MEI_PLACED);

        return baseBiome(-0.1f, 0.8f, 329011, 8495359, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_GROVE))
                .setAttribute(EnvironmentAttributes.INCREASED_FIRE_BURNOUT, true)
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build()).build();
    }

    private static Biome theApricotSpringPlateau(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();

        BiomeDefaultFeatures.plainsSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 1, new MobSpawnSettings.SpawnerData(EntityType.FOX, 1, 2))
                .addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 1, new MobSpawnSettings.SpawnerData(EntityType.WOLF, 4, 4))
                .addSpawn(MobCategory.CREATURE, 6, new MobSpawnSettings.SpawnerData(ModEntities.BAIHUA_CAT.get(), 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addExtraEmeralds(biomeBuilder);
        BiomeDefaultFeatures.addInfestedStone(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_APRICOT_PLATEAU_1);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_APRICOT_PLATEAU_1);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_APRICOT_PLATEAU_2);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_APRICOT_PLATEAU_2);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SPRING_PETALS_PATCH_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_WOODS);

        return baseBiome(0.5f, 0.8f, 6141935, 8103167, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(6141935).grassColorOverride(11983713).foliageColorOverride(11983713).build())
                .build();
    }

    private static Biome azaleaForest(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3))
                .addSpawn(MobCategory.CREATURE, 2, new MobSpawnSettings.SpawnerData(EntityType.FOX, 1, 2));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addExtraEmeralds(biomeBuilder);
        BiomeDefaultFeatures.addInfestedStone(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.AZALEA_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.RED_AZALEA_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.MAYING_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DEWDROP_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHARMING_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GREAT_WHITE_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PURPLE_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHINESE_AZALEA_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.RED_AZALEA_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.MAYING_RHODODENDRON_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.DEWDROP_RHODODENDRON_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHARMING_RHODODENDRON_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GREAT_WHITE_RHODODENDRON_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PURPLE_RHODODENDRON_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_RHODODENDRON_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHINESE_AZALEA_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.AZALEA_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_HIGHLAND);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);

        return baseBiome(0.5f, 0.4f, 329011, 8103167, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .build();
    }

    private static Biome tenMileGallery(BootstrapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.farmAnimals(spawnBuilder);
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        spawnBuilder.addSpawn(MobCategory.CREATURE, 4, new MobSpawnSettings.SpawnerData(EntityType.RABBIT, 2, 3));

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addBushes(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, false);
        BiomeDefaultFeatures.addExtraEmeralds(biomeBuilder);
        BiomeDefaultFeatures.addInfestedStone(biomeBuilder);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_GOLDEN_OSMANTHUS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_ORANGE_OSMANTHUS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ANCIENT_WHITE_OSMANTHUS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GOLDEN_OSMANTHUS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.ORANGE_OSMANTHUS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.WHITE_OSMANTHUS_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.RED_AZALEA_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.MAYING_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.DEWDROP_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHARMING_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.GREAT_WHITE_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PURPLE_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.PINK_RHODODENDRON_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModTreePlacement.CHINESE_AZALEA_TREE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CHRYSANTHEMUM_GALLERY_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.AZALEA_GALLERY);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_CAMELLIA_GALLERY);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.MOTH_ORCHID_TEM_MILE_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BLACK_BAMBOO_GALLERY_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.BLACK_BAMBOO_SAPLING_PLACED);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_HIGHLAND);
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.TALL_GRASS);

        return baseBiome(0.5f, 0.5f, 329011, 8103167, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_FLOWER_FOREST))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .build();
    }

    private static Biome cavesBiome(BootstrapContext<Biome> context, boolean isWhite) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.commonSpawns(spawnBuilder);
        if (isWhite) {
            spawnBuilder.addSpawn(MobCategory.MONSTER, 100, new MobSpawnSettings.SpawnerData(ModEntities.SUYU_FOX.get(), 1, 2));
        } else {
            spawnBuilder.addSpawn(MobCategory.MONSTER, 100, new MobSpawnSettings.SpawnerData(ModEntities.ZIYING_FOX.get(), 1, 2));
        }

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE), context.lookup(Registries.CONFIGURED_CARVER));
        globalOverworldGeneration(biomeBuilder);
        BiomeDefaultFeatures.addDefaultOres(biomeBuilder);
        BiomeDefaultFeatures.addDefaultSoftDisks(biomeBuilder);
        BiomeDefaultFeatures.addDefaultMushrooms(biomeBuilder);
        BiomeDefaultFeatures.addDefaultExtraVegetation(biomeBuilder, false);
        if (isWhite) {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_WISTERIA_1);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_WISTERIA_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_WISTERIA_3);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.SUYU_BEADLIGHT_CAVES_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_CRAPE_MYRTLE_CAVES_2);
        } else {
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WISTERIA_1);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WISTERIA_2);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WISTERIA_3);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WISTERIA_4);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WISTERIA_5);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.ZIYING_BEADLIGHT_CAVES_PLACED);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.CRAPE_MYRTLE_CAVES);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.RED_CRAPE_MYRTLE_CAVES);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.PINK_CRAPE_MYRTLE_CAVES);
            biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.WHITE_CRAPE_MYRTLE_CAVES);
        }
        biomeBuilder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModVegetationPlacement.GRASS_PLAIN);
        float f = isWhite ? 0.3f : 0.5f;
        return baseBiome(f, 0.5f, 329011, 8103167, 12638463)
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(SoundEvents.MUSIC_BIOME_LUSH_CAVES))
                .generationSettings(biomeBuilder.build()).mobSpawnSettings(spawnBuilder.build())
                .build();
    }
}
