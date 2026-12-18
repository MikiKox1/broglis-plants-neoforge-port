package com.brugli.broglisplants.datagen;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class BroglisPlantsBlockTagsGenerators extends BlockTagsProvider {
   public BroglisPlantsBlockTagsGenerators(PackOutput output, CompletableFuture<Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
      super(output, lookupProvider, "broglisplants", existingFileHelper);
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
