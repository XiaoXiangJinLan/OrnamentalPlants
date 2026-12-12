package com.jinlan.ornplants.worldgen.biome;

import com.jinlan.ornplants.OrnPlants;
import com.jinlan.ornplants.init.ModVillagerTypes;
import net.neoforged.fml.ModList;

public class ModTerrablender {
    public static void registerBiomes() {
        if (ModList.get().isLoaded("terrablender")) {
            try {
                Class<?> clazz = Class.forName("com.jinlan.ornplants.worldgen.biome.TerraBlenderIntegration");
                clazz.getDeclaredMethod("registerBiomes").invoke(null);
            } catch (Exception e) {
                OrnPlants.LOGGER.error("Failed to initialize TerraBlender integration", e);
            }
        } else {
            OrnPlants.LOGGER.info("TerraBlender not found, skipping biome registration");
        }
        // 村民类型注册可以保留，因为它不依赖 TerraBlender
        ModVillagerTypes.registerVillagerTypes();
    }
}