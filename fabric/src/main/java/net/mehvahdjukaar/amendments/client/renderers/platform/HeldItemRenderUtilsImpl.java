package net.mehvahdjukaar.amendments.client.renderers.platform;

import com.mojang.blaze3d.vertex.PoseStack;
import net.mehvahdjukaar.amendments.client.renderers.HeldItemRenderUtils;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

public class HeldItemRenderUtilsImpl {

    public static void renderModelQuads(BakedModel model, BlockState state, PoseStack.Pose pose,
                                        MultiBufferSource buffer, int light) {
        RandomSource random = RandomSource.create();
        HeldItemRenderUtils.renderQuadsSplitByShade(pose, dir -> {
                    random.setSeed(42L);
                    return model.getQuads(state, dir, random);
                }, buffer,
                ItemBlockRenderTypes.getRenderType(state, true),
                ItemBlockRenderTypes.getMovingBlockRenderType(state), light);
    }

}
