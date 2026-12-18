package com.brugli.broglisplants.worldgen.tree;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BroglisPlantsFoliagePlacers {
   public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACERS = DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, "broglisplants");

   public static void register(IEventBus eventBus) {
      FOLIAGE_PLACERS.register(eventBus);
   }
}
