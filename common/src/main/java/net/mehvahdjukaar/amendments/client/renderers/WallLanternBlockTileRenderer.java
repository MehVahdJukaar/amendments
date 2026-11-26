package net.mehvahdjukaar.amendments.client.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.mehvahdjukaar.amendments.client.WallLanternModelsManager;
import net.mehvahdjukaar.amendments.common.LanternRegistry;
import net.mehvahdjukaar.amendments.common.block.WallLanternBlock;
import net.mehvahdjukaar.amendments.common.tile.WallLanternBlockTile;
import net.mehvahdjukaar.amendments.integration.CompatHandler;
import net.mehvahdjukaar.amendments.integration.ShimmerCompat;
import net.mehvahdjukaar.moonlight.api.client.util.RenderUtil;
import net.mehvahdjukaar.moonlight.api.client.util.RotHlpr;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;


public class WallLanternBlockTileRenderer implements BlockEntityRenderer<WallLanternBlockTile> {
    protected final BlockRenderDispatcher blockRenderer;

    public WallLanternBlockTileRenderer(BlockEntityRendererProvider.Context context) {
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    @Override
    public boolean shouldRender(WallLanternBlockTile blockEntity, Vec3 cameraPos) {
        return blockEntity.shouldRenderFancy(cameraPos);
    }

    public void renderLantern(WallLanternBlockTile tile, BlockState lanternState, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn,
                              int combinedLightIn, int combinedOverlayIn, boolean ceiling) {
        poseStack.pushPose();

        Direction facing = tile.getBlockState().getValue(WallLanternBlock.FACING);

        poseStack.translate(0.5, 0.875, 0.5);
        poseStack.mulPose(RotHlpr.rot(facing));
        float angle = tile.amendments$getAnimation().getAngle(partialTicks);
        poseStack.mulPose(Axis.ZP.rotationDegrees(angle));
        poseStack.translate(-0.5, -0.75 - tile.getAttachmentOffset(), -0.375);

        LanternRegistry.LanternType type = tile.getOwnBlock().type;

        if (CompatHandler.SHIMMER) {
            ShimmerCompat.renderWithBloom(poseStack, (p, b) ->
                    renderModel(type, lanternState, facing, p, b, combinedLightIn, combinedOverlayIn));
        } else {
            renderModel(type, lanternState, facing, poseStack, bufferIn, combinedLightIn, combinedOverlayIn);
        }

        poseStack.popPose();
    }

    private void renderModel(LanternRegistry.LanternType type, BlockState lanternState, Direction facing,
                             PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
        if (lanternState.hasProperty(HorizontalDirectionalBlock.FACING)) {
            lanternState = lanternState.setValue(HorizontalDirectionalBlock.FACING, facing);
        }

        poseStack.pushPose();
        poseStack.translate(0.5, 0.5, 0.5);
        poseStack.mulPose(new Quaternionf(RotHlpr.rot(facing)).conjugate());
        poseStack.translate(-0.5, -0.5, -0.5);

        BakedModel model = WallLanternModelsManager.getLanternModel(blockRenderer.getBlockModelShaper(), type, lanternState);
        //shades off the pose normals instead of the baked per face shade
        RenderUtil.renderBlockDetached(model, lanternState, poseStack, buffer, light, overlay);
        poseStack.popPose();
    }

    @Override
    public void render(WallLanternBlockTile tile, float partialTicks, PoseStack matrixStackIn,
                       MultiBufferSource bufferIn, int combinedLightIn,
                       int combinedOverlayIn) {
        this.renderLantern(tile, tile.getLanternState(), partialTicks, matrixStackIn, bufferIn, combinedLightIn, combinedOverlayIn, false);
    }

}
