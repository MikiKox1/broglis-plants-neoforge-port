package com.brugli.broglisplants.entity.client;

import com.brugli.broglisplants.entity.custom.MandrakeEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class MandrakeRenderer extends GeoEntityRenderer<MandrakeEntity> {
   public MandrakeRenderer(Context renderManager) {
      super(renderManager, new MandrakeModel());
   }
}
