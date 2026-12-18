package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.FlytrapEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;

public class FlytrapModel extends GeoModel<FlytrapEntity> {
   public Identifier getModelResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "flytrap");
   }

   public Identifier getTextureResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "textures/block/flytrap.png");
   }

   public Identifier getAnimationResource(FlytrapEntity animatable) {
      return Identifier.fromNamespaceAndPath("broglisplants", "flytrap");
   }
}
