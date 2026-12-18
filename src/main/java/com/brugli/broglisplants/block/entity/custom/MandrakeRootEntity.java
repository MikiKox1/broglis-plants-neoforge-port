package com.brugli.broglisplants.block.entity.custom;

import com.brugli.broglisplants.block.custom.MandrakeRoot;
import com.brugli.broglisplants.block.entity.BroglisPlantsBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;
import software.bernie.geckolib.util.RenderUtil;

public class MandrakeRootEntity extends BlockEntity implements GeoBlockEntity {
   public int timer = 47;
   private static final RawAnimation SNUGGLE = RawAnimation.begin().thenPlay("snuggle");
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

   public MandrakeRootEntity(BlockPos pPos, BlockState pBlockState) {
      super((BlockEntityType)BroglisPlantsBlockEntities.MANDRAKE_ROOT_ENTITY.get(), pPos, pBlockState);
      SingletonGeoAnimatable.registerSyncedAnimatable(this);
   }

   public void registerControllers(ControllerRegistrar controllerRegistrar) {
      controllerRegistrar.add(
         new AnimationController[]{
            new AnimationController<MandrakeRootEntity>(this, "snuggle_controller", 0, state -> PlayState.CONTINUE)
               .triggerableAnim("snuggle", SNUGGLE)
               .setSoundKeyframeHandler(
                  state -> {
                     if (state.getKeyframeData().getSound().matches("sound")) {
                        this.getLevel()
                           .playLocalSound(
                              this.getBlockPos().getX(),
                              this.getBlockPos().getY(),
                              this.getBlockPos().getZ(),
                              SoundEvents.GRASS_HIT,
                              SoundSource.BLOCKS,
                              0.5F,
                              1.0F,
                              false
                           );
                     }
                  }
               )
         }
      );
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public double getTick(Object blockEntity) {
      return RenderUtil.getCurrentTick();
   }

   public void snuggle() {
      if (this.level instanceof ServerLevel) {
         BlockState pState = this.getBlockState();
         this.level.setBlock(this.getBlockPos(), (BlockState)pState.setValue(MandrakeRoot.SNUGGLING, Boolean.TRUE), 2);
         this.timer = 0;
         this.setChanged();
         this.triggerAnim("snuggle_controller", "snuggle");
      }
   }

   public void tick(Level serverLevel, BlockPos pPos) {
      if (serverLevel.isClientSide) {
         return;
      }
      if (this.timer < 47) {
         this.timer++;
         this.setChanged();
      }

      if (this.timer == 47 && this.getBlockState().getValue(MandrakeRoot.SNUGGLING)) {
         BlockState pState = this.getBlockState();
         this.level.setBlock(this.getBlockPos(), (BlockState)pState.setValue(MandrakeRoot.SNUGGLING, Boolean.FALSE), 2);
      }
   }

   @Override
   protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
      super.saveAdditional(tag, registries);
      tag.putInt("BrogliSnuggleTimer", this.timer);
   }

   @Override
   protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
      super.loadAdditional(tag, registries);
      this.timer = tag.contains("BrogliSnuggleTimer") ? Math.clamp(tag.getInt("BrogliSnuggleTimer"), 0, 47) : 47;
   }
}
