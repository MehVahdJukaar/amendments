package net.mehvahdjukaar.amendments.mixins;

import net.mehvahdjukaar.amendments.client.renderers.SignRendererExtension;
import net.mehvahdjukaar.amendments.configs.ClientConfigs;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SignEditScreen.class)
public abstract class SignEditScreenMixin extends AbstractSignEditScreen {

    protected SignEditScreenMixin(SignBlockEntity sign, boolean isFrontText, boolean shouldFilter) {
        super(sign, isFrontText, shouldFilter);
    }

    @Inject(method = "extractSignBackground",
            at = @At("HEAD"), cancellable = true)
    public void amendments$renderSignBlockModel(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        BlockState state = this.sign.getBlockState();
        if (ClientConfigs.isPixelConsistentSign(state)) {
            Block block = state.getBlock();

            boolean b = block instanceof WallSignBlock;
            if (b || block instanceof StandingSignBlock) {
                SignRendererExtension.renderSignBlockModelInGui(graphics, b, state, this.width);
                ci.cancel();
            }
        }
    }
}
