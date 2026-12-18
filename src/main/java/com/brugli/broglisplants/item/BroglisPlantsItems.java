package com.brugli.broglisplants.item;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class BroglisPlantsItems {
   public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, "broglisplants");
   public static final DeferredHolder<Item, Item> MANDRAKE_ROOT_ITEM = ITEMS.register(
      "mandrake_root", id -> new BlockItem((Block)BroglisPlantsBlocks.MANDRAKE_ROOT.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix())
   );
   public static final DeferredHolder<Item, Item> FLYTRAP_ITEM = ITEMS.register(
      "flytrap", id -> new BlockItem((Block)BroglisPlantsBlocks.FLYTRAP.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix())
   );
   public static final DeferredHolder<Item, Item> GIANT_LILY_ITEM = ITEMS.register(
      "giant_lily", id -> new BlockItem((Block)BroglisPlantsBlocks.GIANT_LILY.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix())
   );
   public static final DeferredHolder<Item, Item> PITCHER_PLANT_ITEM = ITEMS.register(
      "pitcher_plant", id -> new BlockItem((Block)BroglisPlantsBlocks.PITCHER_PLANT.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix())
   );
   public static final DeferredHolder<Item, Item> SEED_BOMB_ITEM = ITEMS.register(
      "seed_bomb", id -> new BlockItem((Block)BroglisPlantsBlocks.SEED_BOMB.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix())
   );
   public static final DeferredHolder<Item, Item> SUNDEW_ITEM = ITEMS.register(
      "sundew", id -> new BlockItem((Block)BroglisPlantsBlocks.SUNDEW.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix())
   );
   public static final DeferredHolder<Item, Item> STINKY_FLOWER_ITEM = ITEMS.register(
      "stinky_flower", id -> new BlockItem((Block)BroglisPlantsBlocks.STINKY_FLOWER.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix())
   );
   public static final DeferredHolder<Item, Item> SANDBOX_SAPLING_ITEM = ITEMS.register(
      "sandbox_sapling", id -> new BlockItem((Block)BroglisPlantsBlocks.SANDBOX_SAPLING.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL))
   );
   public static final DeferredHolder<Item, Item> SANDBOX_LOG_ITEM = ITEMS.register(
      "sandbox_log", id -> new BlockItem((Block)BroglisPlantsBlocks.SANDBOX_LOG.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS))
   );
   public static final DeferredHolder<Item, Item> SANDBOX_WOOD_ITEM = ITEMS.register(
      "sandbox_wood", id -> new BlockItem((Block)BroglisPlantsBlocks.SANDBOX_WOOD.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS))
   );
   public static final DeferredHolder<Item, Item> SANDBOX_LEAVES_ITEM = ITEMS.register(
      "sandbox_leaves", id -> new BlockItem((Block)BroglisPlantsBlocks.SANDBOX_LEAVES.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix())
   );
   public static final DeferredHolder<Item, Item> TOTEM_ITEM = ITEMS.register(
      "totem", id -> new BlockItem((Block)BroglisPlantsBlocks.TOTEM.get(), new Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS))
   );

   public static void register(IEventBus eventBus) {
      ITEMS.register(eventBus);
   }
}
