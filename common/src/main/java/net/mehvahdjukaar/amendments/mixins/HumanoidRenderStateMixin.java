package net.mehvahdjukaar.amendments.mixins;


import net.mehvahdjukaar.amendments.client.TreadingWaterAnimation;
import net.mehvahdjukaar.amendments.client.renderers.ExtendedHumanoidRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(HumanoidRenderState.class)
public class HumanoidRenderStateMixin implements ExtendedHumanoidRenderState {

    @Unique
    @Nullable
    private TreadingWaterAnimation.Frame amendments$treadingWaterFrame;

    @Override
    public @Nullable TreadingWaterAnimation.Frame amendments$getTreadingWaterFrame() {
        return amendments$treadingWaterFrame;
    }

    @Override
    public void amendments$setTreadingWaterFrame(@Nullable TreadingWaterAnimation.Frame frame) {
        amendments$treadingWaterFrame = frame;
    }

}
