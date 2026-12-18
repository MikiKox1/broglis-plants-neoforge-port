package com.brugli.broglisplants.entity.custom;

import com.brugli.broglisplants.item.BroglisPlantsItems;
import com.brugli.broglisplants.sound.BroglisPlantsSounds;
import java.util.List;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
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

public class MandrakeEntity extends PathfinderMob implements GeoEntity {
   public int cooldown = 0;
   public static final EntityDataAccessor<Boolean> CRYING = SynchedEntityData.defineId(MandrakeEntity.class, EntityDataSerializers.BOOLEAN);
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

   public MandrakeEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
      super(entityType, level);
      SingletonGeoAnimatable.registerSyncedAnimatable(this);
   }

   public static AttributeSupplier setAttributes() {
      return Animal.createMobAttributes().add(Attributes.MAX_HEALTH, 2.0).add(Attributes.MOVEMENT_SPEED, 0.25).build();
   }

   protected void registerGoals() {
      this.goalSelector.addGoal(1, new FloatGoal(this));
      this.goalSelector.addGoal(2, new AvoidEntityGoal(this, Player.class, 6.0F, 0.75, 1.28));
      this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0));
      this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
   }

   public boolean removeWhenFarAway(double pDistanceToClosestPlayer) {
      return false;
   }

   @Override
   protected EntityDimensions getDefaultDimensions(Pose pPose) {
      return super.getDefaultDimensions(pPose).withEyeHeight(0.4F);
   }

   public boolean isAlwaysTicking() {
      return Boolean.TRUE;
   }

   public void aiStep() {
      super.aiStep();
      if (this.level().isClientSide) {
         return;
      }
      AABB aabb = new AABB(this.blockPosition()).inflate(3.0).expandTowards(0.0, 0.0, 0.0);
      List<Player> playerList = this.level().getEntitiesOfClass(Player.class, aabb);
      List<Monster> monsterList = this.level().getEntitiesOfClass(Monster.class, aabb);
      if (!playerList.isEmpty() || !monsterList.isEmpty()) {
         this.entityData.set(CRYING, Boolean.TRUE);

         for (Player player : playerList) {
            player.addEffect(new MobEffectInstance(new MobEffectInstance(MobEffects.CONFUSION, 101, 0, true, true)));
            player.addEffect(new MobEffectInstance(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 101, 1, true, true)));
         }

         this.cooldown = 0;
      } else if (this.cooldown < 60 && (Boolean)this.entityData.get(CRYING)) {
         this.cooldown++;
      }

      if (this.cooldown > 59) {
         this.entityData.set(CRYING, Boolean.FALSE);
      }
   }

   @Override
   protected void defineSynchedData(SynchedEntityData.Builder builder) {
      super.defineSynchedData(builder);
      builder.define(CRYING, false);
   }

   public void addAdditionalSaveData(CompoundTag pCompound) {
      super.addAdditionalSaveData(pCompound);
      if ((Boolean)this.entityData.get(CRYING)) {
         pCompound.putBoolean("crying", true);
      }
   }

   public void readAdditionalSaveData(CompoundTag pCompound) {
      super.readAdditionalSaveData(pCompound);
      this.entityData.set(CRYING, pCompound.getBoolean("crying"));
   }

   @Nullable
   public ItemStack getPickResult() {
      return ((Item)BroglisPlantsItems.MANDRAKE_ROOT_ITEM.get()).getDefaultInstance();
   }

   public void registerControllers(ControllerRegistrar controllerRegistrar) {
      controllerRegistrar.add(new AnimationController[]{new AnimationController<MandrakeEntity>(this, "move_and_idle", 0, this::movePredicate)});
      controllerRegistrar.add(
         new AnimationController[]{
            new AnimationController<MandrakeEntity>(this, "cry", 0, this::predicate)
               .setParticleKeyframeHandler(
                  state -> {
                     if (state.getKeyframeData().getEffect().matches("tears")) {
                        this.level()
                           .addParticle(
                              new BlockParticleOption(ParticleTypes.BLOCK, Blocks.WATER.defaultBlockState()),
                              this.getX(),
                              this.getY() + 0.4,
                              this.getZ(),
                              0.0,
                              0.0,
                              0.0
                           );
                     }
                  }
               )
               .setSoundKeyframeHandler(
                  state -> {
                     MandrakeEntity mandrakeEntity = (MandrakeEntity)state.getAnimatable();
                     if (this.level().getRandom().nextFloat() < 0.2) {
                        mandrakeEntity.level()
                           .playLocalSound(
                              mandrakeEntity.getX(),
                              mandrakeEntity.getY(),
                              mandrakeEntity.getZ(),
                              (SoundEvent)BroglisPlantsSounds.MANDRAKE_CRY_1.get(),
                              mandrakeEntity.getSoundSource(),
                              0.1F,
                              1.0F,
                              false
                           );
                     } else if (this.level().getRandom().nextFloat() < 0.4) {
                        mandrakeEntity.level()
                           .playLocalSound(
                              mandrakeEntity.getX(),
                              mandrakeEntity.getY(),
                              mandrakeEntity.getZ(),
                              (SoundEvent)BroglisPlantsSounds.MANDRAKE_CRY_2.get(),
                              mandrakeEntity.getSoundSource(),
                              0.1F,
                              1.0F,
                              false
                           );
                     } else if (this.level().getRandom().nextFloat() < 0.6) {
                        mandrakeEntity.level()
                           .playLocalSound(
                              mandrakeEntity.getX(),
                              mandrakeEntity.getY(),
                              mandrakeEntity.getZ(),
                              (SoundEvent)BroglisPlantsSounds.MANDRAKE_CRY_3.get(),
                              mandrakeEntity.getSoundSource(),
                              0.1F,
                              1.0F,
                              false
                           );
                     } else if (this.level().getRandom().nextFloat() < 0.8) {
                        mandrakeEntity.level()
                           .playLocalSound(
                              mandrakeEntity.getX(),
                              mandrakeEntity.getY(),
                              mandrakeEntity.getZ(),
                              (SoundEvent)BroglisPlantsSounds.MANDRAKE_CRY_4.get(),
                              mandrakeEntity.getSoundSource(),
                              0.1F,
                              1.0F,
                              false
                           );
                     } else if (this.level().getRandom().nextFloat() < 1.0) {
                        mandrakeEntity.level()
                           .playLocalSound(
                              mandrakeEntity.getX(),
                              mandrakeEntity.getY(),
                              mandrakeEntity.getZ(),
                              (SoundEvent)BroglisPlantsSounds.MANDRAKE_CRY_5.get(),
                              mandrakeEntity.getSoundSource(),
                              0.1F,
                              1.0F,
                              false
                           );
                     }
                  }
               )
         }
      );
   }

   private <T extends GeoAnimatable> PlayState movePredicate(AnimationState<T> tAnimationState) {
      if (tAnimationState.isMoving()) {
         tAnimationState.getController().setAnimation(RawAnimation.begin().then("walking", LoopType.LOOP));
         return PlayState.CONTINUE;
      } else {
         tAnimationState.getController().setAnimation(RawAnimation.begin().then("idle", LoopType.LOOP));
         return PlayState.CONTINUE;
      }
   }

   private <T extends GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState) {
      if ((Boolean)this.getEntityData().get(CRYING)) {
         tAnimationState.getController().setAnimation(RawAnimation.begin().then("crying", LoopType.LOOP));
         return PlayState.CONTINUE;
      } else {
         tAnimationState.getController().setAnimation(RawAnimation.begin().then("idle", LoopType.LOOP));
         return PlayState.CONTINUE;
      }
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }
}
