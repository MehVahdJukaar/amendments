package net.mehvahdjukaar.amendments.integration;

import io.github.flemmli97.flan.api.ClaimHandler;
import io.github.flemmli97.flan.api.permission.BuiltinPermission;
import net.mehvahdjukaar.amendments.Amendments;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class FlanCompat {

    public static boolean canPlace(Player player, BlockPos pos) {
        if (!(player instanceof ServerPlayer sp)) return true; //client calls this too
        try {
            return ClaimHandler.canInteract(sp, pos, BuiltinPermission.PLACE);
        } catch (Exception e) {
            Amendments.LOGGER.error("Failed to check flan place permission: [Player: {}, Pos: {}]", player, pos, e);
            return true;
        }
    }
}
