package net.mehvahdjukaar.amendments.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.mehvahdjukaar.amendments.common.SmartPickupDespawning;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mob.class)
public abstract class MobMixin {

    @WrapOperation(method = "setItemSlotAndDropWhenKilled", at = @At(value = "FIELD", opcode = Opcodes.PUTFIELD,
            target = "Lnet/minecraft/world/entity/Mob;persistenceRequired:Z"))
    private void amendments$noPersistenceOnPickup(Mob mob, boolean value, Operation<Void> original) {
        if (SmartPickupDespawning.persistsOnPickup(mob)) {
            original.call(mob, value);
        } else {
            SmartPickupDespawning.startPickupTimer(mob);
        }
    }


    @Inject(method = "setItemSlotAndDropWhenKilled", at = @At("TAIL"))
    private void amendments$markPickedUpSlot(EquipmentSlot slot, ItemStack stack, CallbackInfo ci) {
        SmartPickupDespawning.markPickedUp((Mob) (Object) this, slot);
    }

    @Inject(method = "checkDespawn", at = @At("HEAD"))
    private void amendments$tickPickupTimer(CallbackInfo ci) {
        SmartPickupDespawning.tickPickupTimer((Mob) (Object) this);
    }

    @ModifyExpressionValue(method = "checkDespawn", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Mob;requiresCustomPersistence()Z"))
    private boolean amendments$stayIfHoldingKeptItem(boolean persistent) {
        return persistent || SmartPickupDespawning.shouldStay((Mob) (Object) this);
    }

    @WrapOperation(method = "checkDespawn",
            slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;requiresCustomPersistence()Z")),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;discard()V"))
    private void amendments$dropGearOnDespawn(Mob mob, Operation<Void> original) {
        if (!mob.isRemoved()) {
            SmartPickupDespawning.dropPickedUpGear(mob);
        }

        original.call(mob);
    }
}