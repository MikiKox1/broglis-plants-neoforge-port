package com.brugli.broglisplants.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class FlammableRotatedPillarBlock extends RotatedPillarBlock {
   public static final com.mojang.serialization.MapCodec<FlammableRotatedPillarBlock> CODEC = simpleCodec(FlammableRotatedPillarBlock::new);

   @Override
   public com.mojang.serialization.MapCodec<? extends FlammableRotatedPillarBlock> codec() { return CODEC; }

   public FlammableRotatedPillarBlock(Properties pProperties) {
      super(pProperties);
   }

   @Override
   public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
      return true;
   }

   @Override
   public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
      return 5;
   }

   @Override
   public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
      return 5;
   }
}
