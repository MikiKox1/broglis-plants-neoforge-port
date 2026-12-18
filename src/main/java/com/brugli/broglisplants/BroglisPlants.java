package com.brugli.broglisplants;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.block.entity.BroglisPlantsBlockEntities;
import com.brugli.broglisplants.entity.BroglisPlantsEntities;
import com.brugli.broglisplants.entity.custom.MandrakeEntity;
import com.brugli.broglisplants.item.BroglisPlantsItems;
import com.brugli.broglisplants.particle.BroglisPlantsParticles;
import com.brugli.broglisplants.sound.BroglisPlantsSounds;
import com.brugli.broglisplants.worldgen.BroglisPlantsFeatures;
import com.brugli.broglisplants.worldgen.tree.BroglisPlantsFoliagePlacers;
import com.brugli.broglisplants.worldgen.tree.BroglisPlantsTrunkPlacers;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@Mod(BroglisPlants.MODID)
public final class BroglisPlants {
    public static final String MODID = "broglisplants";

    public BroglisPlants(IEventBus bus) {
        BroglisPlantsBlocks.register(bus);
        BroglisPlantsBlockEntities.register(bus);
        BroglisPlantsEntities.register(bus);
        BroglisPlantsItems.register(bus);
        BroglisPlantsParticles.register(bus);
        BroglisPlantsSounds.register(bus);
        BroglisPlantsFoliagePlacers.register(bus);
        BroglisPlantsTrunkPlacers.register(bus);
        BroglisPlantsFeatures.register(bus);
        bus.addListener(BroglisPlants::attributes);
        bus.addListener(BroglisPlants::creativeTabs);
    }

    private static void attributes(EntityAttributeCreationEvent event) {
        event.put(BroglisPlantsEntities.MANDRAKE_ENTITY.get(), MandrakeEntity.setAttributes());
    }

    private static void creativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(BroglisPlantsItems.FLYTRAP_ITEM.get());
            event.accept(BroglisPlantsItems.MANDRAKE_ROOT_ITEM.get());
            event.accept(BroglisPlantsItems.PITCHER_PLANT_ITEM.get());
            event.accept(BroglisPlantsItems.STINKY_FLOWER_ITEM.get());
            event.accept(BroglisPlantsItems.SUNDEW_ITEM.get());
            event.accept(BroglisPlantsItems.GIANT_LILY_ITEM.get());
            event.accept(BroglisPlantsItems.SEED_BOMB_ITEM.get());
            event.accept(BroglisPlantsItems.SANDBOX_SAPLING_ITEM.get());
            event.accept(BroglisPlantsItems.SANDBOX_LOG_ITEM.get());
            event.accept(BroglisPlantsItems.SANDBOX_WOOD_ITEM.get());
            event.accept(BroglisPlantsItems.SANDBOX_LEAVES_ITEM.get());
            event.accept(BroglisPlantsItems.TOTEM_ITEM.get());
        }
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(BroglisPlantsItems.SANDBOX_LOG_ITEM.get());
            event.accept(BroglisPlantsItems.SANDBOX_WOOD_ITEM.get());
            event.accept(BroglisPlantsItems.TOTEM_ITEM.get());
        }
    }

}
