package com.brugli.broglisplants.datagen;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;

@EventBusSubscriber(modid = "broglisplants", bus = Bus.MOD)
public class DataGenerators {
   @SubscribeEvent
   public static void gatherData(GatherDataEvent event) {
      DataGenerator generator = event.getGenerator();
      PackOutput packOutput = generator.getPackOutput();
      ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
      CompletableFuture<Provider> lookupProvider = event.getLookupProvider();
      generator.addProvider(event.includeServer(), new BroglisPlantsDatapackEntries(packOutput, lookupProvider));
      BroglisPlantsBlockTagsGenerators blockTagGenerator = (BroglisPlantsBlockTagsGenerators)generator.addProvider(
         event.includeServer(), new BroglisPlantsBlockTagsGenerators(packOutput, lookupProvider, existingFileHelper)
      );
      generator.addProvider(
         event.includeServer(), new BroglisPlantsItemTagGenerators(packOutput, lookupProvider, blockTagGenerator.contentsGetter(), existingFileHelper)
      );
   }
}
