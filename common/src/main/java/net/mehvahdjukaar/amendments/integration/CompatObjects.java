package net.mehvahdjukaar.amendments.integration;

import com.google.common.base.Suppliers;
import gg.moonflower.etched.common.component.DiscAppearanceComponent;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class CompatObjects {

    public static final Supplier<Item> SOUL_CANDLE_ITEM = make("buzzier_bees:soul_candle", BuiltInRegistries.ITEM);
    public static final Supplier<Item> ENDER_CANDLE_ITEM = make("buzzier_bees:ender_candle", BuiltInRegistries.ITEM);
    public static final Supplier<Item> CUPRIC_CANDLE_ITEM = make("buzzier_bees:cupric_candle", BuiltInRegistries.ITEM);
    public static final Supplier<Item> SPECTACLE_CANDLE_ITEM = make("cave_enhancements:spectacle_candle", BuiltInRegistries.ITEM);

    public static final Supplier<Block> SOUL_CANDLE = make("buzzier_bees:soul_candle", BuiltInRegistries.BLOCK);
    public static final Supplier<Block> ENDER_CANDLE = make("buzzier_bees:ender_candle", BuiltInRegistries.BLOCK);
    public static final Supplier<Block> CUPRIC_CANDLE = make("buzzier_bees:cupric_candle", BuiltInRegistries.BLOCK);
    public static final Supplier<Block> SPECTACLE_CANDLE = make("cave_enhancements:spectacle_candle", BuiltInRegistries.BLOCK);


    public static final Supplier<EntityType<?>> MUD_BALL = make("environmental:mud_ball", BuiltInRegistries.ENTITY_TYPE);

    public static final Supplier<Item> ETCHED_DISC = make("etched:etched_music_disc", BuiltInRegistries.ITEM);

    public static final Supplier<Item> CAKE_SLICE = make("farmersdelight:cake_slice", BuiltInRegistries.ITEM);
    public static final Supplier<Item> SOUL_CANDLE_HOLDER = make("supplementaries:candle_holder_soul", BuiltInRegistries.ITEM);

    public static final Supplier<Item> SCONCE_LEVER = make("supplementaries:sconce_lever", BuiltInRegistries.ITEM);
    public static final Supplier<Item> SCONCE = make("supplementaries:sconce", BuiltInRegistries.ITEM);
    public static final Supplier<Item> GLOW_INK_TORCH = make("torchesinwater:glow_ink_torch", BuiltInRegistries.ITEM);


    public static final Supplier<ParticleType<?>> SMALL_SOUL_FLAME = make("buzzier_bees:small_soul_fire_flame", BuiltInRegistries.PARTICLE_TYPE);
    public static final Supplier<ParticleType<?>> SMALL_ENDER_FLAME = make("endergetic:small_ender_fire_flame", BuiltInRegistries.PARTICLE_TYPE);
    public static final Supplier<ParticleType<?>> SMALL_CUPRIC_FLAME = make("caverns_and_chasms:small_cupric_fire_flame", BuiltInRegistries.PARTICLE_TYPE);
    public static final Supplier<ParticleType<?>> DYE_POOF = make("dye_depot:dye_poof", BuiltInRegistries.PARTICLE_TYPE);
    public static final Supplier<DataComponentType<?>> DISC_APPEARANCE = make("etched:disc_appearance", BuiltInRegistries.DATA_COMPONENT_TYPE);

    @Nullable
    public static Block getDyeBasket(DyeColor color) {
        return BuiltInRegistries.BLOCK.getOptional(ResourceLocation.parse("dye_depot:" + color.getName() + "_dye_basket")).orElse(null);
    }

    private static <T> Supplier<@Nullable T> make(String name, Registry<T> registry) {
        return Suppliers.memoize(() -> registry.getOptional(ResourceLocation.tryParse(name)).orElse(null));
    }

}
