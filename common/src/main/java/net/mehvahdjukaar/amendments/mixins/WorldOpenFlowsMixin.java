package net.mehvahdjukaar.amendments.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.Lifecycle;
import net.mehvahdjukaar.amendments.configs.ClientConfigs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldOpenFlows;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldOpenFlows.class)
public abstract class WorldOpenFlowsMixin {

    @Inject(method = "confirmWorldCreation", at = @At("HEAD"), cancellable = true)
    private static void amendments$shushExperiemntal(Minecraft minecraft, CreateWorldScreen screen, Lifecycle lifecycle,
                                                     Runnable loadWorld, boolean skipWarnings, CallbackInfo ci) {
        if (lifecycle == Lifecycle.experimental() && ClientConfigs.NO_EXPERIMENTAL_WARNING.get()) {
            loadWorld.run();
            ci.cancel();
        }
    }

    @ModifyExpressionValue(method = "openWorldCheckWorldStemCompatibility", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/storage/WorldData;worldGenSettingsLifecycle()Lcom/mojang/serialization/Lifecycle;"))
    private Lifecycle amendments$shushExperiemntalBackup(Lifecycle lifecycle) {
        if (lifecycle == Lifecycle.experimental() && ClientConfigs.NO_EXPERIMENTAL_WARNING.get()) {
            return Lifecycle.stable();
        }
        return lifecycle;
    }
}
