package com.brugli.broglisplants.block.custom;

import net.minecraft.core.Direction.Axis;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class Totem extends FlammableRotatedPillarBlock {
   public static final IntegerProperty STYLE = IntegerProperty.create("style", 1, 4);

   public Totem(Properties pProperties) {
      super(pProperties);
      this.registerDefaultState(
         (BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(STYLE, RandomSource.create().nextInt(1, 5))).setValue(AXIS, Axis.Y)
      );
   }

   @Override
   protected BlockState carve(BlockState state, RandomSource random) {
      return state.setValue(STYLE, random.nextInt(1, 5)).setValue(AXIS, state.getValue(AXIS));
   }

   @Override
   protected void createBlockStateDefinition(Builder<Block, BlockState> pBuilder) {
      pBuilder.add(new Property[]{STYLE, AXIS});
   }

   @Override
   public BlockState getStateForPlacement(BlockPlaceContext pContext) {
      return (BlockState)((BlockState)this.defaultBlockState().setValue(STYLE, RandomSource.create().nextInt(1, 5)))
         .setValue(AXIS, pContext.getClickedFace().getAxis());
   }
}
