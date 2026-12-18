package com.brugli.broglisplants.block.entity.custom;

import com.brugli.broglisplants.block.custom.Flytrap;
import com.brugli.broglisplants.block.entity.BroglisPlantsBlockEntities;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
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

public class FlytrapEntity extends BlockEntity implements GeoBlockEntity {
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

   public FlytrapEntity(BlockPos pPos, BlockState pBlockState) {
      super((BlockEntityType)BroglisPlantsBlockEntities.FLYTRAP_ENTITY.get(), pPos, pBlockState);
      SingletonGeoAnimatable.registerSyncedAnimatable(this);
   }

   public void registerControllers(ControllerRegistrar controllerRegistrar) {
      controllerRegistrar.add(
         new AnimationController[]{
            new AnimationController<FlytrapEntity>(this, "controller", 0, this::predicate)
               .setSoundKeyframeHandler(
                  state -> {
                     if (state.getKeyframeData().getSound().matches("snap")) {
                        this.getLevel()
                           .playLocalSound(
                              this.getBlockPos().getX(),
                              this.getBlockPos().getY(),
                              this.getBlockPos().getZ(),
                              SoundEvents.GENERIC_EAT,
                              SoundSource.BLOCKS,
                              0.8F,
                              0.5F + this.getLevel().getRandom().nextFloat(),
                              false
                           );
                     }
                  }
               )
         }
      );
   }

   private <T extends GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState) {
      if (this.getBlockState().getBlock() instanceof Flytrap && (Boolean)this.getBlockState().getValue(Flytrap.SNAPPING)) {
         tAnimationState.getController().setAnimation(RawAnimation.begin().then("snap", LoopType.LOOP));
         return PlayState.CONTINUE;
      } else {
         tAnimationState.getController().setAnimation(RawAnimation.begin().then("idle", LoopType.LOOP));
         return PlayState.CONTINUE;
      }
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public double getTick(Object blockEntity) {
      return RenderUtil.getCurrentTick();
   }

   public void tick(Level serverLevel, BlockPos pPos) {
      if (!this.getBlockState().getValue(Flytrap.SNAPPING)) {
         return;
      }
      AABB aabb = new AABB(pPos);
      List<Player> playerList = serverLevel.getEntitiesOfClass(Player.class, aabb);
      List<Monster> monsterList = serverLevel.getEntitiesOfClass(Monster.class, aabb);
      if (playerList.isEmpty() && monsterList.isEmpty()) {
         serverLevel.setBlock(pPos, this.getBlockState().setValue(Flytrap.SNAPPING, Boolean.FALSE), 2);
      }
   }
}
