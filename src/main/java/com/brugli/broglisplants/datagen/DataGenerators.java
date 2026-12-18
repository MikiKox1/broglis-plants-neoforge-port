package com.brugli.broglisplants.datagen;

import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = "broglisplants")
public class DataGenerators {
   @SubscribeEvent
   public static void gatherData(GatherDataEvent.Server event) {
      event.createProvider(BroglisPlantsDatapackEntries::new);
      event.createProvider(BroglisPlantsBlockTagsGenerators::new);
      event.createProvider(BroglisPlantsItemTagGenerators::new);
   }
}
