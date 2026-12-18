package net.mehvahdjukaar.amendments.mixins;

import net.mehvahdjukaar.amendments.common.SmartPickupDespawning;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.raid.Raider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Raider.class)
public abstract class RaiderMixin {

    @Inject(method = "pickUpItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/raid/Raid;setLeader(ILnet/minecraft/world/entity/raid/Raider;)V"))
    private void amendments$bannerPickup(ItemEntity itemEntity, CallbackInfo ci) {
        //great
        SmartPickupDespawning.markPickedUp((Raider) (Object) this, EquipmentSlot.HEAD);
    }
}
