package net.mehvahdjukaar.amendments.client.gui;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.mehvahdjukaar.moonlight.api.client.util.RenderUtil;
import net.mehvahdjukaar.moonlight.api.platform.ClientHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.Direction;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class GuiSignBlockRenderer extends PictureInPictureRenderer<GuiSignBlockRenderer.State> {

    private static final Direction[] DIRECTIONS = Direction.values();

    private final QuadInstance quadInstance = new QuadInstance();
    private final List<BlockStateModelPart> parts = new ArrayList<>();
    private final RandomSource random = RandomSource.create(0);

    public GuiSignBlockRenderer(MultiBufferSource.BufferSource bufferSource) {
        super(bufferSource);
        this.quadInstance.setColor(-1);
        this.quadInstance.setLightCoords(LightCoordsUtil.FULL_BRIGHT);
        this.quadInstance.setOverlayCoords(OverlayTexture.NO_OVERLAY);
    }

    @Override
    public Class<State> getRenderStateClass() {
        return State.class;
    }

    @Override
    protected void renderToTexture(State state, PoseStack poseStack) {
        Minecraft.getInstance().gameRenderer.getLighting().setupFor(Lighting.Entry.ITEMS_FLAT);

        poseStack.translate(0, 90 - state.y1(), 0);
        poseStack.scale(93.75f, -93.75f, -93.75f);

        poseStack.translate(-0.5f, -0.5f - 14 / 64f + (state.wall() ? 7 / 32f : 0), -0.5f - 0.125f);

        parts.clear();
        random.setSeed(42);
        ClientHelper.collectModelParts(RenderUtil.getBlockModel(state.state()), null, null, state.state(), random, parts);
        VertexConsumer buffer = this.bufferSource.getBuffer(Sheets.cutoutBlockSheet());
        PoseStack.Pose pose = poseStack.last();


        for (BlockStateModelPart part : parts) {
            for (Direction direction : DIRECTIONS) {
                for (BakedQuad quad : part.getQuads(direction)) {
                    buffer.putBakedQuad(pose, quad, quadInstance);
                }
            }
            for (BakedQuad quad : part.getQuads(null)) {
                buffer.putBakedQuad(pose, quad, quadInstance);
            }
        }
    }

    @Override
    protected String getTextureLabel() {
        return "amendments_sign";
    }

    public record State(BlockState state, boolean wall, int x0, int y0, int x1, int y1,
                        @Nullable ScreenRectangle scissorArea,
                        @Nullable ScreenRectangle bounds) implements PictureInPictureRenderState {

        public State(BlockState state, boolean wall, int x0, int y0, int x1, int y1, @Nullable ScreenRectangle scissorArea) {
            this(state, wall, x0, y0, x1, y1, scissorArea, PictureInPictureRenderState.getBounds(x0, y0, x1, y1, scissorArea));
        }

        @Override
        public float scale() {
            return 1;
        }
    }

}