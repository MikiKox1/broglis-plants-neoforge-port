package com.brugli.broglisplants.block.entity.custom;

import com.brugli.broglisplants.block.custom.MandrakeRoot;
import com.brugli.broglisplants.block.entity.BroglisPlantsBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import com.geckolib.animatable.GeoBlockEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animatable.manager.AnimatableManager.ControllerRegistrar;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;

public class MandrakeRootEntity extends BlockEntity implements GeoBlockEntity {
   public int timer = 47;
   private static final RawAnimation SNUGGLE = RawAnimation.begin().thenPlay("snuggle");
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

   public MandrakeRootEntity(BlockPos pPos, BlockState pBlockState) {
      super((BlockEntityType)BroglisPlantsBlockEntities.MANDRAKE_ROOT_ENTITY.get(), pPos, pBlockState);
   }

   public void registerControllers(ControllerRegistrar controllerRegistrar) {
      controllerRegistrar.add(
         new AnimationController[]{
            new AnimationController<MandrakeRootEntity>("snuggle_controller", 0, state -> PlayState.CONTINUE)
               .triggerableAnim("snuggle", SNUGGLE)
               .setSoundKeyframeHandler(
                  state -> {
                     if (state.keyframeData().getSound().matches("sound")) {
                        this.getLevel()
                           .playLocalSound(
                              this.getBlockPos().getX(),
                              this.getBlockPos().getY(),
                              this.getBlockPos().getZ(),
                              SoundEvents.GRASS.hitSound().orElseThrow().value(),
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
      if (serverLevel.isClientSide()) {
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
   protected void saveAdditional(ValueOutput tag) {
      super.saveAdditional(tag);
      tag.putInt("BrogliSnuggleTimer", this.timer);
   }

   @Override
   protected void loadAdditional(ValueInput tag) {
      super.loadAdditional(tag);
      this.timer = Math.clamp(tag.getIntOr("BrogliSnuggleTimer", 47), 0, 47);
   }
}
