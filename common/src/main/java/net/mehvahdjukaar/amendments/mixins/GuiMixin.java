package net.mehvahdjukaar.amendments.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.mehvahdjukaar.amendments.client.HotbarAnimations;
import net.mehvahdjukaar.amendments.configs.ClientConfigs;
import net.mehvahdjukaar.amendments.integration.CompatHandler;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {

    @Shadow
    @Final
    private static ResourceLocation HOTBAR_SELECTION_SPRITE;

    @Unique
    private Runnable amendments$selectionOverItems;

    @WrapOperation(method = "renderItemHotbar", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V"))
    private void amendments$animate(GuiGraphics graphics, ResourceLocation sprite, int x, int y, int width, int height,
                                    Operation<Void> original, @Local Player player, @Local(argsOnly = true) DeltaTracker deltaTracker) {
        double speed = ClientConfigs.HOTBAR_SLOT_ANIMATION_SPEED.get();
        if (sprite != HOTBAR_SELECTION_SPRITE || speed <= 0) {
            original.call(graphics, sprite, x, y, width, height);
            return;
        }
        int selected = player.getInventory().selected;
        float animatedSlot = HotbarAnimations.getHotbarSlotAnimation(selected, speed, deltaTracker.getRealtimeDeltaTicks());

        boolean behindItems = switch (ClientConfigs.HOTBAR_SLOT_LAYER.get()) {
            case AUTO -> HotbarAnimations.isSelectionOnBackground();
            case FOREGROUND -> false;
            case BACKGROUND -> true;
        };
        if (behindItems) {
            amendments$drawSlid(graphics, sprite, x, y, width, height, selected, animatedSlot, 0);
        } else {
            float frontZ = CompatHandler.SHADOW_DROP ? 195 : 180;
            this.amendments$selectionOverItems = () -> amendments$drawSlid(graphics, sprite, x, y, width, height, selected, animatedSlot, frontZ);
        }
    }

    @Inject(method = "renderItemHotbar", at = @At("TAIL"))
    private void amendments$drawSelectionOverItems(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (this.amendments$selectionOverItems != null) {
            RenderSystem.enableBlend();
            this.amendments$selectionOverItems.run();
            RenderSystem.disableBlend();
            this.amendments$selectionOverItems = null;
        }
        HotbarAnimations.end(graphics);
    }

    @Inject(method = {"renderItemHotbar", "renderJumpMeter", "renderExperienceBar", "renderExperienceLevel",
            "renderVehicleHealth", "renderOverlayMessage", "renderPlayerHealth", "renderSelectedItemName"},
            at = @At("HEAD"))
    private void amendments$whatsUp(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics graphics) {
        HotbarAnimations.start(graphics);
    }

    @Inject(method = {"renderJumpMeter", "renderExperienceBar", "renderExperienceLevel",
            "renderVehicleHealth", "renderOverlayMessage", "renderPlayerHealth", "renderSelectedItemName"},
            at = @At("RETURN"))
    private void amendments$whatsDOwn(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics graphics) {
        HotbarAnimations.end(graphics);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void amendments$onRenderEnd(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        HotbarAnimations.resetDepth();
    }

    @Unique
    private static void amendments$drawSlid(GuiGraphics graphics, ResourceLocation sprite, int x, int y, int width, int height,
                                            int selected, float animatedSlot, float z) {
        float offset = (animatedSlot - selected) * 20;
        int barLeft = x - selected * 20;
        PoseStack pose = graphics.pose();
        pose.pushPose();
        pose.translate(offset, 0, z);
        if (animatedSlot > 8) {
            int inside = Math.round(barLeft + 184 - (x + offset));
            graphics.blitSprite(sprite, width, height, 0, 0, x, y, inside, height);
            int cut = Math.round(barLeft - (x + offset - 180));
            pose.translate(-180, 0, 0);
            graphics.blitSprite(sprite, width, height, cut, 0, x + cut, y, width - cut, height);
        } else {
            graphics.blitSprite(sprite, x, y, width, height);
        }
        pose.popPose();
    }
}
