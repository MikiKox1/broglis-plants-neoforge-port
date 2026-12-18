package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.entity.custom.SeedBombEntity;
import com.brugli.broglisplants.item.BroglisPlantsItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.CommonHooks;
import org.jetbrains.annotations.Nullable;

public class SeedBomb extends BaseEntityBlock implements BonemealableBlock {
   public static final com.mojang.serialization.MapCodec<SeedBomb> CODEC = simpleCodec(SeedBomb::new);

   @Override
   protected com.mojang.serialization.MapCodec<? extends SeedBomb> codec() { return CODEC; }

   public static final int MAX_AGE = 3;
   public static final IntegerProperty AGE = BlockStateProperties.AGE_3;
   protected static final VoxelShape STEM_SHAPE = Block.box(6.0, 12.0, 6.0, 10.0, 16.0, 10.0);
   protected static final VoxelShape SMALL_SHAPE = Block.box(5.0, 8.0, 5.0, 11.0, 16.0, 11.0);
   protected static final VoxelShape SHAPE = Block.box(3.0, 7.0, 3.0, 13.0, 16.0, 13.0);

   public SeedBomb(Properties pProperties) {
      super(pProperties);
      this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue(AGE, 0));
   }

   @Nullable
   @Override
   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
      return pLevel.isClientSide() ? null : (pLevel1, pPos, pState1, pBlockEntity) -> ((SeedBombEntity)pBlockEntity).tick(pLevel1, pPos);
   }

   @Nullable
   @Override
   public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
      return new SeedBombEntity(pPos, pState);
   }

   @Override
   public RenderShape getRenderShape(BlockState state) {
      return RenderShape.MODEL;
   }

   @Override
   public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
      if ((Integer)pState.getValue(AGE) == 1) {
         return STEM_SHAPE;
      } else {
         return pState.getValue(AGE) == 2 ? SMALL_SHAPE : SHAPE;
      }
   }

   @Override
   public boolean isRandomlyTicking(BlockState pState) {
      return (Integer)pState.getValue(AGE) < 3;
   }

   @Override
   public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
      int i = (Integer)pState.getValue(AGE);
      if (i < 3 && CommonHooks.canCropGrow(pLevel, pPos, pState, pRandom.nextInt(5) == 0)) {
         BlockState blockstate = (BlockState)pState.setValue(AGE, i + 1);
         pLevel.setBlock(pPos, blockstate, 2);
         pLevel.gameEvent(GameEvent.BLOCK_CHANGE, pPos, Context.of(blockstate));
         CommonHooks.fireCropGrowPost(pLevel, pPos, pState);
      }
   }

   protected boolean mayPlaceOn(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
      return pState.is(BlockTags.LEAVES);
   }

   @Override
   public BlockState updateShape(BlockState pState, Direction pFacing, BlockState pFacingState, LevelAccessor pLevel, BlockPos pCurrentPos, BlockPos pFacingPos) {
      return !pState.canSurvive(pLevel, pCurrentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(pState, pFacing, pFacingState, pLevel, pCurrentPos, pFacingPos);
   }

   @Override
   public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
      BlockPos blockpos = pPos.above();
      return pState.getBlock() == this ? pLevel.getBlockState(blockpos).is(BlockTags.LEAVES) : this.mayPlaceOn(pLevel.getBlockState(blockpos), pLevel, blockpos);
   }

   @Override
   public boolean propagatesSkylightDown(BlockState pState, BlockGetter pReader, BlockPos pPos) {
      return pState.getFluidState().isEmpty();
   }

   @Override
   public boolean isPathfindable(BlockState pState, PathComputationType pType) {
      return pType == PathComputationType.AIR && !this.hasCollision ? true : super.isPathfindable(pState, pType);
   }

   @Override
   public boolean isValidBonemealTarget(LevelReader pLevel, BlockPos pPos, BlockState pState) {
      return (Integer)pState.getValue(AGE) != 3;
   }

   @Override
   public boolean isBonemealSuccess(Level pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState) {
      return true;
   }

   protected int getBonemealAgeIncrease(Level pLevel) {
      return Mth.nextInt(pLevel.random, 0, 2);
   }

   @Override
   public void performBonemeal(ServerLevel pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState) {
      int i = (Integer)pState.getValue(AGE) + this.getBonemealAgeIncrease(pLevel);
      int j = 3;
      if (i > j) {
         i = j;
      }

      pLevel.setBlock(pPos, (BlockState)pState.setValue(AGE, i), 2);
   }

   @Override
   protected void createBlockStateDefinition(Builder<Block, BlockState> pBuilder) {
      pBuilder.add(new Property[]{AGE});
   }

   @Override
   public Item asItem() {
      return (Item)BroglisPlantsItems.SEED_BOMB_ITEM.get();
   }
}
