package com.brugli.broglisplants.block;

import com.brugli.broglisplants.block.custom.Flytrap;
import com.brugli.broglisplants.block.custom.GiantLily;
import com.brugli.broglisplants.block.custom.GiantLilyCorner;
import com.brugli.broglisplants.block.custom.GiantLilyEdge;
import com.brugli.broglisplants.block.custom.MandrakeRoot;
import com.brugli.broglisplants.block.custom.PitcherPlant;
import com.brugli.broglisplants.block.custom.SandboxLog;
import com.brugli.broglisplants.block.custom.SeedBomb;
import com.brugli.broglisplants.block.custom.Stem;
import com.brugli.broglisplants.block.custom.StinkyFlower;
import com.brugli.broglisplants.block.custom.Sundew;
import com.brugli.broglisplants.block.custom.Thorn;
import com.brugli.broglisplants.block.custom.Totem;
import com.brugli.broglisplants.worldgen.tree.custom.SandboxTreeGrower;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour.OffsetType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class BroglisPlantsBlocks {
   public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, "broglisplants");
   public static final DeferredHolder<Block, Block> MANDRAKE_ROOT = BLOCKS.register(
      "mandrake_root",
      id -> new MandrakeRoot(
         Properties.of().setId(ResourceKey.create(Registries.BLOCK, id))
            .mapColor(MapColor.PLANT)
            .noCollision()
            .instabreak()
            .sound(BlockSoundSets.GRASS)
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.POPPED)
      )
   );
   public static final DeferredHolder<Block, Block> FLYTRAP = BLOCKS.register(
      "flytrap",
      id -> new Flytrap(
         Properties.of().setId(ResourceKey.create(Registries.BLOCK, id))
            .mapColor(MapColor.PLANT)
            .noCollision()
            .instabreak()
            .sound(BlockSoundSets.GRASS)
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.POPPED)
      )
   );
   public static final DeferredHolder<Block, Block> GIANT_LILY = BLOCKS.register(
      "giant_lily",
      id -> new GiantLily(Properties.of().setId(ResourceKey.create(Registries.BLOCK, id)).mapColor(MapColor.PLANT).instabreak().sound(BlockSoundSets.MUDDY_MANGROVE_ROOTS).pushReaction(PushReaction.POPPED))
   );
   public static final DeferredHolder<Block, Block> GIANT_LILY_CORNER = BLOCKS.register(
      "giant_lily_corner",
      id -> new GiantLilyCorner(Properties.of().setId(ResourceKey.create(Registries.BLOCK, id)).mapColor(MapColor.PLANT).instabreak().sound(BlockSoundSets.MUDDY_MANGROVE_ROOTS).pushReaction(PushReaction.POPPED))
   );
   public static final DeferredHolder<Block, Block> GIANT_LILY_EDGE = BLOCKS.register(
      "giant_lily_edge",
      id -> new GiantLilyEdge(Properties.of().setId(ResourceKey.create(Registries.BLOCK, id)).mapColor(MapColor.PLANT).instabreak().sound(BlockSoundSets.MUDDY_MANGROVE_ROOTS).pushReaction(PushReaction.POPPED))
   );
   public static final DeferredHolder<Block, Block> PITCHER_PLANT = BLOCKS.register(
      "pitcher_plant",
      id -> new PitcherPlant(
         Properties.of().setId(ResourceKey.create(Registries.BLOCK, id))
            .mapColor(MapColor.PLANT)
            .noCollision()
            .instabreak()
            .sound(BlockSoundSets.GRASS)
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.POPPED)
      )
   );
   public static final DeferredHolder<Block, Block> SUNDEW = BLOCKS.register(
      "sundew",
      id -> new Sundew(
         Properties.of().setId(ResourceKey.create(Registries.BLOCK, id))
            .mapColor(MapColor.PLANT)
            .noCollision()
            .speedFactor(0.5F)
            .instabreak()
            .sound(BlockSoundSets.GRASS)
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.POPPED)
      )
   );
   public static final DeferredHolder<Block, Block> SEED_BOMB = BLOCKS.register(
      "seed_bomb",
      id -> new SeedBomb(
         Properties.of().setId(ResourceKey.create(Registries.BLOCK, id)).mapColor(MapColor.PLANT).noCollision().instabreak().sound(BlockSoundSets.LODESTONE).pushReaction(PushReaction.POPPED)
      )
   );
   public static final DeferredHolder<Block, Block> STINKY_FLOWER = BLOCKS.register(
      "stinky_flower",
      id -> new StinkyFlower(
         Properties.of().setId(ResourceKey.create(Registries.BLOCK, id)).mapColor(MapColor.PLANT).noCollision().instabreak().sound(BlockSoundSets.GRASS).pushReaction(PushReaction.POPPED)
      )
   );
   public static final DeferredHolder<Block, Block> STEM = BLOCKS.register(
      "stem",
      id -> new Stem(Properties.of().setId(ResourceKey.create(Registries.BLOCK, id)).mapColor(MapColor.PLANT).noCollision().instabreak().sound(BlockSoundSets.MUDDY_MANGROVE_ROOTS).pushReaction(PushReaction.POPPED))
   );
   public static final DeferredHolder<Block, Block> THORN = BLOCKS.register(
      "thorn",
      id -> new Thorn(
         Properties.of().setId(ResourceKey.create(Registries.BLOCK, id)).mapColor(MapColor.PLANT).noCollision().instabreak().replaceable().sound(BlockSoundSets.LODESTONE).pushReaction(PushReaction.POPPED)
      )
   );
   public static final DeferredHolder<Block, Block> SANDBOX_SAPLING = BLOCKS.register(
      "sandbox_sapling", id -> new SaplingBlock(SandboxTreeGrower.INSTANCE, Properties.ofFullCopy(Blocks.DARK_OAK_SAPLING).setId(ResourceKey.create(Registries.BLOCK, id)))
   );
   public static final DeferredHolder<Block, Block> SANDBOX_LOG = BLOCKS.register("sandbox_log", id -> new SandboxLog(Properties.ofFullCopy(Blocks.OAK_LOG).setId(ResourceKey.create(Registries.BLOCK, id))));
   public static final DeferredHolder<Block, Block> SANDBOX_WOOD = BLOCKS.register("sandbox_wood", id -> new SandboxLog(Properties.ofFullCopy(Blocks.OAK_LOG).setId(ResourceKey.create(Registries.BLOCK, id))));
   public static final DeferredHolder<Block, Block> SANDBOX_LEAVES = BLOCKS.register("sandbox_leaves", id -> new TintedParticleLeavesBlock(0.0F, Properties.ofFullCopy(Blocks.OAK_LEAVES).setId(ResourceKey.create(Registries.BLOCK, id))));
   public static final DeferredHolder<Block, Block> TOTEM = BLOCKS.register("totem", id -> new Totem(Properties.ofFullCopy(Blocks.OAK_LOG).setId(ResourceKey.create(Registries.BLOCK, id))));

   public static void register(IEventBus eventBus) {
      BLOCKS.register(eventBus);
   }
}
