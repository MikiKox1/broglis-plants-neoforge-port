package com.brugli.broglisplants.entity;

import com.brugli.broglisplants.entity.custom.MandrakeEntity;
import com.brugli.broglisplants.entity.custom.PrimedSeedBomb;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType.Builder;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class BroglisPlantsEntities {
   public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, "broglisplants");
   public static final DeferredHolder<EntityType<?>, EntityType<MandrakeEntity>> MANDRAKE_ENTITY = ENTITY_TYPES.register(
      "mandrake_entity",
      () -> Builder.of(MandrakeEntity::new, MobCategory.CREATURE)
         .sized(0.6F, 0.6F)
         .build(ResourceLocation.fromNamespaceAndPath("broglisplants", "mandrake_entity").toString())
   );
   public static final DeferredHolder<EntityType<?>, EntityType<PrimedSeedBomb>> PRIMED_SEED_BOMB = ENTITY_TYPES.register(
      "primed_seed_bomb",
      () -> Builder.<PrimedSeedBomb>of(PrimedSeedBomb::new, MobCategory.MISC)
         .sized(0.5F, 0.3F)
         .build(ResourceLocation.fromNamespaceAndPath("broglisplants", "primed_seed_bomb").toString())
   );

   public static void register(IEventBus eventBus) {
      ENTITY_TYPES.register(eventBus);
   }
}
