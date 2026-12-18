package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.entity.custom.StinkyFlowerEntity;
import com.brugli.broglisplants.item.BroglisPlantsItems;
import com.brugli.broglisplants.particle.BroglisPlantsParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class StinkyFlower extends BaseEntityBlock {
   public static final com.mojang.serialization.MapCodec<StinkyFlower> CODEC = simpleCodec(StinkyFlower::new);

   @Override
   protected com.mojang.serialization.MapCodec<? extends StinkyFlower> codec() { return CODEC; }

   public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
   protected static final VoxelShape SHAPE = Block.box(4.0, 0.0, 4.0, 12.0, 5.0, 12.0);
   public static final VoxelShape HITBOX = Block.box(-32.0, -16.0, -32.0, 48.0, 32.0, 48.0);

   public StinkyFlower(Properties pProperties) {
      super(pProperties);
      this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue(FACING, Direction.NORTH));
   }

   @Nullable
   @Override
   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
      return pLevel.isClientSide() ? null : (pLevel1, pPos, pState1, pBlockEntity) -> ((StinkyFlowerEntity)pBlockEntity).tick(pLevel1, pPos);
   }

   @Nullable
   @Override
   public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
      return new StinkyFlowerEntity(pPos, pState);
   }

   @Override
   public RenderShape getRenderShape(BlockState state) {
      return RenderShape.INVISIBLE;
   }

   @Override
   public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
      return SHAPE;
   }

   protected boolean mayPlaceOn(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
      return pState.is(BlockTags.SUPPORTS_VEGETATION);
   }

   @Override
   public BlockState updateShape(BlockState pState, LevelReader pLevel, net.minecraft.world.level.ScheduledTickAccess ticks, BlockPos pCurrentPos, Direction pFacing, BlockPos pFacingPos, BlockState pFacingState, net.minecraft.util.RandomSource random) {
      return !pState.canSurvive(pLevel, pCurrentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(pState, pLevel, ticks, pCurrentPos, pFacing, pFacingPos, pFacingState, random);
   }

   @Override
   public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
      BlockPos blockpos = pPos.below();
      BlockState soil = pLevel.getBlockState(blockpos);
      var support = soil.canSustainPlant(pLevel, blockpos, Direction.UP, pState);
      return support.isDefault()
         ? this.mayPlaceOn(soil, pLevel, blockpos)
         : support.isTrue();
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
   protected void createBlockStateDefinition(Builder<Block, BlockState> pBuilder) {
      pBuilder.add(new Property[]{FACING});
   }

   @Override
   public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
      float chance = 0.65F;
      if (chance < pRandom.nextFloat()) {
         double d1 = pLevel.getRandom().nextDouble() * 0.1 + 0.1;
         pLevel.addParticle(
            (ParticleOptions)BroglisPlantsParticles.STINKY_FLOWER_PARTICLES.get(),
            pPos.getX() + 0.35 + d1,
            pPos.getY() + 0.2,
            pPos.getZ() + 0.35 + d1,
            0.0,
            0.02,
            0.0
         );
      }
   }

   @Override
   public Item asItem() {
      return (Item)BroglisPlantsItems.STINKY_FLOWER_ITEM.get();
   }
}
