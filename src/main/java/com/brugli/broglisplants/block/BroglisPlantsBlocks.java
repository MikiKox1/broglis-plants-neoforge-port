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
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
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
      () -> new MandrakeRoot(
         Properties.of()
            .mapColor(MapColor.PLANT)
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
      )
   );
   public static final DeferredHolder<Block, Block> FLYTRAP = BLOCKS.register(
      "flytrap",
      () -> new Flytrap(
         Properties.of()
            .mapColor(MapColor.PLANT)
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
      )
   );
   public static final DeferredHolder<Block, Block> GIANT_LILY = BLOCKS.register(
      "giant_lily",
      () -> new GiantLily(Properties.of().mapColor(MapColor.PLANT).instabreak().sound(SoundType.MUDDY_MANGROVE_ROOTS).pushReaction(PushReaction.DESTROY))
   );
   public static final DeferredHolder<Block, Block> GIANT_LILY_CORNER = BLOCKS.register(
      "giant_lily_corner",
      () -> new GiantLilyCorner(Properties.of().mapColor(MapColor.PLANT).instabreak().sound(SoundType.MUDDY_MANGROVE_ROOTS).pushReaction(PushReaction.DESTROY))
   );
   public static final DeferredHolder<Block, Block> GIANT_LILY_EDGE = BLOCKS.register(
      "giant_lily_edge",
      () -> new GiantLilyEdge(Properties.of().mapColor(MapColor.PLANT).instabreak().sound(SoundType.MUDDY_MANGROVE_ROOTS).pushReaction(PushReaction.DESTROY))
   );
   public static final DeferredHolder<Block, Block> PITCHER_PLANT = BLOCKS.register(
      "pitcher_plant",
      () -> new PitcherPlant(
         Properties.of()
            .mapColor(MapColor.PLANT)
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
      )
   );
   public static final DeferredHolder<Block, Block> SUNDEW = BLOCKS.register(
      "sundew",
      () -> new Sundew(
         Properties.of()
            .mapColor(MapColor.PLANT)
            .noCollission()
            .speedFactor(0.5F)
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
      )
   );
   public static final DeferredHolder<Block, Block> SEED_BOMB = BLOCKS.register(
      "seed_bomb",
      () -> new SeedBomb(
         Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.LODESTONE).pushReaction(PushReaction.DESTROY)
      )
   );
   public static final DeferredHolder<Block, Block> STINKY_FLOWER = BLOCKS.register(
      "stinky_flower",
      () -> new StinkyFlower(
         Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)
      )
   );
   public static final DeferredHolder<Block, Block> STEM = BLOCKS.register(
      "stem",
      () -> new Stem(Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.MUDDY_MANGROVE_ROOTS).pushReaction(PushReaction.DESTROY))
   );
   public static final DeferredHolder<Block, Block> THORN = BLOCKS.register(
      "thorn",
      () -> new Thorn(
         Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().replaceable().sound(SoundType.LODESTONE).pushReaction(PushReaction.DESTROY)
      )
   );
   public static final DeferredHolder<Block, Block> SANDBOX_SAPLING = BLOCKS.register(
      "sandbox_sapling", () -> new SaplingBlock(SandboxTreeGrower.INSTANCE, Properties.ofFullCopy(Blocks.DARK_OAK_SAPLING))
   );
   public static final DeferredHolder<Block, Block> SANDBOX_LOG = BLOCKS.register("sandbox_log", () -> new SandboxLog(Properties.ofFullCopy(Blocks.OAK_LOG)));
   public static final DeferredHolder<Block, Block> SANDBOX_WOOD = BLOCKS.register("sandbox_wood", () -> new SandboxLog(Properties.ofFullCopy(Blocks.OAK_LOG)));
   public static final DeferredHolder<Block, Block> SANDBOX_LEAVES = BLOCKS.register("sandbox_leaves", () -> new LeavesBlock(Properties.ofFullCopy(Blocks.OAK_LEAVES)));
   public static final DeferredHolder<Block, Block> TOTEM = BLOCKS.register("totem", () -> new Totem(Properties.ofFullCopy(Blocks.OAK_LOG)));

   public static void register(IEventBus eventBus) {
      BLOCKS.register(eventBus);
   }
}
