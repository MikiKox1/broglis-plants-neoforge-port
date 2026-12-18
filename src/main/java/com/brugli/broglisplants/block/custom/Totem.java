package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import javax.annotation.Nullable;
import net.minecraft.core.Direction.Axis;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.common.ItemAbility;

public class Totem extends FlammableRotatedPillarBlock {
   public static final com.mojang.serialization.MapCodec<Totem> CODEC = simpleCodec(Totem::new);

   @Override
   public com.mojang.serialization.MapCodec<? extends Totem> codec() { return CODEC; }

   public static final IntegerProperty STYLE = IntegerProperty.create("style", 1, 4);

   public Totem(Properties pProperties) {
      super(pProperties);
      this.registerDefaultState(
         (BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(STYLE, RandomSource.create().nextInt(1, 5))).setValue(AXIS, Axis.Y)
      );
   }

   @Nullable
   @Override
   public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
      return context.getItemInHand().getItem() instanceof AxeItem && state.is((Block)BroglisPlantsBlocks.TOTEM.get())
         ? (BlockState)((BlockState)((Block)BroglisPlantsBlocks.TOTEM.get()).defaultBlockState().setValue(STYLE, RandomSource.create().nextInt(1, 5)))
            .setValue(AXIS, (Axis)state.getValue(AXIS))
         : super.getToolModifiedState(state, context, itemAbility, simulate);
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
