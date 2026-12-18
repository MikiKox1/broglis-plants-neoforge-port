package com.brugli.broglisplants.block.entity.custom;

import com.brugli.broglisplants.block.entity.BroglisPlantsBlockEntities;
import com.brugli.broglisplants.particle.BroglisPlantsParticles;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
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

public class StinkyFlowerEntity extends BlockEntity implements GeoBlockEntity {
   private static final RawAnimation PUFF = RawAnimation.begin().thenPlay("puff");
   // The authored puff is 1.25 seconds (25 ticks); allow a full clip plus one tick.
   private static final int PUFF_INTERVAL_TICKS = 26;
   private long nextPuffTick = Long.MIN_VALUE;
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

   public StinkyFlowerEntity(BlockPos pPos, BlockState pBlockState) {
      super((BlockEntityType)BroglisPlantsBlockEntities.STINKY_FLOWER_ENTITY.get(), pPos, pBlockState);
      SingletonGeoAnimatable.registerSyncedAnimatable(this);
   }

   public void registerControllers(ControllerRegistrar controllerRegistrar) {
      controllerRegistrar.add(new AnimationController[]{new AnimationController<StinkyFlowerEntity>(this, "idle", 40, this::predicate)});
      controllerRegistrar.add(
         new AnimationController[]{
            new AnimationController<StinkyFlowerEntity>(this, "puff_controller", 0, state -> PlayState.CONTINUE)
               .triggerableAnim("puff", PUFF)
               .setParticleKeyframeHandler(
                  state -> {
                     if (state.getKeyframeData().getEffect().matches("puff")) {
                        BlockPos pPos = this.getBlockPos();
                        RandomSource randomsource = this.getLevel().getRandom();
                        this.getLevel()
                           .addAlwaysVisibleParticle(
                              (ParticleOptions)BroglisPlantsParticles.STINKY_FLOWER_PUFF_PARTICLES.get(),
                              true,
                              pPos.getX() + 0.5 + randomsource.nextDouble() / 3.0 * (randomsource.nextBoolean() ? 0.2 : -0.2),
                              pPos.getY() + 0.5,
                              pPos.getZ() + 0.5 + randomsource.nextDouble() / 3.0 * (randomsource.nextBoolean() ? 0.2 : -0.2),
                              0.0,
                              0.03,
                              0.0
                           );
                     }
                  }
               )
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

   public void puff() {
      if (this.level instanceof ServerLevel serverLevel) {
         this.puff(serverLevel.getGameTime());
      }
   }

   void puff(long gameTime) {
      if (gameTime < this.nextPuffTick) {
         return;
      }
      this.nextPuffTick = gameTime + PUFF_INTERVAL_TICKS;
      this.triggerAnim("puff_controller", "puff");
   }

   public void tick(Level serverLevel, BlockPos pPos) {
      AABB aabb = new AABB(pPos).inflate(2.0).expandTowards(0.0, 0.0, 0.0);
      List<Player> list = serverLevel.getEntitiesOfClass(Player.class, aabb);
      if (!list.isEmpty()) {
         this.puff();
      }

      for (Player player : list) {
         player.addEffect(new MobEffectInstance(new MobEffectInstance(MobEffects.CONFUSION, 201, 1, true, true)));
      }
   }
}
