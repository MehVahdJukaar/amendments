package net.mehvahdjukaar.amendments.client.renderers;

import net.mehvahdjukaar.amendments.client.TreadingWaterAnimation;
import org.jetbrains.annotations.Nullable;

public interface ExtendedHumanoidRenderState {
    @Nullable
    TreadingWaterAnimation.Frame amendments$getTreadingWaterFrame();

    void amendments$setTreadingWaterFrame(@Nullable TreadingWaterAnimation.Frame frame);

}
