package net.mehvahdjukaar.amendments.events.dispenser;

import net.mehvahdjukaar.moonlight.api.util.DispenserHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;

//TODO
public class VanillaBucketDispenserBehavior  extends DispenserHelper.AdditionalDispenserBehavior {
    public VanillaBucketDispenserBehavior(Item item) {
        super(item);
    }

    @Override
    protected InteractionResultHolder<ItemStack> customBehavior(BlockSource blockSource, ItemStack itemStack) {
        ServerLevel level = blockSource.level();
        BlockPos pos = blockSource.pos().relative(blockSource.state().getValue(DispenserBlock.FACING));

        if (level.getBlockState(pos).is(Blocks.LAVA_CAULDRON)) {
            level.setBlockAndUpdate(pos, Blocks.CAULDRON.defaultBlockState());
            level.playSound(null, pos, SoundEvents.BUCKET_FILL_LAVA, SoundSource.BLOCKS, 1, 1);
            level.gameEvent(null, GameEvent.FLUID_PICKUP, pos);
            return InteractionResultHolder.success(new ItemStack(Items.LAVA_BUCKET));
        }
        return InteractionResultHolder.pass(itemStack);
    }
//TODO: add water behavior here and powder snow

}
