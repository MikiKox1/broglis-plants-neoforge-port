package com.brugli.broglisplants.entity.client;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.block.custom.SeedBomb;
import com.brugli.broglisplants.entity.custom.PrimedSeedBomb;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;

public class PrimedSeedBombRenderer extends EntityRenderer<PrimedSeedBomb, PrimedSeedBombRenderer.SeedBombRenderState> {
   private static final BlockDisplayContext BLOCK_DISPLAY_CONTEXT = BlockDisplayContext.create();
   private final BlockModelResolver blockModelResolver;

   public PrimedSeedBombRenderer(Context pContext) {
      super(pContext);
      this.shadowRadius = 0.5F;
      this.blockModelResolver = pContext.getBlockModelResolver();
   }

   @Override
   public SeedBombRenderState createRenderState() {
      return new SeedBombRenderState();
   }

   @Override
   public void extractRenderState(PrimedSeedBomb entity, SeedBombRenderState state, float partialTick) {
      super.extractRenderState(entity, state, partialTick);
      int fuse = entity.getFuse();
      state.fuseRemainingInTicks = fuse - partialTick + 1.0F;
      state.whiteOverlay = fuse / 5 % 2 == 0;
      this.blockModelResolver.update(state.blockState, BroglisPlantsBlocks.SEED_BOMB.get().defaultBlockState().setValue(SeedBomb.AGE, 3), BLOCK_DISPLAY_CONTEXT);
   }

   @Override
   public void submit(SeedBombRenderState state, PoseStack pPoseStack, SubmitNodeCollector renderTasks, CameraRenderState camera) {
      pPoseStack.pushPose();
      pPoseStack.translate(0.0F, 0.5F, 0.0F);
      if (state.fuseRemainingInTicks < 10.0F) {
         float f = 1.0F - state.fuseRemainingInTicks / 10.0F;
         f = Mth.clamp(f, 0.0F, 1.0F);
         f *= f;
         f *= f;
         float f1 = 1.0F + f * 0.3F;
         pPoseStack.scale(f1, f1, f1);
      }

      pPoseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
      pPoseStack.translate(-0.5F, -0.5F, 0.5F);
      pPoseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
      if (!state.blockState.isEmpty()) {
         renderWhiteSolidBlock(state.blockState, pPoseStack, renderTasks, state.lightCoords, state.whiteOverlay, state.outlineColor);
      }
      pPoseStack.popPose();
      super.submit(state, pPoseStack, renderTasks, camera);
   }

   public static void renderWhiteSolidBlock(
      BlockModelRenderState blockModel, PoseStack pPoseStack, SubmitNodeCollector renderTasks, int pPackedLight, boolean pWhiteOverlay, int outlineColor
   ) {
      int i;
      if (pWhiteOverlay) {
         i = OverlayTexture.pack(OverlayTexture.u(0.1F), 10);
      } else {
         i = OverlayTexture.NO_OVERLAY;
      }

      blockModel.submit(pPoseStack, renderTasks, pPackedLight, i, outlineColor);
   }

   public static class SeedBombRenderState extends EntityRenderState {
      public float fuseRemainingInTicks;
      public boolean whiteOverlay;
      public final BlockModelRenderState blockState = new BlockModelRenderState();
   }
}
