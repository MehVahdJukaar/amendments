package net.mehvahdjukaar.amendments.client;

import com.mojang.blaze3d.platform.NativeImage;
import net.mehvahdjukaar.amendments.configs.ClientConfigs;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

public class HotbarAnimations {

    private static boolean selectionOnBackground = false;
    private static float hotbarSlotAnimation = -1;


    private static final int RAISE = 2;
    //super hacky global state. TODO: figure out a better way
    private static int depth;

    //TODO: tbh might want to remove this, its not done in a way that will pickup other mods. only really here since the slot movement is invasive
    public static void start(GuiGraphics graphics) {
        if (!ClientConfigs.RAISE_HOTBAR.get()) return;
        if (depth++ == 0) {
            graphics.pose().pushPose();
            graphics.pose().translate(0, -RAISE, 0);
        }
    }

    public static void end(GuiGraphics graphics) {
        if (!ClientConfigs.RAISE_HOTBAR.get()) return;
        if (--depth == 0) graphics.pose().popPose();
    }

    //safety net
    public static void resetDepth() {
        depth = 0;
    }

    public static boolean isSelectionOnBackground() {
        return selectionOnBackground;
    }

    public static void checkSelectionLayer(ResourceManager manager) {
        var path = ResourceLocation.withDefaultNamespace("textures/gui/sprites/hud/hotbar_selection.png");
        try (var stream = manager.open(path); NativeImage image = NativeImage.read(stream)) {
            int middle = image.getPixelRGBA(image.getWidth() / 2, image.getHeight() / 2);
            selectionOnBackground = (middle >>> 24) != 0;
        } catch (Exception e) {
            selectionOnBackground = false;
        }
    }

    public static float getHotbarSlotAnimation(int selected, double speed, float elapsedTicks) {
        boolean wrap = ClientConfigs.HOTBAR_SLOT_ANIMATION_WRAP.get();
        if (hotbarSlotAnimation < 0) {
            hotbarSlotAnimation = selected;
            return selected;
        }
        float distance = selected - hotbarSlotAnimation;
        if (wrap) distance -= 9 * Math.round(distance / 9);
        //framerate idndpendent
        hotbarSlotAnimation += distance * (float) (1 - Math.exp(-speed * elapsedTicks));
        if (wrap) hotbarSlotAnimation = ((hotbarSlotAnimation % 9) + 9) % 9;
        else hotbarSlotAnimation = Math.clamp(hotbarSlotAnimation, 0, 8);
        float remaining = selected - hotbarSlotAnimation;
        if (wrap) remaining -= 9 * Math.round(remaining / 9);
        if (Math.abs(remaining) < 0.01f) {
            hotbarSlotAnimation = selected;
        }
        return hotbarSlotAnimation;
    }
}
