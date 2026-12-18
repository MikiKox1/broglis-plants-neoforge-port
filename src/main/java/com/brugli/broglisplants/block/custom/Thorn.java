package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Thorn extends HorizontalDirectionalBlock {
   public static final com.mojang.serialization.MapCodec<Thorn> CODEC = simpleCodec(Thorn::new);

   @Override
   protected com.mojang.serialization.MapCodec<? extends Thorn> codec() { return CODEC; }

   public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
   protected static final VoxelShape SHAPE = Block.box(8.0, 8.0, 8.0, 8.0, 8.0, 8.0);

   public Thorn(Properties pProperties) {
      super(pProperties);
   }

   protected boolean mayPlaceOn(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
      return pState.is((Block)BroglisPlantsBlocks.SANDBOX_LOG.get()) || pState.is((Block)BroglisPlantsBlocks.SANDBOX_WOOD.get());
   }

   @Override
   public BlockState updateShape(BlockState pState, LevelReader pLevel, net.minecraft.world.level.ScheduledTickAccess ticks, BlockPos pCurrentPos, Direction pFacing, BlockPos pFacingPos, BlockState pFacingState, net.minecraft.util.RandomSource random) {
      return !pState.canSurvive(pLevel, pCurrentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(pState, pLevel, ticks, pCurrentPos, pFacing, pFacingPos, pFacingState, random);
   }

   @Override
   public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
      return SHAPE;
   }

   @Override
   public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
      BlockPos blockpos = pPos.relative((Direction)pState.getValue(FACING), -1);
      return pState.getBlock() != this
         ? this.mayPlaceOn(pLevel.getBlockState(blockpos), pLevel, blockpos)
         : pLevel.getBlockState(blockpos).is((Block)BroglisPlantsBlocks.SANDBOX_LOG.get())
            || pLevel.getBlockState(blockpos).is((Block)BroglisPlantsBlocks.SANDBOX_WOOD.get());
   }

   @Override
   public boolean propagatesSkylightDown(BlockState pState) {
      return pState.getFluidState().isEmpty();
   }

   @Override
   public boolean isPathfindable(BlockState pState, PathComputationType pType) {
      return pType == PathComputationType.AIR && !this.hasCollision ? true : super.isPathfindable(pState, pType);
   }

   @Override
   public BlockState getStateForPlacement(BlockPlaceContext pContext) {
      return (BlockState)this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection().getOpposite());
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
   public void entityInside(BlockState pState, Level pLevel, BlockPos pPos, Entity pEntity, net.minecraft.world.entity.InsideBlockEffectApplier effectApplier, boolean isPrecise) {
      if (pEntity instanceof Player player || pEntity instanceof Monster var6) {
         ((LivingEntity)pEntity).addEffect(new MobEffectInstance(MobEffects.POISON, 101, 0, true, true));
         if (pLevel instanceof net.minecraft.server.level.ServerLevel serverLevel) pEntity.hurtServer(serverLevel, pEntity.damageSources().cactus(), 0.5F);
         float f1 = Mth.clamp(((LivingEntity)pEntity).getSpeed() * 1.65F, 0.2F, 2.0F);
         Vec3 vec3 = pEntity.position();
         Vec3 pokeDirection = new Vec3(pPos.getX() - vec3.x(), 0.0, pPos.getZ() - vec3.z()).normalize();
         ((LivingEntity)pEntity).knockback(f1, pokeDirection.x(), pokeDirection.z() * 2.0);
      }

      super.entityInside(pState, pLevel, pPos, pEntity, effectApplier, isPrecise);
   }

   @Override
   protected void createBlockStateDefinition(Builder<Block, BlockState> pBuilder) {
      pBuilder.add(new Property[]{FACING});
   }
}
