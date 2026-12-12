package com.jinlan.ornplants.datagen;

import com.jinlan.ornplants.OrnPlants;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = OrnPlants.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.createProvider(ModRecipeProvider.Runner::new);
        event.createProvider(((output, lookupProvider) ->
                new LootTableProvider(output, Set.of(), List.of(new LootTableProvider.SubProviderEntry(
                        ModBlockLootTablesProvider::new, LootContextParamSets.BLOCK)), lookupProvider)));

        event.createProvider(ModModelProvider::new);

        event.createProvider(ModWorldGenProvider::new);

        ModBlockTagGenerator blockTagsProvider = event.createProvider(ModBlockTagGenerator::new);
        event.createProvider((output, lookupProvider) ->
                new ModItemTagGenerator(output, lookupProvider, blockTagsProvider.contentsGetter()));
    }
}
