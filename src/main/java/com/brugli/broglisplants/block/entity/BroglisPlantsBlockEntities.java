package com.brugli.broglisplants.block.entity;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.block.entity.custom.FlytrapEntity;
import com.brugli.broglisplants.block.entity.custom.MandrakeRootEntity;
import com.brugli.broglisplants.block.entity.custom.PitcherPlantEntity;
import com.brugli.broglisplants.block.entity.custom.SeedBombEntity;
import com.brugli.broglisplants.block.entity.custom.StinkyFlowerEntity;
import com.brugli.broglisplants.block.entity.custom.SundewEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityType.Builder;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class BroglisPlantsBlockEntities {
   public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "broglisplants");
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MandrakeRootEntity>> MANDRAKE_ROOT_ENTITY = BLOCK_ENTITIES.register(
      "mandrake_root_entity", () -> Builder.of(MandrakeRootEntity::new, new Block[]{(Block)BroglisPlantsBlocks.MANDRAKE_ROOT.get()}).build(null)
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FlytrapEntity>> FLYTRAP_ENTITY = BLOCK_ENTITIES.register(
      "flytrap_entity", () -> Builder.of(FlytrapEntity::new, new Block[]{(Block)BroglisPlantsBlocks.FLYTRAP.get()}).build(null)
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PitcherPlantEntity>> PITCHER_PLANT_ENTITY = BLOCK_ENTITIES.register(
      "pitcher_plant_entity", () -> Builder.of(PitcherPlantEntity::new, new Block[]{(Block)BroglisPlantsBlocks.PITCHER_PLANT.get()}).build(null)
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SundewEntity>> SUNDEW_ENTITY = BLOCK_ENTITIES.register(
      "sundew_entity", () -> Builder.of(SundewEntity::new, new Block[]{(Block)BroglisPlantsBlocks.SUNDEW.get()}).build(null)
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<StinkyFlowerEntity>> STINKY_FLOWER_ENTITY = BLOCK_ENTITIES.register(
      "stinky_flower_entity", () -> Builder.of(StinkyFlowerEntity::new, new Block[]{(Block)BroglisPlantsBlocks.STINKY_FLOWER.get()}).build(null)
   );
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SeedBombEntity>> SEED_BOMB_ENTITY = BLOCK_ENTITIES.register(
      "seed_bomb_entity", () -> Builder.of(SeedBombEntity::new, new Block[]{(Block)BroglisPlantsBlocks.SEED_BOMB.get()}).build(null)
   );

   public static void register(IEventBus eventBus) {
      BLOCK_ENTITIES.register(eventBus);
   }
}
