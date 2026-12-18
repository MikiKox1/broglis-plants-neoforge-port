package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class SandboxLog extends FlammableRotatedPillarBlock {
   public SandboxLog(Properties pProperties) {
      super(pProperties);
   }

   @Override
   public void onPlace(BlockState pState, Level pLevel, BlockPos pPos, BlockState pOldState, boolean pMovedByPiston) {
      super.onPlace(pState, pLevel, pPos, pOldState, pMovedByPiston);
      if (pLevel.getBlockState(pPos.north(-1)).is(Blocks.AIR) || pLevel.getBlockState(pPos.north(-1)).canBeReplaced()) {
         pLevel.setBlock(pPos.north(-1), (BlockState)((Block)BroglisPlantsBlocks.THORN.get()).defaultBlockState().setValue(Thorn.FACING, Direction.SOUTH), 2);
      }

      if (pLevel.getBlockState(pPos.north(1)).is(Blocks.AIR) || pLevel.getBlockState(pPos.north(1)).canBeReplaced()) {
         pLevel.setBlock(pPos.north(1), (BlockState)((Block)BroglisPlantsBlocks.THORN.get()).defaultBlockState().setValue(Thorn.FACING, Direction.NORTH), 2);
      }

      if (pLevel.getBlockState(pPos.east(-1)).is(Blocks.AIR) || pLevel.getBlockState(pPos.east(-1)).canBeReplaced()) {
         pLevel.setBlock(pPos.east(-1), (BlockState)((Block)BroglisPlantsBlocks.THORN.get()).defaultBlockState().setValue(Thorn.FACING, Direction.WEST), 2);
      }

      if (pLevel.getBlockState(pPos.east(1)).is(Blocks.AIR) || pLevel.getBlockState(pPos.east(1)).canBeReplaced()) {
         pLevel.setBlock(pPos.east(1), (BlockState)((Block)BroglisPlantsBlocks.THORN.get()).defaultBlockState().setValue(Thorn.FACING, Direction.EAST), 2);
      }
   }

   @Override
   protected BlockState carve(BlockState state, RandomSource random) {
      return BroglisPlantsBlocks.TOTEM.get().defaultBlockState().setValue(Totem.STYLE, random.nextInt(1, 4)).setValue(AXIS, state.getValue(AXIS));
   }
}
