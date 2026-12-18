package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.item.BroglisPlantsItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrowingPlantBodyBlock;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Stem extends GrowingPlantBodyBlock implements LiquidBlockContainer {
   public static final com.mojang.serialization.MapCodec<Stem> CODEC = simpleCodec(Stem::new);

   @Override
   protected com.mojang.serialization.MapCodec<? extends Stem> codec() { return CODEC; }

   protected static final VoxelShape SHAPE = Block.box(5.0, 0.0, 5.0, 11.0, 16.0, 11.0);

   public Stem(Properties pProperties) {
      super(pProperties, Direction.UP, Shapes.block(), true);
   }

   @Override
   public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
      return SHAPE;
   }

   @Override
   protected GrowingPlantHeadBlock getHeadBlock() {
      return (GrowingPlantHeadBlock)BroglisPlantsBlocks.GIANT_LILY.get();
   }

   @Override
   public FluidState getFluidState(BlockState pState) {
      return Fluids.WATER.getSource(false);
   }

   @Override
   protected boolean canAttachTo(BlockState pState) {
      return !pState.is(Blocks.MAGMA_BLOCK);
   }

   @Override
   public boolean canPlaceLiquid(net.minecraft.world.entity.player.Player player, BlockGetter pLevel, BlockPos pPos, BlockState pState, Fluid pFluid) {
      return false;
   }

   @Override
   public boolean placeLiquid(LevelAccessor pLevel, BlockPos pPos, BlockState pState, FluidState pFluidState) {
      return false;
   }

   @Override
   public Item asItem() {
      return (Item)BroglisPlantsItems.GIANT_LILY_ITEM.get();
   }
}
