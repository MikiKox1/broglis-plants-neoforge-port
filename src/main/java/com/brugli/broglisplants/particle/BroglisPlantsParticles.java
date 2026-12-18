package com.brugli.broglisplants.particle;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class BroglisPlantsParticles {
   public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, "broglisplants");
   public static final DeferredHolder<ParticleType<?>, SimpleParticleType> STINKY_FLOWER_PARTICLES = PARTICLE_TYPES.register(
      "stinky_flower_particles", () -> new SimpleParticleType(true)
   );
   public static final DeferredHolder<ParticleType<?>, SimpleParticleType> STINKY_FLOWER_PUFF_PARTICLES = PARTICLE_TYPES.register(
      "stinky_flower_puff_particles", () -> new SimpleParticleType(true)
   );

   public static void register(IEventBus eventBus) {
      PARTICLE_TYPES.register(eventBus);
   }
}
