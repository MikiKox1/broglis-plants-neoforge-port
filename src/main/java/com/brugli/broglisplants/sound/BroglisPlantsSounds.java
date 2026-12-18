package com.brugli.broglisplants.sound;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class BroglisPlantsSounds {
   public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, "broglisplants");
   public static final DeferredHolder<SoundEvent, SoundEvent> PITCHER_PLANT_BURPS = registerSoundEvents("pitcher_plant_burps");
   public static final DeferredHolder<SoundEvent, SoundEvent> MANDRAKE_CRY_1 = registerSoundEvents("mandrake_cry_1");
   public static final DeferredHolder<SoundEvent, SoundEvent> MANDRAKE_CRY_2 = registerSoundEvents("mandrake_cry_2");
   public static final DeferredHolder<SoundEvent, SoundEvent> MANDRAKE_CRY_3 = registerSoundEvents("mandrake_cry_3");
   public static final DeferredHolder<SoundEvent, SoundEvent> MANDRAKE_CRY_4 = registerSoundEvents("mandrake_cry_4");
   public static final DeferredHolder<SoundEvent, SoundEvent> MANDRAKE_CRY_5 = registerSoundEvents("mandrake_cry_5");

   private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvents(String name) {
      return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("broglisplants", name)));
   }

   public static void register(IEventBus eventBus) {
      SOUND_EVENTS.register(eventBus);
   }
}
