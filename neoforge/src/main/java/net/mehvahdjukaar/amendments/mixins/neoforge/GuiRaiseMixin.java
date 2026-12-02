package net.mehvahdjukaar.amendments.mixins.neoforge;

import com.llamalad7.mixinextras.sugar.Local;
import net.mehvahdjukaar.amendments.client.HotbarAnimations;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiRaiseMixin {

    @Inject(method = {"renderHealthLevel", "renderArmorLevel", "renderFoodLevel", "renderAirLevel"}, at = @At("HEAD"))
    private void amendments$whatsUp(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics graphics) {
        HotbarAnimations.start(graphics);
    }

    @Inject(method = {"renderHealthLevel", "renderArmorLevel", "renderFoodLevel", "renderAirLevel"}, at = @At("RETURN"))
    private void amendments$whatsDown(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics graphics) {
        HotbarAnimations.end(graphics);
    }
}
