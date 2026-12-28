package net.mehvahdjukaar.amendments.common.recipe;

import net.mehvahdjukaar.amendments.configs.CommonConfigs;
import net.mehvahdjukaar.amendments.reg.ModRegistry;
import net.mehvahdjukaar.moonlight.api.fluids.MLBuiltinSoftFluids;
import net.mehvahdjukaar.moonlight.api.fluids.SoftFluidStack;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CauldronRecipeUtils {

    //like below but craft as many as possible
    @Nullable
    public static FluidAndItemsCraftResult craftMultiple(Level level, boolean boiling, int tankCapacity, SoftFluidStack currentFluid, List<ItemStack> inputItems) {
        boolean success = false;
        CompactItemSet craftedItems = new CompactItemSet();
        FluidAndItemsCraftResult currentResult;
        //craft all that it can
        do {
            currentResult = CauldronRecipeUtils.craft(level, boiling, tankCapacity, currentFluid, inputItems);
            if (currentResult != null) {
                success = true;
                currentFluid = currentResult.resultFluid();
                currentResult.craftedItems().forEach(craftedItems::add);
            }

        } while (currentResult != null);
        if (!success) return null;
        return FluidAndItemsCraftResult.of(craftedItems.toList(), currentFluid);
    }

    //crafts as many as a single layer allows
    @Nullable
    public static FluidAndItemsCraftResult craft(Level level, boolean boiling, int tankCapacity,
                                                 SoftFluidStack fluid, List<ItemStack> items) {
        FluidAndItemCraftResult first = craftOnce(level, boiling, tankCapacity, fluid, items);
        if (first == null) return null;
        CompactItemSet craftedItems = new CompactItemSet();
        craftedItems.add(first.craftedItem());

        boolean usedFluid = first.resultFluid().getCount() < fluid.getCount();
        int r = usedFluid ? getRecipesPerLayer(fluid) : 1;

        //a missing ing could match some other recipe
        for (int i = 1; i < r && items.stream().noneMatch(ItemStack::isEmpty); i++) {
            var extra = craftOnce(level, boiling, tankCapacity, fluid, items);
            if (extra == null) break;
            craftedItems.add(extra.craftedItem());
        }
        return FluidAndItemsCraftResult.of(craftedItems.toList(), first.resultFluid());
    }

    private static int getRecipesPerLayer(SoftFluidStack fluid) {
        if (fluid.is(ModRegistry.DYE_SOFT_FLUID)) {
            return CommonConfigs.DYE_RECIPES_PER_LAYER.get();
        }
        if (fluid.is(MLBuiltinSoftFluids.POTION)) {
            return CommonConfigs.POTION_RECIPES_PER_LAYER.get();
        }
        return 1;
    }

    //also alters the input item states
    //decrements and uses input items
    //returns produced item and fluid to replace input fluid
    @Nullable
    private static FluidAndItemCraftResult craftOnce(Level level, boolean boiling, int tankCapacity,
                                                SoftFluidStack fluidStack, List<ItemStack> items) {
        if (fluidStack.isEmpty()) return null;

        FluidAndItemCraftResult crafted = craftFluidSpecial(level, boiling, tankCapacity, fluidStack, items);
        if (crafted != null) return crafted;

        //can only craft crafting table stuff when its boiling
        if (boiling || !fluidStack.is(MLBuiltinSoftFluids.WATER)) {
            crafted = craftItemSingle(level, boiling, tankCapacity, fluidStack, items);
            if (crafted != null) return crafted;

            crafted = craftItemSplit(level, boiling, tankCapacity, fluidStack, items);
            if (crafted != null) return crafted;

            if (items.size() == 1) {
                crafted = craftItemSurround(level, boiling, tankCapacity, fluidStack, items.getFirst());
                return crafted;
            }
        }

        return null;
    }

    private static List<ItemStack> expandItems(List<ItemStack> items) {
        List<ItemStack> itemList = new ArrayList<>();
        for (ItemStack stack : items) {
            int count = stack.getCount();
            for (int i = 0; i < count; i++) {
                itemList.add(stack.copyWithCount(1));
            }
        }
        return itemList;
    }

    @Nullable
    private static FluidAndItemCraftResult craftItemSingle(Level level, boolean boiling, int tankCapacity, SoftFluidStack fluid, Collection<ItemStack> item) {
        CauldronCraftingContainer container = CauldronCraftingContainer.of(boiling, tankCapacity, fluid, item);
        FluidAndItemCraftResult result = container.craftWithCraftingRecipes(level);
        if (result != null) {
            for (var i : item) {
                if (!i.isEmpty()) {
                    i.shrink(1);
                }
            }
            return result;
        } else {
            return null;
        }
    }

    @Nullable
    private static FluidAndItemCraftResult craftItemSplit(Level level, boolean boiling, int tankCapacity, SoftFluidStack fluid, Collection<ItemStack> item) {
        List<ItemStack> expandedItems = expandItems(new ArrayList<>(item));
        CauldronCraftingContainer container = CauldronCraftingContainer.of(boiling, tankCapacity, fluid, expandedItems);
        FluidAndItemCraftResult result = container.craftWithCraftingRecipes(level);
        if (result != null) {
            for (var i : expandedItems) {
                if (!i.isEmpty()) {
                   //find same in original items and shrink there
                    for (var orig : item) {
                        if (ItemStack.isSameItemSameComponents(i, orig)) {
                            orig.shrink(1);
                            break;
                        }
                    }
                }
            }
            return result;
        } else {
            return null;
        }
    }

    @Nullable
    private static FluidAndItemCraftResult craftItemSurround(Level level, boolean boiling, int tankCapacity, SoftFluidStack fluid, ItemStack item) {
        if (item.getCount() < 8) return null;
        CauldronCraftingContainer container = CauldronCraftingContainer.surround8(boiling, tankCapacity, fluid, item);
        FluidAndItemCraftResult result8x = container.craftWithCraftingRecipes(level);
        if (result8x != null) {
            item.shrink(8);
            return result8x;
        }
        return null;
    }

    @Nullable
    public static FluidAndItemCraftResult craftFluidSpecial(Level level, boolean boiling, int tankCapacity, SoftFluidStack softFluidStack, Collection<ItemStack> items) {
        CauldronCraftingContainer container = CauldronCraftingContainer.of(boiling, tankCapacity, softFluidStack, items);
        FluidAndItemCraftResult crafted = container.craftWithCauldronRecipes(level);
        if (crafted != null) {
            for (var i : items) {
                if (!i.isEmpty()) {
                    i.shrink(1);
                }
            }
            return crafted;
        }
        return null;
    }

}
