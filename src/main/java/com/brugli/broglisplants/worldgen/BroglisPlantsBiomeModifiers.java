package com.brugli.broglisplants.worldgen;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers.AddFeaturesBiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries.Keys;
import net.neoforged.neoforge.registries.holdersets.AndHolderSet;
import net.neoforged.neoforge.registries.holdersets.NotHolderSet;

public class BroglisPlantsBiomeModifiers {
   public static final ResourceKey<BiomeModifier> ADD_FLYTRAP = registerKey("add_flytrap");
   public static final ResourceKey<BiomeModifier> ADD_MANDRAKE = registerKey("add_mandrake");
   public static final ResourceKey<BiomeModifier> ADD_PITCHER_PLANT = registerKey("add_pitcher_plant");
   public static final ResourceKey<BiomeModifier> ADD_STINKY_PLANT = registerKey("add_stinky_plant");
   public static final ResourceKey<BiomeModifier> ADD_SUNDEW = registerKey("add_sundew");
   public static final ResourceKey<BiomeModifier> ADD_SANDBOX_TREE = registerKey("add_sandbox_tree");
   public static final ResourceKey<BiomeModifier> ADD_GIANT_LILY = registerKey("add_giant_lily");
   public static final ResourceKey<BiomeModifier> ADD_TOTEM = registerKey("add_totem");

   public static void bootstrap(BootstrapContext<BiomeModifier> context, HolderLookup.RegistryLookup<Biome> registry) {
      register(context, registry, ADD_FLYTRAP, "flytrap", BroglisPlantsPlacedFeatures.FLYTRAP_PLACED_KEY, false);
      register(context, registry, ADD_MANDRAKE, "mandrake", BroglisPlantsPlacedFeatures.MANDRAKE_PLACED_KEY, false);
      register(context, registry, ADD_PITCHER_PLANT, "pitcher_plant", BroglisPlantsPlacedFeatures.PITCHER_PLANT_PLACED_KEY, false);
      register(context, registry, ADD_STINKY_PLANT, "stinky_flower", BroglisPlantsPlacedFeatures.STINKY_FLOWER_PLACED_KEY, true);
      register(context, registry, ADD_SUNDEW, "sundew", BroglisPlantsPlacedFeatures.SUNDEW_PLACED_KEY, false);
      register(context, registry, ADD_SANDBOX_TREE, "sandbox_tree", BroglisPlantsPlacedFeatures.SANDBOX_TREE_PLACED_KEY, true);
      register(context, registry, ADD_GIANT_LILY, "giant_lily", BroglisPlantsPlacedFeatures.GIANT_LILY_PLACED_KEY, true);
      register(context, registry, ADD_TOTEM, "totem", BroglisPlantsPlacedFeatures.TOTEM_PLACED_KEY, true);
   }

   private static void register(BootstrapContext<BiomeModifier> context, HolderLookup.RegistryLookup<Biome> registry,
                                ResourceKey<BiomeModifier> key, String habitat,
                                ResourceKey<PlacedFeature> feature, boolean excludeBamboo) {
      HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
      TagKey<Biome> habitatTag = TagKey.create(Registries.BIOME,
         Identifier.fromNamespaceAndPath("broglisplants", "has_feature/" + habitat));
      List<HolderSet<Biome>> filters = new ArrayList<>();
      filters.add(biomes.getOrThrow(habitatTag));
      filters.add(biomes.getOrThrow(Tags.Biomes.IS_OVERWORLD));
      filters.add(new NotHolderSet<>(registry, biomes.getOrThrow(Tags.Biomes.IS_UNDERGROUND)));
      // Vanilla bamboo jungle was excluded upstream; common jungle tags also contain it.
      if (excludeBamboo) {
         filters.add(new NotHolderSet<>(registry, HolderSet.direct(biomes.getOrThrow(Biomes.BAMBOO_JUNGLE))));
      }
      // New common spooky/dark-forest tags include a vanilla biome absent from the original habitats.
      if ("mandrake".equals(habitat)) {
         filters.add(new NotHolderSet<>(registry, HolderSet.direct(biomes.getOrThrow(Biomes.PALE_GARDEN))));
      }
      context.register(key, new AddFeaturesBiomeModifier(
         new AndHolderSet<>(filters),
         HolderSet.direct(context.lookup(Registries.PLACED_FEATURE).getOrThrow(feature)),
         Decoration.VEGETAL_DECORATION));
   }

   private static ResourceKey<BiomeModifier> registerKey(String name) {
      return ResourceKey.create(Keys.BIOME_MODIFIERS, Identifier.fromNamespaceAndPath("broglisplants", name));
   }
}
