package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.StinkyFlowerEntity;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import com.geckolib.renderer.GeoBlockRenderer;

public class StinkyFlowerRenderer extends GeoBlockRenderer<StinkyFlowerEntity, BlockEntityRenderState> {
   public StinkyFlowerRenderer(Context context) {
      super(context, new StinkyFlowerModel());
   }
}
