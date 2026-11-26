package net.mehvahdjukaar.amendments.client.renderers.platform;

import com.mojang.blaze3d.vertex.PoseStack;
import net.mehvahdjukaar.amendments.client.renderers.HeldItemRenderUtils;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.RenderTypeHelper;
import net.neoforged.neoforge.client.model.data.ModelData;

public class HeldItemRenderUtilsImpl {

    public static void renderModelQuads(BakedModel model, BlockState state, PoseStack.Pose pose,
                                        MultiBufferSource buffer, int light) {
        RandomSource random = RandomSource.create(42L);
        for (RenderType rt : model.getRenderTypes(state, random, ModelData.EMPTY)) {
            HeldItemRenderUtils.renderQuadsSplitByShade(pose, dir -> {
                        random.setSeed(42L);
                        return model.getQuads(state, dir, random, ModelData.EMPTY, rt);
                    }, buffer,
                    RenderTypeHelper.getEntityRenderType(rt, true),
                    RenderTypeHelper.getMovingBlockRenderType(rt), light);
        }
    }

}
