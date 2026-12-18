package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.SundewEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;

public class SundewModel extends GeoModel<SundewEntity> {
   public Identifier getModelResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "sundew");
   }

   public Identifier getTextureResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "textures/block/sundew.png");
   }

   public Identifier getAnimationResource(SundewEntity animatable) {
      return Identifier.fromNamespaceAndPath("broglisplants", "sundew");
   }
}
