package com.jinlan.moreornplants.config;

public class BiomeConfigManager {
    public static boolean isBiomeEnabled(String biomeName) {
        if (!ModConfig.SPEC.isLoaded()) {
            return true;
        }
        return switch (biomeName) {
            case "red_mei_forest" -> ModConfig.ENABLE_RED_MEI_FOREST.get();
            case "fragrant_snow_sea" -> ModConfig.ENABLE_FRAGRANT_SNOW_SEA.get();
            case "snow_greets_spring" -> ModConfig.ENABLE_SNOW_GREETS_SPRING.get();
            case "handong_layue" -> ModConfig.ENABLE_HANDONG_LAYUE.get();
            case "peony_sea" -> ModConfig.ENABLE_PEONY_SEA.get();
            case "peony_meadows" -> ModConfig.ENABLE_PEONY_MEADOWS.get();
            case "evergreen_forest" -> ModConfig.ENABLE_EVERGREEN_FOREST.get();
            case "longevity_forest" -> ModConfig.ENABLE_LONGEVITY_FOREST.get();
            case "flowers_grove" -> ModConfig.ENABLE_FLOWERS_GROVE.get();
            case "flowers_fields" -> ModConfig.ENABLE_FLOWERS_FIELDS.get();
            case "crabapple_grove" -> ModConfig.ENABLE_CRABAPPLE_GROVE.get();
            case "colored_forest" -> ModConfig.ENABLE_COLORED_FOREST.get();
            case "wutong_forest" -> ModConfig.ENABLE_WUTONG_FOREST.get();
            case "the_peach_blossom_spring" -> ModConfig.ENABLE_PEACH_BLOSSOM_SPRING.get();
            case "camellia_valley" -> ModConfig.ENABLE_CAMELLIA_VALLEY.get();
            case "red_camellia_valley" -> ModConfig.ENABLE_RED_CAMELLIA_VALLEY.get();
            case "pink_camellia_valley" -> ModConfig.ENABLE_PINK_CAMELLIA_VALLEY.get();
            case "red_highlands" -> ModConfig.ENABLE_RED_HIGHLANDS.get();
            case "furong_guo" -> ModConfig.ENABLE_FURONG_GUO.get();
            case "desert_poplar_woods" -> ModConfig.ENABLE_DESERT_POPLAR_WOODS.get();
            case "tamarisk_fields" -> ModConfig.ENABLE_TAMARISK_FIELDS.get();
            case "gold_country" -> ModConfig.ENABLE_GOLD_COUNTRY.get();
            case "chinese_rose_fields" -> ModConfig.ENABLE_CHINESE_ROSE_FIELDS.get();
            case "crape_myrtle_garden" -> ModConfig.ENABLE_CRAPE_MYRTLE_GARDEN.get();
            case "dongli_scenery" -> ModConfig.ENABLE_DONGLI_SCENERY.get();
            case "sweetgum_woods" -> ModConfig.ENABLE_SWEETGUM_WOODS.get();
            case "chinaberry_woods" -> ModConfig.ENABLE_CHINABERRY_WOODS.get();
            case "snow_woods" -> ModConfig.ENABLE_SNOW_WOODS.get();
            case "miscanthus_fields" -> ModConfig.ENABLE_MISCANTHUS_FIELDS.get();
            case "ginkgo_forest" -> ModConfig.ENABLE_GINKGO_FOREST.get();
            case "crops_green" -> ModConfig.ENABLE_CROPS_GREEN.get();
            case "the_land_of_abundance" -> ModConfig.ENABLE_LAND_OF_ABUNDANCE.get();
            case "pink_land" -> ModConfig.ENABLE_PINK_LAND.get();
            case "purple_land" -> ModConfig.ENABLE_PURPLE_LAND.get();
            case "white_land" -> ModConfig.ENABLE_WHITE_LAND.get();
            case "yellow_land" -> ModConfig.ENABLE_YELLOW_LAND.get();
            case "purple_cloud" -> ModConfig.ENABLE_PURPLE_CLOUD.get();
            case "spring_river" -> ModConfig.ENABLE_SPRING_RIVER.get();
            case "lotus_river" -> ModConfig.ENABLE_LOTUS_RIVER.get();
            case "autumn_river" -> ModConfig.ENABLE_AUTUMN_RIVER.get();
            case "jiangtian_muxue" -> ModConfig.ENABLE_JIANGTIAN_MUXUE.get();
            case "penglai" -> ModConfig.ENABLE_PENGLAI.get();
            case "mount_mei" -> ModConfig.ENABLE_MOUNT_MEI.get();
            case "yunmeng_marsh" -> ModConfig.ENABLE_YUNMENG_MARSH.get();
            case "the_apricot_spring_plateau" -> ModConfig.ENABLE_APRICOT_SPRING_PLATEAU.get();
            case "azalea_forest" -> ModConfig.ENABLE_AZALEA_FOREST.get();
            case "ten_mile_gallery" -> ModConfig.ENABLE_TEN_MILE_GALLERY.get();
            case "wisteria_valley" -> ModConfig.ENABLE_WISTERIA_VALLEY.get();
            case "white_wisteria_valley" -> ModConfig.ENABLE_WHITE_WISTERIA_VALLEY.get();
            case "blue_wisteria_valley" -> ModConfig.ENABLE_BLUE_WISTERIA_VALLEY.get();
            case "ziying_caves" -> ModConfig.ENABLE_ZIYING_CAVES.get();
            case "suyu_caves" -> ModConfig.ENABLE_SUYU_CAVES.get();
            default -> true;
        };
    }

    public static int getOverworldBiomesWeight() {
        return ModConfig.OVERWORLD_BIOMES_WEIGHT.get();
    }

    public static int getSecondOverworldBiomesWeight() {
        return ModConfig.SECOND_OVERWORLD_BIOMES_WEIGHT.get();
    }

    public static int getThirdOverworldBiomesWeight() {
        return ModConfig.THIRD_OVERWORLD_BIOMES_WEIGHT.get();
    }

}
