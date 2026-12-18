package com.brugli.broglisplants.particle.custom;

import org.jspecify.annotations.Nullable;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class StinkyFlowerParticle extends SingleQuadParticle {
   protected StinkyFlowerParticle(ClientLevel pLevel, double pX, double pY, double pZ, SpriteSet spriteSet, double pXSpeed, double pYSpeed, double pZSpeed) {
      super(pLevel, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, spriteSet.get(0, 1));
      this.friction = 0.96F;
      this.scale(1.0F);
      this.hasPhysics = false;
      this.lifetime = 30;
      this.setSpriteFromAge(spriteSet);
      this.rCol = 1.0F;
      this.gCol = 1.0F;
      this.bCol = 1.0F;
   }

   @Override
   protected Layer getLayer() {
      return Layer.TRANSLUCENT;
   }

   public static class Provider implements ParticleProvider<SimpleParticleType> {
      private final SpriteSet spriteSet;

      public Provider(SpriteSet spriteSet) {
         this.spriteSet = spriteSet;
      }

      @Nullable
      public StinkyFlowerParticle createParticle(
         SimpleParticleType pType, ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, RandomSource random
      ) {
         StinkyFlowerParticle stinkyFlowerParticles = new StinkyFlowerParticle(pLevel, pX, pY, pZ, this.spriteSet, pXSpeed, pYSpeed, pZSpeed);
         stinkyFlowerParticles.setAlpha(1.0F);
         stinkyFlowerParticles.setParticleSpeed(pXSpeed, pYSpeed, pZSpeed);
         stinkyFlowerParticles.setLifetime(pLevel.getRandom().nextInt(34) + 6);
         return stinkyFlowerParticles;
      }
   }
}
