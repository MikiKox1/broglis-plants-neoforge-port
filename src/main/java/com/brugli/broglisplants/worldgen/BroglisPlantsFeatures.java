package com.brugli.broglisplants.worldgen;

import com.brugli.broglisplants.worldgen.custom.GiantLilyFeature;
import com.brugli.broglisplants.worldgen.custom.TotemFeature;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BroglisPlantsFeatures {
   private static final DeferredRegister<MapCodec<? extends Feature>> FEATURE_TYPES =
      DeferredRegister.create(Registries.FEATURE_TYPE, "broglisplants");

   static {
      FEATURE_TYPES.register("giant_lily_feature", () -> GiantLilyFeature.CODEC);
      FEATURE_TYPES.register("totem_feature", () -> TotemFeature.CODEC);
   }

   public static void register(IEventBus eventBus) {
      FEATURE_TYPES.register(eventBus);
   }
}
