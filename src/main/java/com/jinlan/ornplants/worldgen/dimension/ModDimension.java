package com.jinlan.ornplants.worldgen.dimension;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.worldgen.biome.QunfangWorldBiomesBuilder;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.biome.OverworldBiomes;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TimelineTags;
import net.minecraft.util.ARGB;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.attribute.*;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.timeline.Timeline;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModDimension {
    public static final ResourceKey<LevelStem> THE_QUNFANG =ResourceKey.create(Registries.LEVEL_STEM,
            Identifier.fromNamespaceAndPath(OrnPlants.MODID, "the_qunfang"));
    public static final ResourceKey<Level> THE_QUNFANG_LEVEL =ResourceKey.create(Registries.DIMENSION,
            Identifier.fromNamespaceAndPath(OrnPlants.MODID, "the_qunfang"));
    public static final ResourceKey<DimensionType> THE_QUNFANG_DIMENSION_TYPE =ResourceKey.create(Registries.DIMENSION_TYPE,
            Identifier.fromNamespaceAndPath(OrnPlants.MODID, "the_qunfang_type"));

    public static void bootstrap(BootstrapContext<DimensionType> context) {
        HolderGetter<Timeline> timelines = context.lookup(Registries.TIMELINE);
        HolderGetter<WorldClock> clocks = context.lookup(Registries.WORLD_CLOCK);
        EnvironmentAttributeMap qunfangAttributes = EnvironmentAttributeMap.builder()
                .set(EnvironmentAttributes.FOG_COLOR, -4138753)
                .set(EnvironmentAttributes.SKY_COLOR, OverworldBiomes.calculateSkyColor(0.8F))
                .set(EnvironmentAttributes.AMBIENT_LIGHT_COLOR, -16119286)
                .set(EnvironmentAttributes.CLOUD_COLOR, ARGB.white(0.8F))
                .set(EnvironmentAttributes.CLOUD_HEIGHT, 192.33F)
                .set(EnvironmentAttributes.BACKGROUND_MUSIC, BackgroundMusic.OVERWORLD)
                .set(EnvironmentAttributes.BED_RULE, BedRule.CAN_SLEEP_WHEN_DARK)
                .set(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, false)
                .set(EnvironmentAttributes.NETHER_PORTAL_SPAWNS_PIGLINS, true)
                .set(EnvironmentAttributes.CAN_START_RAID, false)
                .set(EnvironmentAttributes.AMBIENT_SOUNDS, AmbientSounds.LEGACY_CAVE_SETTINGS)
                .build();
        context.register(THE_QUNFANG_DIMENSION_TYPE,
                new DimensionType(
                        false,
                        true,
                        false,
                        false,
                        1.0,
                        -64,
                        384,
                        384,
                        BlockTags.INFINIBURN_OVERWORLD,
                        0.0F,
                        new DimensionType.MonsterSettings(UniformInt.of(0, 7), 0),
                        DimensionType.Skybox.OVERWORLD,
                        CardinalLighting.Type.DEFAULT,
                        qunfangAttributes,
                        timelines.getOrThrow(TimelineTags.IN_OVERWORLD),
                        Optional.of(clocks.getOrThrow(WorldClocks.OVERWORLD))
        ));
    }

    public static void bootstrapLevelStems(BootstrapContext<@NotNull LevelStem> ctx) {
        HolderGetter<@NotNull Biome> biomes = ctx.lookup(Registries.BIOME);

        MultiNoiseBiomeSource source = MultiNoiseBiomeSource.createFromList(
                buildParameterList(biomes));

        NoiseBasedChunkGenerator generator = new NoiseBasedChunkGenerator(
                source,
                ctx.lookup(Registries.NOISE_SETTINGS)
                        .getOrThrow(NoiseGeneratorSettings.OVERWORLD));

        ctx.register(THE_QUNFANG, new LevelStem(
                ctx.lookup(Registries.DIMENSION_TYPE).getOrThrow(THE_QUNFANG_DIMENSION_TYPE),
                generator));
    }

    private static Climate.ParameterList<@NotNull Holder<@NotNull Biome>> buildParameterList(HolderGetter<Biome> biomes) {
        List<Pair<Climate.ParameterPoint, Holder<@NotNull Biome>>> entries = new ArrayList<>();

        collect(entries, biomes, new QunfangWorldBiomesBuilder());

        return new Climate.ParameterList<>(entries);
    }

    private static void collect(List<Pair<Climate.ParameterPoint, Holder<@NotNull Biome>>> out,
                                HolderGetter<@NotNull Biome> biomes,
                                QunfangWorldBiomesBuilder builder) {
        builder.addBiomes(null, pair ->
                out.add(Pair.of(pair.getFirst(), biomes.getOrThrow(pair.getSecond()))));
    }
}
