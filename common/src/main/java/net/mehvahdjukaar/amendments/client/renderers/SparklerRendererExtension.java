package net.mehvahdjukaar.amendments.client.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

public class SparklerRendererExtension extends TorchRendererExtension {
    private static final Vec3 SPARK_OFFSET = new Vec3(0, 0.285, 0);

    private final Identifier sparkSprite;

    public SparklerRendererExtension(Item item) {
        super(item);
        this.sparkSprite = Utils.getID(item).withSuffix("_spark_1");
    }

    public static boolean isSparkler(Item item) {
        Identifier id = Utils.getID(item);
        return id.getNamespace().equals("caverns_and_chasms") && id.getPath().endsWith("sparkler");
    }

    //the lit texture has no spark baked in like torches do
    @Override
    protected boolean hasFlame(boolean inWater) {
        return !inWater;
    }

    @Override
    protected void renderFlame(PoseStack poseStack, SubmitNodeCollector collector, float ageInTicks, Quaternionf billboardRot) {
        //spark particle is animated so it has to come from the atlas
        HeldFlame.submitParticleSprite(poseStack, collector, sparkSprite,
                SPARK_OFFSET, 4, ageInTicks, billboardRot, 2 / 16f);
    }
}
