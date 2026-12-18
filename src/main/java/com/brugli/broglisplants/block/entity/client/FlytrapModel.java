package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.FlytrapEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FlytrapModel extends GeoModel<FlytrapEntity> {
   public ResourceLocation getModelResource(FlytrapEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "geo/flytrap.geo.json");
   }

   public ResourceLocation getTextureResource(FlytrapEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "textures/block/flytrap.png");
   }

   public ResourceLocation getAnimationResource(FlytrapEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "animations/flytrap.animation.json");
   }
}
