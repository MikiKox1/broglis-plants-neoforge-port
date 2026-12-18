package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.SundewEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SundewModel extends GeoModel<SundewEntity> {
   public ResourceLocation getModelResource(SundewEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "geo/sundew.geo.json");
   }

   public ResourceLocation getTextureResource(SundewEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "textures/block/sundew.png");
   }

   public ResourceLocation getAnimationResource(SundewEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "animations/sundew.animation.json");
   }
}
