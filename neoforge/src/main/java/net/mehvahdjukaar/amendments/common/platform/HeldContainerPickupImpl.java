package net.mehvahdjukaar.amendments.common.platform;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandlerUtil;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class HeldContainerPickupImpl {

    public static int insertIntoItemStorage(Player player, InteractionHand hand, ItemStack toInsert) {
        var handler = player.getItemInHand(hand).getCapability(Capabilities.Item.ITEM, ItemAccess.forPlayerInteraction(player, hand));
        if (handler == null) return 0;
        try (var tx = Transaction.openRoot()) {
            int inserted = ResourceHandlerUtil.insertStacking(handler, ItemResource.of(toInsert), toInsert.getCount(), tx);
            tx.commit();
            return inserted;
        }
    }
}
