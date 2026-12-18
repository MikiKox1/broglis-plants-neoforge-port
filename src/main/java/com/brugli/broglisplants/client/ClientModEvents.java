package com.brugli.broglisplants.client;

import com.brugli.broglisplants.BroglisPlants;
import com.brugli.broglisplants.block.entity.BroglisPlantsBlockEntities;
import com.brugli.broglisplants.block.entity.client.FlytrapRenderer;
import com.brugli.broglisplants.block.entity.client.MandrakeRootRenderer;
import com.brugli.broglisplants.block.entity.client.PitcherPlantRenderer;
import com.brugli.broglisplants.block.entity.client.StinkyFlowerRenderer;
import com.brugli.broglisplants.block.entity.client.SundewRenderer;
import com.brugli.broglisplants.entity.BroglisPlantsEntities;
import com.brugli.broglisplants.entity.client.MandrakeRenderer;
import com.brugli.broglisplants.entity.client.PrimedSeedBombRenderer;
import com.brugli.broglisplants.particle.BroglisPlantsParticles;
import com.brugli.broglisplants.particle.custom.StinkyFlowerParticle;
import com.brugli.broglisplants.particle.custom.StinkyFlowerPuffParticle;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(modid = BroglisPlants.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(BroglisPlantsEntities.MANDRAKE_ENTITY.get(), MandrakeRenderer::new);
        event.registerEntityRenderer(BroglisPlantsEntities.PRIMED_SEED_BOMB.get(), PrimedSeedBombRenderer::new);
        event.registerBlockEntityRenderer(BroglisPlantsBlockEntities.MANDRAKE_ROOT_ENTITY.get(), MandrakeRootRenderer::new);
        event.registerBlockEntityRenderer(BroglisPlantsBlockEntities.FLYTRAP_ENTITY.get(), FlytrapRenderer::new);
        event.registerBlockEntityRenderer(BroglisPlantsBlockEntities.PITCHER_PLANT_ENTITY.get(), PitcherPlantRenderer::new);
        event.registerBlockEntityRenderer(BroglisPlantsBlockEntities.SUNDEW_ENTITY.get(), SundewRenderer::new);
        event.registerBlockEntityRenderer(BroglisPlantsBlockEntities.STINKY_FLOWER_ENTITY.get(), StinkyFlowerRenderer::new);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(BroglisPlantsParticles.STINKY_FLOWER_PARTICLES.get(), StinkyFlowerParticle.Provider::new);
        event.registerSpriteSet(BroglisPlantsParticles.STINKY_FLOWER_PUFF_PARTICLES.get(), StinkyFlowerPuffParticle.Provider::new);
    }
}
