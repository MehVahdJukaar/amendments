package net.mehvahdjukaar.amendments.client.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

//the little flame on a held torch or candle holder. billboard so it never inherits the item rotation
class HeldFlame {

    //TODO: fix for animated particles
    public static void submit(PoseStack poseStack, SubmitNodeCollector collector, Identifier texture,
                       Vec3 offset, float size, float ageInTicks, Quaternionf billboardRot) {
        submit(poseStack, collector, RenderTypes.text(texture), 0, 1, 0, 1,
                offset, size, ageInTicks, billboardRot, 0);
    }

    public static void submitParticleSprite(PoseStack poseStack, SubmitNodeCollector collector, Identifier spriteId,
                                            Vec3 offset, float size, float ageInTicks, Quaternionf billboardRot,
                                            float depthPullTowardCamera) {
        TextureAtlasSprite sprite = Minecraft.getInstance().getAtlasManager()
                .get(new SpriteId(TextureAtlas.LOCATION_PARTICLES, spriteId));
        submit(poseStack, collector, RenderTypes.text(TextureAtlas.LOCATION_PARTICLES),
                sprite.getU0(), sprite.getU1(), sprite.getV0(), sprite.getV1(),
                offset, size, ageInTicks, billboardRot, depthPullTowardCamera);
    }

    private static void submit(PoseStack poseStack, SubmitNodeCollector collector, RenderType type,
                               float u0, float u1, float v0, float v1,
                               Vec3 offset, float size, float ageInTicks, Quaternionf billboardRot,
                               float depthPullTowardCamera) {
        float period = 20;
        float t = (ageInTicks % period) / period;
        float scale = (1.0F - t * t * 0.4F) * size / 16f;

        poseStack.translate(offset.x, offset.y, offset.z);
        Vector3f pos = poseStack.last().pose().getTranslation(new Vector3f());

        float distance = pos.length();
        //slide along the view ray and shrink to match so only depth changes
        //fake depth test offset
        if (depthPullTowardCamera > 0 && distance > depthPullTowardCamera) {
            float shrink = 1 - depthPullTowardCamera / distance;
            pos.mul(shrink);
            scale *= shrink;
        }

        Matrix4f mat = new Matrix4f();
        mat.setTranslation(pos);
        mat.rotate(billboardRot);

        poseStack.last().pose().set(mat);
        poseStack.scale(-scale, scale, -scale);

        collector.submitCustomGeometry(poseStack, type, (pose, builder) -> {
            vert(pose, builder, -0.5f, 0.5f, u1, v0);
            vert(pose, builder, 0.5f, 0.5f, u0, v0);
            vert(pose, builder, 0.5f, -0.5f, u0, v1);
            vert(pose, builder, -0.5f, -0.5f, u1, v1);
        });
    }

    private static void vert(PoseStack.Pose pose, VertexConsumer builder, float x, float y, float u, float v) {
        builder.addVertex(pose, x, y, 0);
        builder.setColor(-1);
        builder.setUv(u, v);
        builder.setOverlay(OverlayTexture.NO_OVERLAY);
        builder.setLight(LightCoordsUtil.FULL_BRIGHT);
        builder.setNormal(pose, 0, 0, -1);
    }
}
