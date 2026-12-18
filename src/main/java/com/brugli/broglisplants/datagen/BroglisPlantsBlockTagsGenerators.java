package com.brugli.broglisplants.datagen;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

public class BroglisPlantsBlockTagsGenerators extends BlockTagsProvider {
   public BroglisPlantsBlockTagsGenerators(PackOutput output, CompletableFuture<Provider> lookupProvider) {
      super(output, lookupProvider, "broglisplants");
   }

   protected void addTags(Provider pProvider) {
      this.tag(BlockTags.REPLACEABLE_BY_TREES).add((Block)BroglisPlantsBlocks.THORN.get());
      this.tag(BlockTags.LEAVES).add((Block)BroglisPlantsBlocks.SANDBOX_LEAVES.get());
      this.tag(BlockTags.LOGS)
         .add((Block)BroglisPlantsBlocks.SANDBOX_LOG.get())
         .add((Block)BroglisPlantsBlocks.SANDBOX_WOOD.get())
         .add((Block)BroglisPlantsBlocks.TOTEM.get());
      this.tag(BlockTags.LOGS_THAT_BURN)
         .add((Block)BroglisPlantsBlocks.SANDBOX_LOG.get())
         .add((Block)BroglisPlantsBlocks.SANDBOX_WOOD.get())
         .add((Block)BroglisPlantsBlocks.TOTEM.get());
   }

   public String getName() {
      return "Block Tags";
   }
}
