package com.brugli.broglisplants.worldgen.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.block.custom.Thorn;
import com.brugli.broglisplants.block.custom.Totem;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class TotemFeature extends Feature<NoneFeatureConfiguration> {
   public TotemFeature(Codec<NoneFeatureConfiguration> p_66219_) {
      super(p_66219_);
   }

   public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> p_159956_) {
      BlockPos blockpos = p_159956_.origin();
      RandomSource randomsource = p_159956_.random();
      WorldGenLevel worldgenlevel = p_159956_.level();

      while (worldgenlevel.isEmptyBlock(blockpos) && blockpos.getY() > worldgenlevel.getMinY() + 2) {
         blockpos = blockpos.below();
      }

      if (!worldgenlevel.getBlockState(blockpos).is(BlockTags.SUBSTRATE_OVERWORLD)) {
         return false;
      }

      int i = randomsource.nextInt(3, 4);

      // Check the whole column before writing: modded terrain may contain an overhang.
      for (int height = 1; height <= i; height++) {
         BlockPos target = blockpos.above(height);
         BlockState targetState = worldgenlevel.getBlockState(target);
         if (worldgenlevel.isOutsideBuildHeight(target) || !targetState.canBeReplaced()) return false;
      }

      for (int k = 0; k <= i; k++) {
         {
            if (k == i) {
               worldgenlevel.setBlock(
                  blockpos, (BlockState)((Block)BroglisPlantsBlocks.TOTEM.get()).defaultBlockState().setValue(Totem.STYLE, randomsource.nextInt(1, 5)), 2
               );
            } else {
               worldgenlevel.setBlock(blockpos, ((Block)BroglisPlantsBlocks.SANDBOX_LOG.get()).defaultBlockState(), 2);
               if (worldgenlevel.isStateAtPosition(blockpos.relative(Direction.NORTH, 1), BlockStateBase::isAir)) {
                  worldgenlevel.setBlock(
                     blockpos.relative(Direction.NORTH, 1),
                     (BlockState)((Block)BroglisPlantsBlocks.THORN.get()).defaultBlockState().setValue(Thorn.FACING, Direction.NORTH),
                     2
                  );
               }

               if (worldgenlevel.isStateAtPosition(blockpos.relative(Direction.NORTH, -1), BlockStateBase::isAir)) {
                  worldgenlevel.setBlock(
                     blockpos.relative(Direction.NORTH, -1),
                     (BlockState)((Block)BroglisPlantsBlocks.THORN.get()).defaultBlockState().setValue(Thorn.FACING, Direction.SOUTH),
                     2
                  );
               }

               if (worldgenlevel.isStateAtPosition(blockpos.relative(Direction.EAST, 1), BlockStateBase::isAir)) {
                  worldgenlevel.setBlock(
                     blockpos.relative(Direction.EAST, 1),
                     (BlockState)((Block)BroglisPlantsBlocks.THORN.get()).defaultBlockState().setValue(Thorn.FACING, Direction.EAST),
                     2
                  );
               }

               if (worldgenlevel.isStateAtPosition(blockpos.relative(Direction.EAST, -1), BlockStateBase::isAir)) {
                  worldgenlevel.setBlock(
                     blockpos.relative(Direction.EAST, -1),
                     (BlockState)((Block)BroglisPlantsBlocks.THORN.get()).defaultBlockState().setValue(Thorn.FACING, Direction.WEST),
                     2
                  );
               }
            }
         }

         blockpos = blockpos.above();
      }

      return true;
   }
}
