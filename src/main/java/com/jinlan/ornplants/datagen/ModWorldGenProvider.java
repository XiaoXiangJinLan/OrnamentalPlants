package com.jinlan.ornplants.datagen;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.worldgen.placement.ModTreePlacement;
import com.jinlan.ornplants.worldgen.placement.ModVegetationPlacement;
import com.jinlan.ornplants.worldgen.biome.ModBiomes;
import com.jinlan.ornplants.worldgen.dimension.ModDimension;
import com.jinlan.ornplants.worldgen.features.ModTreeFeatures;
import com.jinlan.ornplants.worldgen.features.ModVegetationFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModWorldGenProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, context -> {
                ModTreeFeatures.bootstrap(context);
                ModVegetationFeatures.bootstrap(context);
            })
            .add(Registries.PLACED_FEATURE, context -> {
                ModTreePlacement.bootstrap(context);
                ModVegetationPlacement.bootstrap(context);
            })
            .add(Registries.BIOME, ModBiomes::bootstrap)
            .add(Registries.DIMENSION_TYPE, ModDimension::bootstrap)
            .add(Registries.LEVEL_STEM, ModDimension::bootstrapLevelStems);

    public ModWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(OrnPlants.MODID));
    }
}
