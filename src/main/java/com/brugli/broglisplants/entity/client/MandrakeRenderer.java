package com.brugli.broglisplants.entity.client;

import com.brugli.broglisplants.entity.custom.MandrakeEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import com.geckolib.renderer.GeoEntityRenderer;

public class MandrakeRenderer extends GeoEntityRenderer<MandrakeEntity, EntityRenderState> {
   public MandrakeRenderer(Context renderManager) {
      super(renderManager, new MandrakeModel());
   }
}
