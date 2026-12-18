package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.custom.PitcherPlant;
import com.brugli.broglisplants.block.entity.custom.PitcherPlantEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;

public class PitcherPlantModel extends GeoModel<PitcherPlantEntity> {
   private static final DataTicket<Boolean> HUNGRY = DataTicket.create("broglisplants_pitcher_hungry", Boolean.class);

   @Override
   public void addAdditionalStateData(PitcherPlantEntity animatable, Object relatedObject, GeoRenderState renderState) {
      renderState.addGeckolibData(HUNGRY, animatable.getBlockState().getValue(PitcherPlant.HUNGRY));
   }

   public Identifier getModelResource(GeoRenderState renderState) {
      return Identifier.fromNamespaceAndPath("broglisplants", "pitcher_plant");
   }

   public Identifier getTextureResource(GeoRenderState renderState) {
      return renderState.getOrDefaultGeckolibData(HUNGRY, false)
         ? Identifier.fromNamespaceAndPath("broglisplants", "textures/block/pitcher_plant.png")
         : Identifier.fromNamespaceAndPath("broglisplants", "textures/block/pitcher_plant_empty.png");
   }

   public Identifier getAnimationResource(PitcherPlantEntity animatable) {
      return Identifier.fromNamespaceAndPath("broglisplants", "pitcher_plant");
   }
}
