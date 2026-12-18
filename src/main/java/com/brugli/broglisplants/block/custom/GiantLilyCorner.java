package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.item.BroglisPlantsItems;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GiantLilyCorner extends HorizontalDirectionalBlock implements LiquidBlockContainer {
   public static final com.mojang.serialization.MapCodec<GiantLilyCorner> CODEC = simpleCodec(GiantLilyCorner::new);

   @Override
   protected com.mojang.serialization.MapCodec<? extends GiantLilyCorner> codec() { return CODEC; }

   public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
   protected static final VoxelShape NORTH_SHAPE = Block.box(2.0, 14.0, 2.0, 16.0, 16.0, 16.0);
   protected static final VoxelShape EAST_SHAPE = Block.box(0.0, 14.0, 2.0, 14.0, 16.0, 16.0);
   protected static final VoxelShape SOUTH_SHAPE = Block.box(0.0, 14.0, 0.0, 14.0, 16.0, 14.0);
   protected static final VoxelShape WEST_SHAPE = Block.box(2.0, 14.0, 0.0, 16.0, 16.0, 14.0);
   protected static final VoxelShape NORTH_SUPPORT_SHAPE = Block.box(2.0, 14.0, 2.0, 16.0, 15.0, 16.0);
   protected static final VoxelShape EAST_SUPPORT_SHAPE = Block.box(0.0, 14.0, 2.0, 14.0, 15.0, 16.0);
   protected static final VoxelShape SOUTH_SUPPORT_SHAPE = Block.box(0.0, 14.0, 0.0, 14.0, 15.0, 14.0);
   protected static final VoxelShape WEST_SUPPORT_SHAPE = Block.box(2.0, 14.0, 0.0, 16.0, 15.0, 14.0);

   public GiantLilyCorner(Properties pProperties) {
      super(pProperties);
   }

   @Override
   public VoxelShape getCollisionShape(BlockState pState, BlockGetter p_221562_, BlockPos p_221563_, CollisionContext p_221564_) {
      Direction direction = (Direction)pState.getValue(FACING);
      switch (direction) {
         case NORTH:
            return NORTH_SUPPORT_SHAPE;
         case SOUTH:
            return SOUTH_SUPPORT_SHAPE;
         case WEST:
            return WEST_SUPPORT_SHAPE;
         default:
            return EAST_SUPPORT_SHAPE;
      }
   }

   @Override
   public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
      Direction direction = (Direction)pState.getValue(FACING);
      switch (direction) {
         case NORTH:
            return NORTH_SHAPE;
         case SOUTH:
            return SOUTH_SHAPE;
         case WEST:
            return WEST_SHAPE;
         default:
            return EAST_SHAPE;
      }
   }

   @Override
   public BlockState updateShape(BlockState pState, Direction pDirection, BlockState pNeighborState, LevelAccessor pLevel, BlockPos pPos, BlockPos pNeighborPos) {
      return pDirection == ((Direction)pState.getValue(FACING)).getOpposite() && !pState.canSurvive(pLevel, pPos)
         ? Blocks.AIR.defaultBlockState()
         : super.updateShape(pState, pDirection, pNeighborState, pLevel, pPos, pNeighborPos);
   }

   @Override
   public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
      if (pState.getValue(FACING) == Direction.SOUTH) {
         return pLevel.getBlockState(pPos.offset(-1, 0, -1)).is((Block)BroglisPlantsBlocks.GIANT_LILY.get());
      } else if (pState.getValue(FACING) == Direction.EAST) {
         return pLevel.getBlockState(pPos.offset(-1, 0, 1)).is((Block)BroglisPlantsBlocks.GIANT_LILY.get());
      } else {
         return pState.getValue(FACING) == Direction.NORTH
            ? pLevel.getBlockState(pPos.offset(1, 0, 1)).is((Block)BroglisPlantsBlocks.GIANT_LILY.get())
            : pLevel.getBlockState(pPos.offset(1, 0, -1)).is((Block)BroglisPlantsBlocks.GIANT_LILY.get());
      }
   }

   @Override
   public BlockState rotate(BlockState pState, Rotation pRotation) {
      return (BlockState)pState.setValue(FACING, pRotation.rotate((Direction)pState.getValue(FACING)));
   }

   @Override
   public BlockState mirror(BlockState pState, Mirror pMirror) {
      return pState.rotate(pMirror.getRotation((Direction)pState.getValue(FACING)));
   }

   @Override
   protected void createBlockStateDefinition(Builder<Block, BlockState> pBuilder) {
      pBuilder.add(new Property[]{FACING});
   }

   @Override
   public boolean canPlaceLiquid(net.minecraft.world.entity.player.Player player, BlockGetter pLevel, BlockPos pPos, BlockState pState, Fluid pFluid) {
      return false;
   }

   @Override
   public boolean placeLiquid(LevelAccessor pLevel, BlockPos pPos, BlockState pState, FluidState pFluidState) {
      return false;
   }

   @Nullable
   @Override
   public BlockState getStateForPlacement(BlockPlaceContext pContext) {
      FluidState fluidstate = pContext.getLevel().getFluidState(pContext.getClickedPos());
      return fluidstate.is(FluidTags.WATER) && fluidstate.getAmount() == 8 ? super.getStateForPlacement(pContext) : null;
   }

   @Override
   public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pMovedByPiston) {
      if (pState.getValue(FACING) == Direction.NORTH && pLevel.getBlockState(pPos.offset(1, 0, 1)).is((Block)BroglisPlantsBlocks.GIANT_LILY.get())) {
         pLevel.destroyBlock(pPos.offset(1, 0, 1), true);
      }

      if (pState.getValue(FACING) == Direction.EAST && pLevel.getBlockState(pPos.offset(-1, 0, 1)).is((Block)BroglisPlantsBlocks.GIANT_LILY.get())) {
         pLevel.destroyBlock(pPos.offset(-1, 0, 1), true);
      }

      if (pState.getValue(FACING) == Direction.SOUTH && pLevel.getBlockState(pPos.offset(-1, 0, -1)).is((Block)BroglisPlantsBlocks.GIANT_LILY.get())) {
         pLevel.destroyBlock(pPos.offset(-1, 0, -1), true);
      }

      if (pState.getValue(FACING) == Direction.WEST && pLevel.getBlockState(pPos.offset(1, 0, -1)).is((Block)BroglisPlantsBlocks.GIANT_LILY.get())) {
         pLevel.destroyBlock(pPos.offset(1, 0, -1), true);
      }

      super.onRemove(pState, pLevel, pPos, pNewState, pMovedByPiston);
   }

   @Override
   public FluidState getFluidState(BlockState pState) {
      return Fluids.WATER.getSource(false);
   }

   @Override
   public Item asItem() {
      return (Item)BroglisPlantsItems.GIANT_LILY_ITEM.get();
   }
}
