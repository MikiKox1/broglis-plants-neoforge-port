package com.brugli.broglisplants.datagen;

import com.brugli.broglisplants.worldgen.BroglisPlantsBiomeModifiers;
import com.brugli.broglisplants.worldgen.BroglisPlantsConfiguredFeatures;
import com.brugli.broglisplants.worldgen.BroglisPlantsPlacedFeatures;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.registries.RegistryPatchGenerator;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries.Keys;

public class BroglisPlantsDatapackEntries extends DatapackBuiltinEntriesProvider {
   private static RegistrySetBuilder builder(Provider registries) {
      return new RegistrySetBuilder()
         .add(Registries.CONFIGURED_FEATURE, BroglisPlantsConfiguredFeatures::bootstrap)
         .add(Registries.PLACED_FEATURE, BroglisPlantsPlacedFeatures::bootstrap)
         .add(Keys.BIOME_MODIFIERS, context -> BroglisPlantsBiomeModifiers.bootstrap(
            context, registries.lookupOrThrow(Registries.BIOME)));
   }

   public BroglisPlantsDatapackEntries(PackOutput output, CompletableFuture<Provider> registries) {
      super(output, registries.thenCompose(provider -> RegistryPatchGenerator.createLookup(
         CompletableFuture.completedFuture(provider), builder(provider))), Set.of("broglisplants"));
   }
}
