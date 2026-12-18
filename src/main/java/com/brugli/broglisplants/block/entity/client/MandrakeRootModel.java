package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.MandrakeRootEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;

public class MandrakeRootModel extends GeoModel<MandrakeRootEntity> {
   public Identifier getModelResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "mandrake_root");
   }

   public Identifier getTextureResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "textures/block/mandrake_root_sleeping.png");
   }

   public Identifier getAnimationResource(MandrakeRootEntity animatable) {
      return Identifier.fromNamespaceAndPath("broglisplants", "mandrake_root");
   }
}
