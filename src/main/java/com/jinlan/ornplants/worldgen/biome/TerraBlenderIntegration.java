package com.jinlan.ornplants.worldgen.biome;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.config.BiomeConfigManager;
import com.jinlan.ornplants.worldgen.biome.surface.ModSurfaceRules;
import net.minecraft.resources.Identifier;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;

public class TerraBlenderIntegration {
    public static void registerBiomes() {
        int overworldWeight = BiomeConfigManager.getOverworldBiomesWeight();
        int secondOverworldWeight = BiomeConfigManager.getSecondOverworldBiomesWeight();
        int thirdOverworldWeight = BiomeConfigManager.getThirdOverworldBiomesWeight();

        Regions.register(new OverworldBiomesRegion(
                Identifier.parse(OrnPlants.MODID + ":" + "overworld_biomes"), overworldWeight));
        Regions.register(new SecondOverworldBiomesRegion(
                Identifier.parse(OrnPlants.MODID + ":" + "second_overworld_biomes"), secondOverworldWeight));
        Regions.register(new ThirdOverworldBiomesRegion(
                Identifier.parse(OrnPlants.MODID + ":" + "third_overworld_biomes"), thirdOverworldWeight));

        SurfaceRuleManager.addSurfaceRules(
                SurfaceRuleManager.RuleCategory.OVERWORLD,
                OrnPlants.MODID,
                ModSurfaceRules.makeRules()
        );
    }
}