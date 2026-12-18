package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.StinkyFlowerEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;

public class StinkyFlowerModel extends GeoModel<StinkyFlowerEntity> {
   public Identifier getModelResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "stinky_flower");
   }

   public Identifier getTextureResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "textures/block/stinky_flower.png");
   }

   public Identifier getAnimationResource(StinkyFlowerEntity animatable) {
      return Identifier.fromNamespaceAndPath("broglisplants", "stinky_flower");
   }
}
