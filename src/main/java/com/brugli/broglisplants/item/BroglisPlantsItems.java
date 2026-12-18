package com.brugli.broglisplants.item;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.item.custom.FuelItem;
import net.minecraft.world.item.BlockItem;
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
      "mandrake_root", () -> new BlockItem((Block)BroglisPlantsBlocks.MANDRAKE_ROOT.get(), new Properties())
   );
   public static final DeferredHolder<Item, Item> FLYTRAP_ITEM = ITEMS.register(
      "flytrap", () -> new BlockItem((Block)BroglisPlantsBlocks.FLYTRAP.get(), new Properties())
   );
   public static final DeferredHolder<Item, Item> GIANT_LILY_ITEM = ITEMS.register(
      "giant_lily", () -> new BlockItem((Block)BroglisPlantsBlocks.GIANT_LILY.get(), new Properties())
   );
   public static final DeferredHolder<Item, Item> PITCHER_PLANT_ITEM = ITEMS.register(
      "pitcher_plant", () -> new BlockItem((Block)BroglisPlantsBlocks.PITCHER_PLANT.get(), new Properties())
   );
   public static final DeferredHolder<Item, Item> SEED_BOMB_ITEM = ITEMS.register(
      "seed_bomb", () -> new BlockItem((Block)BroglisPlantsBlocks.SEED_BOMB.get(), new Properties())
   );
   public static final DeferredHolder<Item, Item> SUNDEW_ITEM = ITEMS.register(
      "sundew", () -> new BlockItem((Block)BroglisPlantsBlocks.SUNDEW.get(), new Properties())
   );
   public static final DeferredHolder<Item, Item> STINKY_FLOWER_ITEM = ITEMS.register(
      "stinky_flower", () -> new BlockItem((Block)BroglisPlantsBlocks.STINKY_FLOWER.get(), new Properties())
   );
   public static final DeferredHolder<Item, Item> SANDBOX_SAPLING_ITEM = ITEMS.register(
      "sandbox_sapling", () -> new FuelItem((Block)BroglisPlantsBlocks.SANDBOX_SAPLING.get(), new Properties(), 100)
   );
   public static final DeferredHolder<Item, Item> SANDBOX_LOG_ITEM = ITEMS.register(
      "sandbox_log", () -> new FuelItem((Block)BroglisPlantsBlocks.SANDBOX_LOG.get(), new Properties(), 300)
   );
   public static final DeferredHolder<Item, Item> SANDBOX_WOOD_ITEM = ITEMS.register(
      "sandbox_wood", () -> new FuelItem((Block)BroglisPlantsBlocks.SANDBOX_WOOD.get(), new Properties(), 300)
   );
   public static final DeferredHolder<Item, Item> SANDBOX_LEAVES_ITEM = ITEMS.register(
      "sandbox_leaves", () -> new BlockItem((Block)BroglisPlantsBlocks.SANDBOX_LEAVES.get(), new Properties())
   );
   public static final DeferredHolder<Item, Item> TOTEM_ITEM = ITEMS.register(
      "totem", () -> new FuelItem((Block)BroglisPlantsBlocks.TOTEM.get(), new Properties(), 300)
   );

   public static void register(IEventBus eventBus) {
      ITEMS.register(eventBus);
   }
}
