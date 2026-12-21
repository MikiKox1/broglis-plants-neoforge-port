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
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = BroglisPlants.MODID, value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {}

    @SubscribeEvent
    public static void registerRenderers(RegisterEvent event) {
        if (event.getRegistryKey().equals(ClientRegistries.ENTITY_RENDERER)) {
            registerEntityRenderer(event, BroglisPlantsEntities.MANDRAKE_ENTITY.get(), MandrakeRenderer::new);
            registerEntityRenderer(event, BroglisPlantsEntities.PRIMED_SEED_BOMB.get(), PrimedSeedBombRenderer::new);
        } else if (event.getRegistryKey().equals(ClientRegistries.BLOCK_ENTITY_RENDERER)) {
            registerBlockEntityRenderer(event, BroglisPlantsBlockEntities.MANDRAKE_ROOT_ENTITY.get(), MandrakeRootRenderer::new);
            registerBlockEntityRenderer(event, BroglisPlantsBlockEntities.FLYTRAP_ENTITY.get(), FlytrapRenderer::new);
            registerBlockEntityRenderer(event, BroglisPlantsBlockEntities.PITCHER_PLANT_ENTITY.get(), PitcherPlantRenderer::new);
            registerBlockEntityRenderer(event, BroglisPlantsBlockEntities.SUNDEW_ENTITY.get(), SundewRenderer::new);
            registerBlockEntityRenderer(event, BroglisPlantsBlockEntities.STINKY_FLOWER_ENTITY.get(), StinkyFlowerRenderer::new);
        }
    }

    @SubscribeEvent
    public static void registerParticles(RegisterEvent event) {
        if (!event.getRegistryKey().equals(ClientRegistries.PARTICLE_PROVIDER)) return;
        registerSpriteSet(event, BroglisPlantsParticles.STINKY_FLOWER_PARTICLES.get(), StinkyFlowerParticle.Provider::new);
        registerSpriteSet(event, BroglisPlantsParticles.STINKY_FLOWER_PUFF_PARTICLES.get(), StinkyFlowerPuffParticle.Provider::new);
    }

    private static <T extends Entity> void registerEntityRenderer(RegisterEvent event, EntityType<? extends T> type, EntityRendererProvider<T> provider) {
        event.register(ClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type), () -> provider);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(
            RegisterEvent event, BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> provider) {
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type), () -> provider);
    }

    private static <T extends ParticleOptions> void registerSpriteSet(RegisterEvent event, ParticleType<T> type,
            ParticleResources.SpriteParticleRegistration<T> provider) {
        event.register(ClientRegistries.PARTICLE_PROVIDER, BuiltInRegistries.PARTICLE_TYPE.getKey(type),
                () -> ParticleResources.instantiateSpriteParticleRegistration(type, provider));
    }
}
