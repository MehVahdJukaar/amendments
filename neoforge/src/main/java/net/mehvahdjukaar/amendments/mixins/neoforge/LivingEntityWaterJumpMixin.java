package net.mehvahdjukaar.amendments.mixins.neoforge;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.mehvahdjukaar.amendments.common.SurfaceSwimming;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.FluidType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class LivingEntityWaterJumpMixin {

    @Shadow
    private int noJumpDelay;

    @Shadow
    protected abstract void jumpFromGround();

    // neo skips jumpInLiquid for water
    @WrapWithCondition(method = "aiStep", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;jumpInFluid(Lnet/neoforged/neoforge/fluids/FluidType;)V"))
    private boolean amendments$needDepthToSwimUp(LivingEntity self, FluidType type) {
        if (type != NeoForgeMod.WATER_TYPE.value() || SurfaceSwimming.canPushOffWater(self)) return true;
        //standing in shallow water, push off the floor instead
        //same as fabric. neo does it here
        if (self.onGround() && noJumpDelay == 0) {
            jumpFromGround();
            noJumpDelay = 10;
        }
        return false;
    }
}
