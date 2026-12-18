package com.brugli.broglisplants.entity.client;

import com.brugli.broglisplants.entity.custom.MandrakeEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;

public class MandrakeModel extends GeoModel<MandrakeEntity> {
   private static final DataTicket<Boolean> CRYING = DataTicket.create("broglisplants_mandrake_crying", Boolean.class);

   @Override
   public void addAdditionalStateData(MandrakeEntity animatable, Object relatedObject, GeoRenderState renderState) {
      renderState.addGeckolibData(CRYING, animatable.getEntityData().get(MandrakeEntity.CRYING));
   }

   public Identifier getModelResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "mandrake");
   }

   public Identifier getTextureResource(GeoRenderState renderState) {
      return renderState.getOrDefaultGeckolibData(CRYING, false)
         ? Identifier.fromNamespaceAndPath("broglisplants", "textures/block/mandrake_root_sleeping.png")
         : Identifier.fromNamespaceAndPath("broglisplants", "textures/block/mandrake_root.png");
   }

   public Identifier getAnimationResource(MandrakeEntity animatable) {
      return Identifier.fromNamespaceAndPath("broglisplants", "mandrake");
   }
}
