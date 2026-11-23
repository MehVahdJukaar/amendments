package net.mehvahdjukaar.amendments.client.colors;

import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class WaterCauldronColor implements BlockTintSource {

    public static List<BlockTintSource> tints() {
        return List.of(state -> -1, new WaterCauldronColor());
    }

    @Override
    public int color(BlockState state) {
        return -1;
    }

    @Override
    public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
        return BiomeColors.getAverageWaterColor(level, pos);
    }
}
