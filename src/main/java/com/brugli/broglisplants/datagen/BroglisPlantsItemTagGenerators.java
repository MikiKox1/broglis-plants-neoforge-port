package com.brugli.broglisplants.datagen;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;

public class BroglisPlantsItemTagGenerators extends ItemTagsProvider {
   public BroglisPlantsItemTagGenerators(
      PackOutput p_275343_,
      CompletableFuture<Provider> p_275729_
   ) {
      super(p_275343_, p_275729_, "broglisplants");
   }

   protected void addTags(Provider pProvider) {
      this.tag(ItemTags.LOGS_THAT_BURN)
         .add(((Block)BroglisPlantsBlocks.SANDBOX_LOG.get()).asItem())
         .add(((Block)BroglisPlantsBlocks.SANDBOX_WOOD.get()).asItem())
         .add(((Block)BroglisPlantsBlocks.TOTEM.get()).asItem());
   }
}
