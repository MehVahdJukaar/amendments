package net.mehvahdjukaar.amendments.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.mehvahdjukaar.amendments.common.SurfaceSwimming;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {

    // neo swaps eyes under check with its own so we cant just patch that one
    @Inject(method = "updateSwimming", at = @At("TAIL"))
    private void amendments$swimEvenFromSurface(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;

        if (!self.isSwimming() && self.isSprinting() && SurfaceSwimming.canStartSwimming(self)) {
            self.setSwimming(true);
        }
    }
}
