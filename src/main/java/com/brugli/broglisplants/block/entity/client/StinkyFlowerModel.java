package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.StinkyFlowerEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class StinkyFlowerModel extends GeoModel<StinkyFlowerEntity> {
   public ResourceLocation getModelResource(StinkyFlowerEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "geo/stinky_flower.geo.json");
   }

   public ResourceLocation getTextureResource(StinkyFlowerEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "textures/block/stinky_flower.png");
   }

   public ResourceLocation getAnimationResource(StinkyFlowerEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "animations/stinky_flower.animation.json");
   }
}
