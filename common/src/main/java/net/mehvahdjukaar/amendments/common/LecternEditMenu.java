package net.mehvahdjukaar.amendments.common;

import net.mehvahdjukaar.amendments.reg.ModRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.LecternMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class LecternEditMenu extends LecternMenu {

    //null in client
    @Nullable
    private final BlockPos pos;

    public LecternEditMenu(int id, Inventory playerInventory) {
        super(id);
        this.pos = null;
    }

    public LecternEditMenu(int i, LecternBlockEntity container, ContainerData containerData) {
        super(i, (Container) container, containerData);
        this.pos = container.getBlockPos();
    }

    @Override
    public MenuType<?> getType() {
        return ModRegistry.LECTERN_EDIT_MENU.get();
    }

    @Nullable
    public BlockPos getPos() {
        return this.pos;
    }

    @Override
    public void initializeContents(int stateId, List<ItemStack> items, ItemStack carried) {
        super.initializeContents(stateId, items, carried);
    }


}
