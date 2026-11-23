package net.mehvahdjukaar.amendments.integration;

import net.mehvahdjukaar.supplementaries.client.ModMaterials;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class SuppCompatClient {

    @Nullable
    public static SpriteId getFlagMaterial(ItemStack stack) {
        return ModMaterials.getFlagMaterialForPatternItem(stack);
    }
}
