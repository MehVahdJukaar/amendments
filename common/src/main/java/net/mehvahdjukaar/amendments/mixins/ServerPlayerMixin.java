package net.mehvahdjukaar.amendments.mixins;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import net.mehvahdjukaar.amendments.common.FollowingPets;
import net.mehvahdjukaar.amendments.configs.CommonConfigs;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {

    @Inject(method = "teleport(Lnet/minecraft/world/level/portal/TeleportTransition;)Lnet/minecraft/server/level/ServerPlayer;", at = @At("HEAD"))
    private void amendments$saveOldLevel(TeleportTransition transition,
                                                      CallbackInfoReturnable<ServerPlayer> cir,
                                                      @Share("oldLevel") LocalRef<ServerLevel> oldLevel,
                                                      @Share("oldPos") LocalRef<Vec3> oldPos,
                                                      @Share("oldVehicle") LocalRef<Entity> oldVehicle) {
        ServerPlayer self = (ServerPlayer) (Object) this;
        oldLevel.set(self.level());
        oldPos.set(self.position());
        oldVehicle.set(self.getVehicle());
    }

    @Inject(method = "teleport(Lnet/minecraft/world/level/portal/TeleportTransition;)Lnet/minecraft/server/level/ServerPlayer;", at = @At("RETURN"))
    private void amendments$tpPetsThroughPortal(TeleportTransition transition, CallbackInfoReturnable<ServerPlayer> cir,
                                                @Share("oldLevel") LocalRef<ServerLevel> oldLevel,
                                                @Share("oldPos") LocalRef<Vec3> oldPos,
                                                @Share("oldVehicle") LocalRef<Entity> oldVehicle) {
        ServerPlayer self = (ServerPlayer) (Object) this;
        if (!CommonConfigs.PETS_FOLLOW_TELEPORTS.get() || oldLevel.get() == self.level()) return;
        FollowingPets.makePetsFollowDiffLevel(self, oldLevel.get(), oldPos.get(), oldVehicle.get());
    }
}