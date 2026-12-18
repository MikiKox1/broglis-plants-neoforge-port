package com.brugli.broglisplants.block.entity.custom;

import com.brugli.broglisplants.block.custom.PitcherPlant;
import com.brugli.broglisplants.block.entity.BroglisPlantsBlockEntities;
import com.brugli.broglisplants.sound.BroglisPlantsSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.animation.Animation.LoopType;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;
import software.bernie.geckolib.util.RenderUtil;

public class PitcherPlantEntity extends BlockEntity implements GeoBlockEntity {
   public int timer = 57;
   private int feedingCooldown = 10;
   private static final RawAnimation EAT = RawAnimation.begin().thenPlay("eat");
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

   public PitcherPlantEntity(BlockPos pPos, BlockState pBlockState) {
      super((BlockEntityType)BroglisPlantsBlockEntities.PITCHER_PLANT_ENTITY.get(), pPos, pBlockState);
      SingletonGeoAnimatable.registerSyncedAnimatable(this);
   }

   public void registerControllers(ControllerRegistrar controllerRegistrar) {
      controllerRegistrar.add(new AnimationController[]{new AnimationController<PitcherPlantEntity>(this, "idle", 10, this::predicate)});
      controllerRegistrar.add(
         new AnimationController[]{
            new AnimationController<PitcherPlantEntity>(this, "eat_controller", 0, state -> PlayState.CONTINUE)
               .triggerableAnim("spit_bone", EAT)
               .setSoundKeyframeHandler(
                  state -> {
                     if (state.getKeyframeData().getSound().matches("pitcher_plant_burps")) {
                        this.getLevel()
                           .playLocalSound(
                              this.getBlockPos().getX(),
                              this.getBlockPos().getY(),
                              this.getBlockPos().getZ(),
                              (SoundEvent)BroglisPlantsSounds.PITCHER_PLANT_BURPS.get(),
                              SoundSource.BLOCKS,
                              0.8F,
                              1.0F,
                              false
                           );
                     }
                  }
               )
               .setCustomInstructionKeyframeHandler(state -> {})
         }
      );
   }

   private <T extends GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState) {
      tAnimationState.getController().setAnimation(RawAnimation.begin().then("idle", LoopType.LOOP));
      return PlayState.CONTINUE;
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public double getTick(Object blockEntity) {
      return RenderUtil.getCurrentTick();
   }

   public boolean canAcceptFood() {
      return this.timer >= 57;
   }

   public boolean spitBone() {
      if (this.level instanceof ServerLevel && this.canAcceptFood()) {
         this.triggerAnim("eat_controller", "spit_bone");
         this.timer = 0;
         this.setChanged();
         return true;
      }
      return false;
   }

   public void advanceFeedingCooldown(BlockState state) {
      if (this.level instanceof ServerLevel && !state.getValue(PitcherPlant.HUNGRY)) {
         if (this.feedingCooldown > 0) {
            this.feedingCooldown--;
         } else {
            this.level.setBlock(this.getBlockPos(), state.setValue(PitcherPlant.HUNGRY, true), 2);
            this.feedingCooldown = 10;
         }
         this.setChanged();
      }
   }

   @Override
   protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
      super.saveAdditional(tag, registries);
      tag.putInt("BrogliDigestTimer", this.timer);
      tag.putInt("BrogliFeedingCooldown", this.feedingCooldown);
   }

   @Override
   protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
      super.loadAdditional(tag, registries);
      this.timer = tag.contains("BrogliDigestTimer") ? Math.clamp(tag.getInt("BrogliDigestTimer"), 0, 57) : 57;
      this.feedingCooldown = tag.contains("BrogliFeedingCooldown") ? Math.clamp(tag.getInt("BrogliFeedingCooldown"), 0, 10) : 10;
   }

   public void tick(Level serverLevel, BlockPos pPos) {
      if (serverLevel.isClientSide) {
         return;
      }
      if (this.timer < 57) {
         this.timer++;
         this.setChanged();
      }

      if (this.timer == 56) {
         Direction direction = Direction.UP;
         double d0 = pPos.getX() + 0.35 + 0.7 * direction.getStepX();
         double d1 = (pPos.getY() + 0.35) * direction.getStepY();
         double d2 = pPos.getZ() + 0.35 + 0.7 * direction.getStepZ();
         ItemEntity item = new ItemEntity(serverLevel, d0, d1, d2, new ItemStack(Items.BONE));
         serverLevel.addFreshEntity(item);
      }
   }
}
