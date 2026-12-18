package com.brugli.broglisplants.block.entity.client;

import com.brugli.broglisplants.block.entity.custom.PitcherPlantEntity;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.RenderPassInfo;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.phys.Vec3;

public class PitcherPlantRenderer extends GeoBlockRenderer<PitcherPlantEntity, BlockEntityRenderState> {
   private static final DataTicket<Vec3> BLOCK_OFFSET = DataTicket.create("broglisplants_pitcher_plant_offset", Vec3.class);

   public PitcherPlantRenderer(Context context) {
      super(context, new PitcherPlantModel());
   }

   @Override
   public void addRenderData(PitcherPlantEntity animatable, Void relatedObject, BlockEntityRenderState renderState, float partialTick) {
      super.addRenderData(animatable, relatedObject, renderState, partialTick);
      renderState.addGeckolibData(BLOCK_OFFSET, animatable.getBlockState().getOffset(animatable.getBlockPos()));
   }

   @Override
   public void preRenderPass(RenderPassInfo<BlockEntityRenderState> renderPassInfo, SubmitNodeCollector renderTasks) {
      Vec3 offset = renderPassInfo.getOrDefaultGeckolibData(BLOCK_OFFSET, Vec3.ZERO);
      renderPassInfo.poseStack().translate(offset.x, offset.y, offset.z);
      super.preRenderPass(renderPassInfo, renderTasks);
   }
}
