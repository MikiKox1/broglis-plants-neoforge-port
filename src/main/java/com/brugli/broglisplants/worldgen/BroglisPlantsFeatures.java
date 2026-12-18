package com.brugli.broglisplants.worldgen;

import com.brugli.broglisplants.worldgen.custom.GiantLilyFeature;
import com.brugli.broglisplants.worldgen.custom.TotemFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class BroglisPlantsFeatures {
   public static final DeferredRegister<Feature<?>> FEATURE_TYPE = DeferredRegister.create(Registries.FEATURE, "broglisplants");
   public static final DeferredHolder<Feature<?>, GiantLilyFeature> GIANT_LILY_FEATURE = FEATURE_TYPE.register(
      "giant_lily_feature", () -> new GiantLilyFeature(CountConfiguration.CODEC)
   );
   public static final DeferredHolder<Feature<?>, TotemFeature> TOTEM_FEATURE = FEATURE_TYPE.register(
      "totem_feature", () -> new TotemFeature(NoneFeatureConfiguration.CODEC)
   );

   public static void register(IEventBus eventBus) {
      FEATURE_TYPE.register(eventBus);
   }
}
