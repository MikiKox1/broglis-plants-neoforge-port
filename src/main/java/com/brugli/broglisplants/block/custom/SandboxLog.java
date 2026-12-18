package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.neoforged.neoforge.common.ItemAbility;

public class SandboxLog extends FlammableRotatedPillarBlock {
   public static final com.mojang.serialization.MapCodec<SandboxLog> CODEC = simpleCodec(SandboxLog::new);

   @Override
   public com.mojang.serialization.MapCodec<? extends SandboxLog> codec() { return CODEC; }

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

   @Nullable
   @Override
   public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
      return !(context.getItemInHand().getItem() instanceof AxeItem)
            || !state.is((Block)BroglisPlantsBlocks.SANDBOX_LOG.get()) && !state.is((Block)BroglisPlantsBlocks.SANDBOX_WOOD.get())
         ? super.getToolModifiedState(state, context, itemAbility, simulate)
         : (BlockState)((BlockState)((Block)BroglisPlantsBlocks.TOTEM.get()).defaultBlockState().setValue(Totem.STYLE, RandomSource.create().nextInt(1, 4)))
            .setValue(AXIS, (Axis)state.getValue(AXIS));
   }
}
