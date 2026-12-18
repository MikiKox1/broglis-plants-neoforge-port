package com.brugli.broglisplants.worldgen.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.block.custom.GiantLily;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.chunk.ChunkGenerator;

public record GiantLilyFeature(IntProvider count) implements Feature {
   // Kept for data compatibility. The original implementation never consumes count.
   public static final MapCodec<GiantLilyFeature> CODEC =
      IntProviders.NON_NEGATIVE_CODEC.fieldOf("count").xmap(GiantLilyFeature::new, GiantLilyFeature::count);

   @Override
   public MapCodec<GiantLilyFeature> codec() { return CODEC; }

   @Override
   public boolean place(WorldGenLevel worldgenlevel, ChunkGenerator generator, RandomSource randomsource, BlockPos blockpos) {
      int i = 0;
      int j = worldgenlevel.getHeight(Types.OCEAN_FLOOR, blockpos.getX(), blockpos.getZ());
      int k = 62;
      BlockPos blockpos1 = new BlockPos(blockpos.getX(), j, blockpos.getZ());
      if (worldgenlevel.getBlockState(blockpos1).is(Blocks.WATER) && j > 52) {
         BlockState blockstate = ((Block)BroglisPlantsBlocks.GIANT_LILY.get()).defaultBlockState();
         BlockState blockstate1 = ((Block)BroglisPlantsBlocks.STEM.get()).defaultBlockState();

         for (int l = 0; l <= k; l++) {
            if (worldgenlevel.getBlockState(blockpos1).is(Blocks.WATER) && blockstate1.canSurvive(worldgenlevel, blockpos1)) {
               if (l == k) {
                  worldgenlevel.setBlock(blockpos1, (BlockState)blockstate.setValue(GiantLily.AGE, randomsource.nextInt(4) + 20), 2);
                  worldgenlevel.scheduleTick(blockpos1, blockstate.getBlock(), 0);
                  i++;
               } else {
                  worldgenlevel.setBlock(blockpos1, blockstate1, 2);
               }
            } else if (l > 0) {
               BlockPos blockpos2 = blockpos1.below();
               if (blockstate.canSurvive(worldgenlevel, blockpos2)
                  && !worldgenlevel.getBlockState(blockpos2.below()).is((Block)BroglisPlantsBlocks.GIANT_LILY.get())) {
                  worldgenlevel.setBlock(blockpos2, (BlockState)blockstate.setValue(GiantLily.AGE, randomsource.nextInt(4) + 20), 2);
                  worldgenlevel.scheduleTick(blockpos2, blockstate.getBlock(), 0);
                  i++;
               }
               break;
            }

            blockpos1 = blockpos1.above();
         }
      }

      return i > 0;
   }
}
