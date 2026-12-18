package net.mehvahdjukaar.amendments.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.mehvahdjukaar.amendments.common.SmartPickupDespawning;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ArmorItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ArmorItem.class)
public abstract class ArmorItemMixin {

    @WrapOperation(method = "dispenseArmor", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Mob;setPersistenceRequired()V"))
    private static void amendments$noPersistenceOnDispensedArmor(Mob mob, Operation<Void> original,
                                                                 @Local EquipmentSlot slot) {
        SmartPickupDespawning.markPickedUp(mob, slot);
        if (SmartPickupDespawning.persistsOnPickup(mob)) {
            original.call(mob);
        } else {
            SmartPickupDespawning.startPickupTimer(mob);
        }
    }
}
