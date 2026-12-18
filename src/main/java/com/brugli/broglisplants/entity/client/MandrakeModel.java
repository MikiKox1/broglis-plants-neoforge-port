package com.brugli.broglisplants.entity.client;

import com.brugli.broglisplants.entity.custom.MandrakeEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MandrakeModel extends GeoModel<MandrakeEntity> {
   public ResourceLocation getModelResource(MandrakeEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "geo/mandrake.geo.json");
   }

   public ResourceLocation getTextureResource(MandrakeEntity animatable) {
      return animatable.getEntityData().get(MandrakeEntity.CRYING)
         ? ResourceLocation.fromNamespaceAndPath("broglisplants", "textures/block/mandrake_root_sleeping.png")
         : ResourceLocation.fromNamespaceAndPath("broglisplants", "textures/block/mandrake_root.png");
   }

   public ResourceLocation getAnimationResource(MandrakeEntity animatable) {
      return ResourceLocation.fromNamespaceAndPath("broglisplants", "animations/mandrake.animation.json");
   }
}
