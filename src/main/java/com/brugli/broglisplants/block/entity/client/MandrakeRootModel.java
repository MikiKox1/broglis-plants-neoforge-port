package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.MandrakeRootEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MandrakeRootModel extends GeoModel<MandrakeRootEntity> {
   public ResourceLocation getModelResource(MandrakeRootEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "geo/mandrake_root.geo.json");
   }

   public ResourceLocation getTextureResource(MandrakeRootEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "textures/block/mandrake_root_sleeping.png");
   }

   public ResourceLocation getAnimationResource(MandrakeRootEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "animations/mandrake_root.animation.json");
   }
}
