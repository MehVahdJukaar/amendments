package net.mehvahdjukaar.amendments.mixins;

import net.mehvahdjukaar.amendments.common.SmartPickupDespawning;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.Panda;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//thanks mojang, thesedont go through standard pickup code
@Mixin({Dolphin.class, Fox.class, Panda.class})
public abstract class FixAnimalPickupMixin {

    @Inject(method = "pickUpItem", at = @At("TAIL"))
    private void amendments$markPickedUpMouthItem(ItemEntity itemEntity, CallbackInfo ci) {
        if (itemEntity.isRemoved()) {
            SmartPickupDespawning.markPickedUp((Mob) (Object) this, EquipmentSlot.MAINHAND);
        }
    }
}
