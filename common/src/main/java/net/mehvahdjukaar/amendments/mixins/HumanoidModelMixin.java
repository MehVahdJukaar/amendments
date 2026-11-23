package net.mehvahdjukaar.amendments.mixins;

import net.mehvahdjukaar.amendments.client.TreadingWaterAnimation;
import net.mehvahdjukaar.amendments.client.renderers.ExtendedHumanoidRenderState;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin {

    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At("TAIL"))
    private void amendments$animateSurfaceSwim(HumanoidRenderState state, CallbackInfo ci) {
        TreadingWaterAnimation.Frame frame = ((ExtendedHumanoidRenderState) state).amendments$getTreadingWaterFrame();

        if (frame != null) {
            frame.apply((HumanoidModel<?>) (Object) this, state);
        }
    }

}
