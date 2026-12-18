package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.entity.custom.PitcherPlantEntity;
import com.brugli.broglisplants.item.BroglisPlantsItems;
import com.brugli.broglisplants.tags.BroglisPlantsTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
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
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class PitcherPlant extends BaseEntityBlock {
   public static final com.mojang.serialization.MapCodec<PitcherPlant> CODEC = simpleCodec(PitcherPlant::new);

   @Override
   protected com.mojang.serialization.MapCodec<? extends PitcherPlant> codec() { return CODEC; }

   public static final BooleanProperty HUNGRY = BlockStateProperties.CAN_SUMMON;
   public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
   protected static final VoxelShape SHAPE = Block.box(4.0, 0.0, 4.0, 12.0, 10.0, 12.0);

   public PitcherPlant(Properties pProperties) {
      super(pProperties);
      this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(FACING, Direction.NORTH)).setValue(HUNGRY, Boolean.FALSE));
   }

   @Override
   public boolean isRandomlyTicking(BlockState pState) {
      return !(Boolean)pState.getValue(HUNGRY);
   }

   @Override
   public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
      if (pLevel.getBlockEntity(pPos) instanceof PitcherPlantEntity pitcherPlant) {
         pitcherPlant.advanceFeedingCooldown(pState);
      }
   }

   @Nullable
   @Override
   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
      return pLevel.isClientSide() ? null : (pLevel1, pPos, pState1, pBlockEntity) -> ((PitcherPlantEntity)pBlockEntity).tick(pLevel1, pPos);
   }

   @Nullable
   @Override
   public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
      return new PitcherPlantEntity(pPos, pState);
   }

   @Override
   public RenderShape getRenderShape(BlockState state) {
      return RenderShape.ENTITYBLOCK_ANIMATED;
   }

   @Override
   public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
      Vec3 vec3 = pState.getOffset(pLevel, pPos);
      return SHAPE.move(vec3.x, vec3.y, vec3.z);
   }

   protected boolean mayPlaceOn(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
      return pState.is(BlockTags.DIRT) || pState.is(Blocks.FARMLAND);
   }

   @Override
   public BlockState updateShape(BlockState pState, Direction pFacing, BlockState pFacingState, LevelAccessor pLevel, BlockPos pCurrentPos, BlockPos pFacingPos) {
      return !pState.canSurvive(pLevel, pCurrentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(pState, pFacing, pFacingState, pLevel, pCurrentPos, pFacingPos);
   }

   @Override
   public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
      BlockPos blockpos = pPos.below();
      BlockState soil = pLevel.getBlockState(blockpos);
      var support = soil.canSustainPlant(pLevel, blockpos, Direction.UP, pState);
      return support == net.neoforged.neoforge.common.util.TriState.DEFAULT
         ? this.mayPlaceOn(soil, pLevel, blockpos)
         : support == net.neoforged.neoforge.common.util.TriState.TRUE;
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
   public BlockState getStateForPlacement(BlockPlaceContext pContext) {
      return (BlockState)((BlockState)this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection().getOpposite())).setValue(HUNGRY, Boolean.FALSE);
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
      pBuilder.add(new Property[]{FACING, HUNGRY});
   }

   @Override
   public void entityInside(BlockState pState, Level pLevel, BlockPos pPos, Entity pEntity) {
      if (!pLevel.isClientSide && pState.getValue(HUNGRY) && pEntity instanceof ItemEntity item
            && !item.getItem().isEmpty() && item.getItem().is(BroglisPlantsTags.Items.PITCHER_PLANT_FOOD)
            && pLevel.getBlockEntity(pPos) instanceof PitcherPlantEntity pitcherPlant
            && pitcherPlant.canAcceptFood() && pitcherPlant.spitBone()) {
         item.setItem(item.getItem().copyWithCount(item.getItem().getCount() - 1));
         pLevel.setBlock(pPos, pState.setValue(HUNGRY, Boolean.FALSE), 2);
      }
   }

   @Override
   public Item asItem() {
      return (Item)BroglisPlantsItems.PITCHER_PLANT_ITEM.get();
   }
}
