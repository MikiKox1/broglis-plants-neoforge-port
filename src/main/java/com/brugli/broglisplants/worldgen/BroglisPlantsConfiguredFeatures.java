package com.brugli.broglisplants.worldgen;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.block.custom.SeedBomb;
import com.brugli.broglisplants.worldgen.custom.GiantLilyFeature;
import com.brugli.broglisplants.worldgen.tree.custom.SandBoxTrunkPlacer;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration.TreeConfigurationBuilder;
import net.minecraft.world.level.levelgen.feature.featuresize.ThreeLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.DarkOakFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RandomizedIntStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.RandomOffsetPlacement;

public class BroglisPlantsConfiguredFeatures {
   public static final ResourceKey<ConfiguredFeature<?, ?>> FLYTRAP_KEY = registerKey("flytrap");
   public static final ResourceKey<ConfiguredFeature<?, ?>> MANDRAKE_KEY = registerKey("mandrake");
   public static final ResourceKey<ConfiguredFeature<?, ?>> PITCHER_PLANT_KEY = registerKey("pitcher_plant");
   public static final ResourceKey<ConfiguredFeature<?, ?>> STINKY_FLOWER_KEY = registerKey("stinky_flower");
   public static final ResourceKey<ConfiguredFeature<?, ?>> SUNDEW_KEY = registerKey("sundew");
   public static final ResourceKey<ConfiguredFeature<?, ?>> SANDBOX_TREE_KEY = registerKey("sandbox_tree");
   public static final ResourceKey<ConfiguredFeature<?, ?>> GIANT_LILY_KEY = registerKey("giant_lily");
   public static final ResourceKey<ConfiguredFeature<?, ?>> TOTEM_KEY = registerKey("totem");

   public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
      register(
         context,
         FLYTRAP_KEY,
         Feature.RANDOM_SELECTOR,
         patchConfiguration(
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(BlockStateProvider.simple(((Block)BroglisPlantsBlocks.FLYTRAP.get()).defaultBlockState()))
         )
      );
      register(
         context,
         MANDRAKE_KEY,
         Feature.RANDOM_SELECTOR,
         patchConfiguration(
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(BlockStateProvider.simple(((Block)BroglisPlantsBlocks.MANDRAKE_ROOT.get()).defaultBlockState()))
         )
      );
      register(
         context,
         PITCHER_PLANT_KEY,
         Feature.RANDOM_SELECTOR,
         patchConfiguration(
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(BlockStateProvider.simple(((Block)BroglisPlantsBlocks.PITCHER_PLANT.get()).defaultBlockState()))
         )
      );
      register(
         context,
         STINKY_FLOWER_KEY,
         Feature.RANDOM_SELECTOR,
         patchConfiguration(
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(BlockStateProvider.simple(((Block)BroglisPlantsBlocks.STINKY_FLOWER.get()).defaultBlockState()))
         )
      );
      register(
         context,
         SUNDEW_KEY,
         Feature.RANDOM_SELECTOR,
         patchConfiguration(
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(BlockStateProvider.simple(((Block)BroglisPlantsBlocks.SUNDEW.get()).defaultBlockState()))
         )
      );
      register(
         context,
         SANDBOX_TREE_KEY,
         Feature.TREE,
         new TreeConfigurationBuilder(
               BlockStateProvider.simple((Block)BroglisPlantsBlocks.SANDBOX_LOG.get()),
               new SandBoxTrunkPlacer(6, 2, 1),
               BlockStateProvider.simple((Block)BroglisPlantsBlocks.SANDBOX_LEAVES.get()),
               new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)),
               new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty())
            )
            .decorators(
               List.of(
                  new AttachedToLeavesDecorator(
                     0.14F,
                     1,
                     0,
                     new RandomizedIntStateProvider(
                        BlockStateProvider.simple(((Block)BroglisPlantsBlocks.SEED_BOMB.get()).defaultBlockState()), SeedBomb.AGE, UniformInt.of(0, 3)
                     ),
                     2,
                     List.of(Direction.DOWN)
                  )
               )
            )
            .ignoreVines()
            .build()
      );
      register(
         context,
         GIANT_LILY_KEY,
         Feature.RANDOM_SELECTOR,
         patchConfiguration((GiantLilyFeature)BroglisPlantsFeatures.GIANT_LILY_FEATURE.get(), new CountConfiguration(10))
      );
      register(context, TOTEM_KEY, (Feature<NoneFeatureConfiguration>)BroglisPlantsFeatures.TOTEM_FEATURE.get());
   }

   private static <FC extends FeatureConfiguration, F extends Feature<FC>> RandomFeatureConfiguration patchConfiguration(F feature, FC config) {
      // An empty selector preserves the original 96-attempt patch without consuming a choice RNG draw.
      return new RandomFeatureConfiguration(List.of(), PlacementUtils.inlinePlaced(
         Holder.direct(new ConfiguredFeature<>(feature, config)),
         CountPlacement.of(96), RandomOffsetPlacement.ofTriangle(7, 3),
         BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)));
   }

   public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
      return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath("broglisplants", name));
   }

   public static void register(
      BootstrapContext<ConfiguredFeature<?, ?>> pContext, ResourceKey<ConfiguredFeature<?, ?>> pKey, Feature<NoneFeatureConfiguration> pFeature
   ) {
      register(pContext, pKey, pFeature, FeatureConfiguration.NONE);
   }

   public static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
      BootstrapContext<ConfiguredFeature<?, ?>> pContext, ResourceKey<ConfiguredFeature<?, ?>> pKey, F pFeature, FC pConfig
   ) {
      pContext.register(pKey, new ConfiguredFeature(pFeature, pConfig));
   }
}
