package com.brugli.broglisplants.block.custom;

import com.brugli.broglisplants.block.entity.custom.MandrakeRootEntity;
import com.brugli.broglisplants.entity.BroglisPlantsEntities;
import com.brugli.broglisplants.entity.custom.MandrakeEntity;
import com.brugli.broglisplants.item.BroglisPlantsItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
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
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class MandrakeRoot extends BaseEntityBlock {
   public static final com.mojang.serialization.MapCodec<MandrakeRoot> CODEC = simpleCodec(MandrakeRoot::new);

   @Override
   protected com.mojang.serialization.MapCodec<? extends MandrakeRoot> codec() { return CODEC; }

   public static final BooleanProperty SNUGGLING = BlockStateProperties.ENABLED;
   public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
   protected static final VoxelShape SHAPE = Block.box(3.0, 0.0, 3.0, 13.0, 5.0, 13.0);

   public MandrakeRoot(Properties pProperties) {
      super(pProperties);
      this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(FACING, Direction.NORTH)).setValue(SNUGGLING, Boolean.FALSE));
   }

   @Override
   public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {
      boolean removed = super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
      // BreakEvent can still be cancelled by later listeners; spawn only after actual removal.
      if (removed && level instanceof ServerLevel serverLevel) {
         MandrakeEntity mandrake = BroglisPlantsEntities.MANDRAKE_ENTITY.get().create(serverLevel);
         if (mandrake != null) {
            mandrake.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);
            serverLevel.addFreshEntity(mandrake);
         }
      }
      return removed;
   }

   @Override
   public boolean isRandomlyTicking(BlockState pState) {
      return Boolean.TRUE;
   }

   @Override
   public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
      if (pState.hasBlockEntity() && pLevel.getBlockEntity(pPos) instanceof MandrakeRootEntity mandrakeRootEntity) {
         mandrakeRootEntity.snuggle();
      }
   }

   @Override
   public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
      if ((Boolean)pState.getValue(SNUGGLING)) {
         pLevel.addAlwaysVisibleParticle(
            new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()),
            true,
            pPos.getX() + 0.5 + pRandom.nextDouble() / 3.0 * (pRandom.nextBoolean() ? 0.2 : -0.2),
            pPos.getY(),
            pPos.getZ() + 0.5 + pRandom.nextDouble() / 3.0 * (pRandom.nextBoolean() ? 0.2 : -0.2),
            0.0,
            0.03,
            0.0
         );
         pLevel.addAlwaysVisibleParticle(
            new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()),
            true,
            pPos.getX() + 0.5 + pRandom.nextDouble() / 3.0 * (pRandom.nextBoolean() ? 0.2 : -0.2),
            pPos.getY(),
            pPos.getZ() + 0.5 + pRandom.nextDouble() / 3.0 * (pRandom.nextBoolean() ? 0.2 : -0.2),
            0.0,
            0.03,
            0.0
         );
      }
   }

   @Nullable
   @Override
   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
      return pLevel.isClientSide() ? null : (pLevel1, pPos, pState1, pBlockEntity) -> ((MandrakeRootEntity)pBlockEntity).tick(pLevel1, pPos);
   }

   @Nullable
   @Override
   public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
      return new MandrakeRootEntity(pPos, pState);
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
      return (BlockState)((BlockState)this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection().getOpposite())).setValue(SNUGGLING, Boolean.FALSE);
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
      pBuilder.add(new Property[]{FACING, SNUGGLING});
   }

   @Override
   public Item asItem() {
      return (Item)BroglisPlantsItems.MANDRAKE_ROOT_ITEM.get();
   }
}
