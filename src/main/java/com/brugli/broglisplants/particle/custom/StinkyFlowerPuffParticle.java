package com.brugli.broglisplants.particle.custom;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class StinkyFlowerPuffParticle extends SingleQuadParticle {
   StinkyFlowerPuffParticle(ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, boolean pSignal, SpriteSet sprites) {
      super(pLevel, pX, pY, pZ, sprites.get(0, 1));
      this.scale(3.0F);
      this.setSize(0.25F, 0.25F);
      if (pSignal) {
         this.lifetime = this.random.nextInt(50) + 280;
      } else {
         this.lifetime = this.random.nextInt(50) + 80;
      }

      this.gravity = 7.0E-7F;
      this.xd = pXSpeed;
      this.yd = pYSpeed + this.random.nextFloat() / 500.0F;
      this.zd = pZSpeed;
      this.setSprite(sprites.get(this.random));
   }

   public void tick() {
      this.xo = this.x;
      this.yo = this.y;
      this.zo = this.z;
      if (this.age++ < this.lifetime && !(this.alpha <= 0.0F)) {
         this.xd = this.xd + this.random.nextFloat() / 5000.0F * (this.random.nextBoolean() ? 1 : -1);
         this.zd = this.zd + this.random.nextFloat() / 5000.0F * (this.random.nextBoolean() ? 1 : -1);
         this.yd = this.yd - this.gravity;
         this.move(this.xd, this.yd, this.zd);
         if (this.age >= this.lifetime - 60 && this.alpha > 0.01F) {
            this.alpha -= 0.015F;
         }
      } else {
         this.remove();
      }
   }

   @Override
   protected Layer getLayer() {
      return Layer.TRANSLUCENT;
   }

   @OnlyIn(Dist.CLIENT)
   public static class Provider implements ParticleProvider<SimpleParticleType> {
      private final SpriteSet sprites;

      public Provider(SpriteSet pSprites) {
         this.sprites = pSprites;
      }

      public StinkyFlowerPuffParticle createParticle(
         SimpleParticleType pType, ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, RandomSource random
      ) {
         StinkyFlowerPuffParticle stinkyFlowerPuffParticle = new StinkyFlowerPuffParticle(pLevel, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, false, this.sprites);
         stinkyFlowerPuffParticle.setAlpha(0.6F);
         return stinkyFlowerPuffParticle;
      }
   }
}
