package com.brugli.broglisplants.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public abstract class FlammableRotatedPillarBlock extends RotatedPillarBlock {
   public FlammableRotatedPillarBlock(Properties pProperties) {
      super(pProperties);
   }

   // 26.3 axes no longer call the old NeoForge tool-state hook during vanilla use.
   @Override
   protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
         Player player, InteractionHand hand, BlockHitResult hit) {
      if (!stack.is(ItemTags.AXES)) return super.useItemOn(stack, state, level, pos, player, hand, hit);
      if (!level.isClientSide()) {
         BlockState carved = carve(state, RandomSource.create());
         level.setBlock(pos, carved, Block.UPDATE_ALL);
         level.playSound(null, pos, SoundEvents.AXE_STRIP.value(), SoundSource.BLOCKS, 1, 1);
         level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
         stack.hurtAndBreak(1, player, hand);
      }
      return InteractionResult.SUCCESS_SERVER;
   }

   protected abstract BlockState carve(BlockState state, RandomSource random);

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
