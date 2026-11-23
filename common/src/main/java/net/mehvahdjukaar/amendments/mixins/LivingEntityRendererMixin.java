package net.mehvahdjukaar.amendments.mixins;

import net.mehvahdjukaar.amendments.client.TreadingWaterAnimation;
import net.mehvahdjukaar.amendments.client.renderers.ExtendedHumanoidRenderState;
import net.mehvahdjukaar.amendments.common.entity.ITreadingWaterSwimmer;
import net.mehvahdjukaar.amendments.configs.ClientConfigs;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL"))
    private void amendments$extractSurfaceSwim(LivingEntity entity, LivingEntityRenderState state, float partialTicks, CallbackInfo ci) {
        if (!(state instanceof ExtendedHumanoidRenderState extended)) {
            return;
        }

        TreadingWaterAnimation animation = ClientConfigs.SURFACE_SWIM_ANIMATION.get() ?
                ((ITreadingWaterSwimmer) entity).amendments$getTreadingWaterAnim() : null;
        extended.amendments$setTreadingWaterFrame(animation == null ? null : animation.extract(entity, partialTicks));
    }
}
