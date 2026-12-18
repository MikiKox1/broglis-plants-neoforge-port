package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.custom.PitcherPlant;
import com.brugli.broglisplants.block.entity.custom.PitcherPlantEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PitcherPlantModel extends GeoModel<PitcherPlantEntity> {
   public ResourceLocation getModelResource(PitcherPlantEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "geo/pitcher_plant.geo.json");
   }

   public ResourceLocation getTextureResource(PitcherPlantEntity animatable) {
      return animatable.getBlockState().getValue(PitcherPlant.HUNGRY)
         ? ResourceLocation.fromNamespaceAndPath("broglisplants", "textures/block/pitcher_plant.png")
         : ResourceLocation.fromNamespaceAndPath("broglisplants", "textures/block/pitcher_plant_empty.png");
   }

   public ResourceLocation getAnimationResource(PitcherPlantEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "animations/pitcher_plant.animation.json");
   }
}
