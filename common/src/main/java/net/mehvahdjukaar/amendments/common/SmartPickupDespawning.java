package net.mehvahdjukaar.amendments.common;


import net.mehvahdjukaar.amendments.configs.CommonConfigs;
import net.mehvahdjukaar.amendments.mixins.MobAccessor;
import net.mehvahdjukaar.amendments.reg.ModRegistry;
import net.mehvahdjukaar.amendments.reg.ModTags;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public class SmartPickupDespawning {

    public static boolean persistsOnPickup(Mob mob) {
        return !CommonConfigs.SMART_PICKUP_PERSISTENCE.get() || mob.hasCustomName()
                || mob.getType().is(ModTags.PERSISTENT_ON_PICKUP);
    }

    public static void startPickupTimer(Mob mob) {
        ModRegistry.PICKUP_PERSISTENCE.set(mob, CommonConfigs.PICKUP_PERSISTENCE_TIME.get() * 20);
    }

    public static void tickPickupTimer(Mob mob) {
        Integer ticks = ModRegistry.PICKUP_PERSISTENCE.getOrNull(mob);
        if (ticks != null) {
            ModRegistry.PICKUP_PERSISTENCE.set(mob, ticks > 1 ? ticks - 1 : null);
        }
    }

    public static void markPickedUp(Mob mob, EquipmentSlot slot) {
        ModRegistry.PICKED_UP_SLOTS.set(mob, getPickedUpSlots(mob) | slotBit(slot));
    }

    public static void dropPickedUpGear(Mob mob) {
        if (!CommonConfigs.SMART_PICKUP_PERSISTENCE.get()) return;

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = mob.getItemBySlot(slot);
            if (stack.isEmpty() || !wasPickedUpItem(mob, slot)) continue;
            if (!EnchantmentHelper.has(stack, EnchantmentEffectComponents.PREVENT_EQUIPMENT_DROP)) {
                mob.spawnAtLocation(stack);
            }
            mob.setItemSlot(slot, ItemStack.EMPTY);
        }
    }


    public static boolean shouldStay(Mob mob) {
        if (!CommonConfigs.SMART_PICKUP_PERSISTENCE.get()) return false;

        if (ModRegistry.PICKUP_PERSISTENCE.getOrNull(mob) != null) return true;
        for (EquipmentSlot s : EquipmentSlot.values()) {
            if (!wasPickedUpItem(mob, s)) {
                continue;
            }
            ItemStack stack = mob.getItemBySlot(s);
            if (stack.is(ModTags.KEEPS_MOB_PERSISTENT)) {
                return true;
            }
        }

        return false;
    }


    private static boolean isMarkedPickedUp(Mob mob, EquipmentSlot slot) {
        return (getPickedUpSlots(mob) & slotBit(slot)) != 0;
    }

    private static int slotBit(EquipmentSlot slot) {
        return 1 << slot.ordinal();
    }

    private static int getPickedUpSlots(Mob mob) {
        Integer slots = ModRegistry.PICKED_UP_SLOTS.getOrNull(mob);
        if (slots == null) {
            return 0;
        } else {
            return slots;
        }
    }

    private static boolean wasPickedUpItem(Mob mob, EquipmentSlot slot) {
        return isMarkedPickedUp(mob, slot) && ((MobAccessor) mob).amendments$getEquipmentDropChance(slot) > 1;
    }
}
