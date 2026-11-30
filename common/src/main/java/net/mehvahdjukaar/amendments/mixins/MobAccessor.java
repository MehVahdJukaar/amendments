package net.mehvahdjukaar.amendments.mixins;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Mob.class)
public interface MobAccessor {

    @Accessor("goalSelector")
    GoalSelector amendments$getGoalSelector();

    @Invoker("getEquipmentDropChance")
    float amendments$getEquipmentDropChance(EquipmentSlot slot);
}
