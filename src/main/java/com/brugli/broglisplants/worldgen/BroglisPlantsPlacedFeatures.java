package com.brugli.broglisplants.worldgen;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

public class BroglisPlantsPlacedFeatures {
   public static final ResourceKey<PlacedFeature> FLYTRAP_PLACED_KEY = registerKey("flytrap_placed");
   public static final ResourceKey<PlacedFeature> MANDRAKE_PLACED_KEY = registerKey("mandrake_placed");
   public static final ResourceKey<PlacedFeature> PITCHER_PLANT_PLACED_KEY = registerKey("pitcher_plant_placed");
   public static final ResourceKey<PlacedFeature> STINKY_FLOWER_PLACED_KEY = registerKey("stinky_flower_placed");
   public static final ResourceKey<PlacedFeature> SUNDEW_PLACED_KEY = registerKey("sundew_placed");
   public static final ResourceKey<PlacedFeature> SANDBOX_TREE_PLACED_KEY = registerKey("sandbox_tree_placed");
   public static final ResourceKey<PlacedFeature> GIANT_LILY_PLACED_KEY = registerKey("giant_lily_placed");
   public static final ResourceKey<PlacedFeature> TOTEM_PLACED_KEY = registerKey("totem_placed");

   public static void bootstrap(BootstrapContext<PlacedFeature> context) {
      HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
      register(
         context,
         FLYTRAP_PLACED_KEY,
         configuredFeatures.getOrThrow(BroglisPlantsConfiguredFeatures.FLYTRAP_KEY),
         List.of(RarityFilter.onAverageOnceEvery(3), CountPlacement.of(1), InSmallSquarePlacement.spread(), PlacementUtils.RANGE_4_4, BiomeFilter.biome())
      );
      register(
         context,
         MANDRAKE_PLACED_KEY,
         configuredFeatures.getOrThrow(BroglisPlantsConfiguredFeatures.MANDRAKE_KEY),
         List.of(RarityFilter.onAverageOnceEvery(4), CountPlacement.of(1), InSmallSquarePlacement.spread(), PlacementUtils.RANGE_4_4, BiomeFilter.biome())
      );
      register(
         context,
         PITCHER_PLANT_PLACED_KEY,
         configuredFeatures.getOrThrow(BroglisPlantsConfiguredFeatures.PITCHER_PLANT_KEY),
         List.of(RarityFilter.onAverageOnceEvery(3), CountPlacement.of(1), InSmallSquarePlacement.spread(), PlacementUtils.RANGE_4_4, BiomeFilter.biome())
      );
      register(
         context,
         STINKY_FLOWER_PLACED_KEY,
         configuredFeatures.getOrThrow(BroglisPlantsConfiguredFeatures.STINKY_FLOWER_KEY),
         List.of(RarityFilter.onAverageOnceEvery(4), CountPlacement.of(1), InSmallSquarePlacement.spread(), PlacementUtils.RANGE_4_4, BiomeFilter.biome())
      );
      register(
         context,
         SUNDEW_PLACED_KEY,
         configuredFeatures.getOrThrow(BroglisPlantsConfiguredFeatures.SUNDEW_KEY),
         List.of(RarityFilter.onAverageOnceEvery(3), CountPlacement.of(1), InSmallSquarePlacement.spread(), PlacementUtils.RANGE_4_4, BiomeFilter.biome())
      );
      register(
         context,
         SANDBOX_TREE_PLACED_KEY,
         configuredFeatures.getOrThrow(BroglisPlantsConfiguredFeatures.SANDBOX_TREE_KEY),
         VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1F, 1), (Block)BroglisPlantsBlocks.SANDBOX_SAPLING.get())
      );
      register(
         context,
         GIANT_LILY_PLACED_KEY,
         configuredFeatures.getOrThrow(BroglisPlantsConfiguredFeatures.GIANT_LILY_KEY),
         List.of(RarityFilter.onAverageOnceEvery(3), CountPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome())
      );
      register(
         context,
         TOTEM_PLACED_KEY,
         configuredFeatures.getOrThrow(BroglisPlantsConfiguredFeatures.TOTEM_KEY),
         List.of(RarityFilter.onAverageOnceEvery(6), CountPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome())
      );
   }

   private static ResourceKey<PlacedFeature> registerKey(String name) {
      return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath("broglisplants", name));
   }

   private static void register(
      BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers
   ) {
      context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
   }
}
