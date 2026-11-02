package net.mehvahdjukaar.amendments.client.renderers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.mehvahdjukaar.amendments.configs.ClientConfigs;
import net.mehvahdjukaar.amendments.integration.CompatObjects;
import net.mehvahdjukaar.moonlight.api.item.IFirstPersonSpecialItemRenderer;
import net.mehvahdjukaar.moonlight.api.item.IThirdPersonAnimationProvider;
import net.mehvahdjukaar.moonlight.api.item.IThirdPersonSpecialItemRenderer;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.mehvahdjukaar.moonlight.api.util.math.MthUtils;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class TorchRendererExtension implements IThirdPersonAnimationProvider, IThirdPersonSpecialItemRenderer, IFirstPersonSpecialItemRenderer {

    private static final Vec3 TORCH_PARTICLE_OFFSET = new Vec3(0, 0.16, 0);


    private final BlockState litState;
    private final BlockState offState;
    private final boolean burns;
    private final Identifier flameTexture;

    public TorchRendererExtension(Item item) {
        Item modelItem = item == CompatObjects.SCONCE_LEVER.get() ? CompatObjects.SCONCE.get() : item;
        BlockState state = ((BlockItem) modelItem).getBlock().defaultBlockState();
        this.burns = item != CompatObjects.GLOW_INK_TORCH.get();
        if (state.hasProperty(BlockStateProperties.LIT)) {
            this.litState = state.setValue(BlockStateProperties.LIT, true);
            this.offState = burns ? state.setValue(BlockStateProperties.LIT, false) : this.litState;
        } else {
            this.litState = state;
            this.offState = state;
        }

        this.flameTexture = HeldItemRenderUtils.getFlameTexture(Utils.getID(item));
    }

    @Override
    public Result poseArm(ItemStack stack, HumanoidModel<?> model, HumanoidRenderState state, HumanoidArm humanoidArm) {
        var arm = humanoidArm == HumanoidArm.RIGHT ? model.rightArm : model.leftArm;
        if (ClientConfigs.HOLDING_ANIMATION_FIXED.get()) {
            arm.xRot = -1.3f;
        } else {
            arm.xRot = Mth.clamp(MthUtils.wrapRad(-1.4f + model.head.xRot), -2.4f, -0.2f);
        }
        return Result.HANDLED;
    }

    @Override
    public void renderThirdPersonItem(HumanoidModel<AvatarRenderState> parentModel, AvatarRenderState state, ItemStack stack,
                                      HumanoidArm arm, PoseStack poseStack, SubmitNodeCollector collector, int light) {
        if (stack.isEmpty()) return;

        // same as renderHandWithItem.
        // This could have been replaced by a model replace using block model for hand
        poseStack.pushPose();
        parentModel.translateToHand(state, arm, poseStack);
        poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        boolean left = arm == HumanoidArm.LEFT;
        poseStack.translate((float) (left ? -1 : 1) / 16.0F, 0.125F, -0.625F);

        poseStack.translate(0, 3 / 16f, 2 / 16f);

        renderTorchModel(state.isInWater, poseStack, collector, light);

        if (hasFlame(state.isInWater)) {
            renderFlame(poseStack, collector, state.ageInTicks, HeldItemRenderUtils.getCameraBillboardRotation());
        }

        poseStack.popPose();
    }

    @Override
    public boolean renderFirstPersonItem(AbstractClientPlayer player, ItemStack stack, InteractionHand hand, HumanoidArm arm,
                                         PoseStack poseStack, float partialTicks, float pitch, float attackAnim, float equipAnim,
                                         SubmitNodeCollector collector, int light, ItemInHandRenderer renderer) {

        boolean left = arm == HumanoidArm.LEFT;
        float f = left ? -1.0F : 1.0F;
        poseStack.pushPose();

        //this should have been a special item renderer... if we dont render arm or item in weird places
        HeldItemRenderUtils.applyFirstPersonHandTransform(poseStack, renderer, arm, attackAnim, equipAnim);

        //same as generated item model
        ItemTransform transform = new ItemTransform(
                new Vector3f(0, -90, 25),
                new Vector3f(0, 2.5f - 0.5f, 2f - 0.75f).mul(1 / 16f),
                new Vector3f(0.68f, 0.68f, 0.68f));
        transform.apply(left, poseStack.last());

        //IDK why it's not in same position as other 2d items
        poseStack.translate(f * 0.5 / 16f, 1.65 / 16f, -1 / 16f);

        float scale = (float) (double) ClientConfigs.TORCH_HOLDING_SIZE.get();

        poseStack.scale(scale, scale, scale);

        renderTorchModel(player.isInWater(), poseStack, collector, light);

        if (hasFlame(player.isInWater())) {
            renderFlame(poseStack, collector, player.tickCount + partialTicks, HeldItemRenderUtils.getHandBillboardRotation());
        }

        poseStack.popPose();
        return true;
    }

    private void renderTorchModel(boolean inWater, PoseStack poseStack, SubmitNodeCollector collector, int light) {
        boolean doused = burns && inWater;
        BlockState state = inWater ? offState : litState;
        int selfLight = doused ? 0 : state.getLightEmission();
        int blockLight = Math.max(LightCoordsUtil.block(light), selfLight);
        HeldBlockModel.submit(state, poseStack, collector, LightCoordsUtil.pack(blockLight, LightCoordsUtil.sky(light)));
    }

    protected boolean hasFlame(boolean inWater) {
        return burns && ClientConfigs.TORCH_HOLDING_FLAME.get() && !inWater;
    }

    protected void renderFlame(PoseStack poseStack, SubmitNodeCollector collector, float ageInTicks, Quaternionf billboardRot) {
        HeldFlame.submit(poseStack, collector, flameTexture, TORCH_PARTICLE_OFFSET, 4, ageInTicks, billboardRot);
    }
}
