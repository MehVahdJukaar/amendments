package net.mehvahdjukaar.amendments.configs;

import net.mehvahdjukaar.amendments.Amendments;
import net.mehvahdjukaar.amendments.common.entity.FallingLanternEntity;
import net.mehvahdjukaar.moonlight.api.platform.configs.ConfigBuilder;
import net.mehvahdjukaar.moonlight.api.platform.configs.ConfigType;
import net.mehvahdjukaar.moonlight.api.platform.configs.ModConfigHolder;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.mehvahdjukaar.moonlight.api.util.codec.CodecUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class CommonConfigs {


    public enum MixingMode {
        OFF, ONLY_BOILING, ON
    }

    public enum PickupHands {
        OFF, OFFHAND, BOTH, MAIN_HAND
    }

    public static final Supplier<Boolean> HANGING_SIGN_ITEM;

    public static final Supplier<Boolean> LIQUID_CAULDRON;
    public static final Supplier<Boolean> CONNECT_TO_FENCES;
    public static final Supplier<Boolean> LAVA_LAYERS;
    public static final Supplier<MixingMode> POTION_MIXING;
    public static final Supplier<Integer> POTION_MIXING_LIMIT;
    public static final Supplier<Map<MobEffect, MobEffect>> INVERSE_POTIONS;
    public static final Supplier<Boolean> DYE_WATER;
    public static final Supplier<Boolean> CAULDRON_HAND_CRAFTING;
    public static final Supplier<Boolean> CAULDRON_IN_WORLD_CRAFTING;
    public static final Supplier<Integer> DYE_RECIPES_PER_LAYER;
    public static final Supplier<Integer> POTION_RECIPES_PER_LAYER;
    //TODO: more cauldron configs

    public static final Supplier<Boolean> TOOL_HOOK;

    public static final Supplier<Boolean> CARPETED_STAIRS;
    public static final Supplier<Boolean> CARPETED_SLABS;

    public static final Supplier<Boolean> DOUBLE_CAKES;
    public static final Supplier<Boolean> DIRECTIONAL_CAKE;

    public static final Supplier<Boolean> SKULL_PILES;
    public static final Supplier<Boolean> SKULL_CANDLES;
    public static final Supplier<Boolean> SKULL_CANDLES_MULTIPLE;

    public static final Supplier<Boolean> HANGING_POT;

    public static final Supplier<Boolean> WALL_LANTERN;
    public static final Supplier<Boolean> WALL_LANTERN_HIGH_PRIORITY;
    public static final Supplier<FallingLanternEntity.FallMode> FALLING_LANTERNS;

    public static final Supplier<Boolean> CEILING_BANNERS;

    public static final Supplier<Boolean> BELL_CHAIN_RINGING;
    public static final Supplier<Integer> BELL_CHAIN_LENGTH;

    public static final Supplier<Boolean> DYE_BLOCKS;

    public static final Supplier<Boolean> LILY_PADS_ON;
    public static final Supplier<Boolean> BUBBLE_COLUMN_GRATES;
    public static final Supplier<Boolean> LECTERN_STUFF;

    public static final Supplier<PickupHands> HELD_CONTAINER_PICKUP;
    public static final Supplier<Boolean> HELD_CONTAINER_PICKUP_SOUND;

    public static final Supplier<Boolean> TORCH_FIRE;
    public static final Supplier<Boolean> TORCH_FIRE_OFFHAND;
    public static final Supplier<Integer> TORCH_FIRE_DURATION;

    public static final Supplier<Boolean> FIRE_CHARGE_GRAVITY;
    public static final Supplier<Boolean> DRAGON_CHARGE;
    public static final Supplier<Boolean> DEFLECT_FIRE_CHARGES;
    public static final Supplier<Boolean> THROWABLE_FIRE_CHARGES;
    public static final Supplier<Boolean> FIRE_CHARGE_DISPENSER;
    public static final Supplier<Boolean> FIREBALL_EXPLOSION;
    public static final Supplier<Integer> CHARGES_COOLDOWN;

    public static final Supplier<Integer> SNOWBALL_FREEZE;

    public static final Supplier<Boolean> PASSENGER_NO_SUFFOCATION;
    public static final Supplier<Boolean> PETS_FOLLOW_TELEPORTS;
    public static final Supplier<Boolean> SMART_PICKUP_PERSISTENCE;
    public static final Supplier<Integer> PICKUP_PERSISTENCE_TIME;
    public static final Supplier<Boolean> SURFACE_SWIMMING;
    public static final Supplier<Boolean> SURFACE_AUTO_FLOAT;
    public static final Supplier<Boolean> WATER_JUMP_NEEDS_DEPTH;

    public static final Supplier<Boolean> FENCES_TO_WALLS_AND_BARS;
    public static final Supplier<Boolean> WOODEN_TO_NETHER_FENCES;
    public static final Supplier<Boolean> WALL_SIGN_CONNECTIONS;

    public static final ModConfigHolder SPEC;

    static {
        ConfigBuilder builder = ConfigBuilder.create(Amendments.MOD_ID, ConfigType.COMMON_SYNCED);

        builder.icon("minecraft:lectern").push("lectern");
        LECTERN_STUFF = builder.comment("Improved lectern screen allowing to edit font of a book while on it")
                .feature("improved_screen");
        builder.pop();

        builder.icon("minecraft:fire_charge").push("fireball");
        CHARGES_COOLDOWN = builder.comment("Cooldown for fire & dragon charges in ticks")
                .defineSlider("thrown_cooldown", 10, 0, 1000);
        DRAGON_CHARGE = builder.comment("Adds dragons charge item")
                .worldReload()
                .feature("dragon_charge");
        FIRE_CHARGE_GRAVITY = builder.comment("Makes fire & dragon charges have gravity")
                .define("gravity", true);
        DEFLECT_FIRE_CHARGES = builder.comment("Makes fire charges deflectable by punching")
                .define("deflectable", false);
        THROWABLE_FIRE_CHARGES = builder.comment("Allows throwing fire & dragon charges")
                .worldReload()
                .define("fire_charges_throwable", true);
        FIRE_CHARGE_DISPENSER = builder.comment("Makes dispensers shoot fire charges (the ones with gravity added by the mod) instead of blaze charges. Technically a breaking changes as it could break existing contraptions while allowing for new ones")
                .worldReload()
                .define("fire_charges_dispenser_behavior", true);
        FIREBALL_EXPLOSION = builder.comment("Improves ghast & fire charges fireballs by giving them a unique explosion particles and set on fire on hit")
                .define("improved_explosions", true);

        builder.pop();

        builder.icon("minecraft:snowball").push("snowball");
        SNOWBALL_FREEZE = builder.comment("Allows snowballs to freeze entities on hit. Config is for how many ticks it will freeze")
                .defineSlider("freeze_ticks", 35, 0, 1000);
        builder.pop();

        builder.icon("minecraft:oak_hanging_sign").push("hanging_signs");
        HANGING_SIGN_ITEM = builder.comment("Allows placing items on hanging signs")
                .feature("items_on_signs");
        builder.pop();

        builder.icon("minecraft:cauldron").push("cauldron");
        LIQUID_CAULDRON = builder.comment("Enables enhanced cauldron")
                .feature("enhanced_cauldron");
        CAULDRON_HAND_CRAFTING = builder.comment("Allows crafting items using cauldrons by clicking on them")
                .define("hand_crafting", true);
        CAULDRON_IN_WORLD_CRAFTING = builder.comment("Allows crafting items using cauldrons by throwing items in them")
                .define("in_world_crafting", true);
        DYE_WATER = builder.comment("Allows dying cauldron water bedrock style and mixing them too")
                .worldReload()
                .define("dye_water", true);
        DYE_RECIPES_PER_LAYER = builder.comment("Max amount of items that 1 cauldron layer can recolor." +
                        "This is a multiplier on top of vanilla crafting recipe amount")
                .defineSlider("dye_recipes_per_layer", 4, 1, 64);
        POTION_RECIPES_PER_LAYER = builder.comment("Max amount of items that 1 cauldron layer can craft with potions." +
                        "This is a multiplier on top of vanilla crafting recipe amount")
                .defineSlider("potion_recipes_per_layer", 2, 1, 64);
        POTION_MIXING = builder.comment("Allows mixin potions in cauldrons")
                .define("potions_mixing", MixingMode.ON);
        POTION_MIXING_LIMIT = builder.comment("Max amount of effects allowed in a mixed potion")
                .defineSlider("potion_mixing_limit", 8, 1, 64);
        INVERSE_POTIONS = builder.comment("Map of potion ids to their inverse ids. Used for potion mixing")
                .defineObject("inverse_potions", CommonConfigs::getInverseEffects,
                        CodecUtils.optionalMapCodec(BuiltInRegistries.MOB_EFFECT.byNameCodec(),
                                BuiltInRegistries.MOB_EFFECT.byNameCodec()));

        CONNECT_TO_FENCES = builder.comment("Makes cauldrons connect to fences")
                .define("connect_to_fences", true);
        LAVA_LAYERS = builder.comment("Makes it so a dripstone drop only increments a cauldron by 1 layer(buttle) instead of a full bottle, making it just like a water cauldron")
                .define("consistent_lava_layers", false);
        builder.pop();

        builder.icon("minecraft:tripwire_hook").push("tripwire_hook");
        TOOL_HOOK = builder.comment("Allows placing tools on tripwire hooks")
                .feature("tool_hook");
        builder.pop();

        builder.icon("minecraft:white_carpet").push("carpets");
        CARPETED_STAIRS = builder.comment("Allows you to place carpets on stairs")
                .define("carpeted_stairs", true);
        CARPETED_SLABS = builder.comment("Allows you to place carpets on slabs")
                .define("carpeted_slabs", true);
        builder.pop();

        builder.icon("minecraft:cake").push("cake");
        DOUBLE_CAKES = builder.comment("Allows you to place a cake on top of another")
                .affectsDynamicPacks()
                .define("double_cake", true);
        DIRECTIONAL_CAKE = builder.comment("Allows eating a cake from every side")
                .define("directional_cake", true);
        builder.pop();

        builder.icon("minecraft:skeleton_skull").push("mob_head");
        SKULL_PILES = builder.comment("Allows you to place two mob heads on top of each other")
                .define("skull_piles", true);
        SKULL_CANDLES = builder.comment("Allows candles to be placed on top of skulls")
                .define("skull_candles", true);
        SKULL_CANDLES_MULTIPLE = builder.comment("Allows placing more than one candle ontop of each skull")
                .define("multiple_candles", true);
        builder.pop();

        builder.icon("minecraft:flower_pot").push("flower_pot");
        HANGING_POT = builder.comment("allows you to place hanging flower pots. Works with any modded pot too")
                .gameRestart()
                .feature("hanging_pot");
        builder.pop();

        builder.icon("minecraft:lantern").push("lantern");
        WALL_LANTERN = builder.comment("Allow wall lanterns placement")
                .gameRestart()
                .affectsDynamicPacks()
                .feature("wall_lanterns");

        WALL_LANTERN_HIGH_PRIORITY = builder.comment("Gives high priority to wall lantern placement. Enable to override other wall lanterns placements, disable if it causes issues with other mods that use lower priority block click events")
                .define("high_priority", true);

        FALLING_LANTERNS = builder.comment("Allows ceiling lanterns to fall if their support is broken." +
                        "Additionally if they fall from high enough they will break creating a fire where they land")
                .define("falling_lanterns", FallingLanternEntity.FallMode.ON);
        builder.pop();

        builder.icon("minecraft:bell").push("bell");
        BELL_CHAIN_RINGING = builder.comment("Ring a bell by clicking on a chain that's connected to it")
                .feature("chain_ringing");
        BELL_CHAIN_LENGTH = builder.comment("Max chain length that allows a bell to ring")
                .defineSlider("chain_length", 16, 0, 256);
        builder.pop();

        builder.icon("minecraft:white_banner").push("banners");
        CEILING_BANNERS = builder.comment("Allow banners to be placed on ceilings")
                .gameRestart()
                .feature("ceiling_banners");
        builder.pop();


        builder.icon("minecraft:oak_fence").push("connections");
        FENCES_TO_WALLS_AND_BARS = builder.comment("Makes fences connect to walls, panes and iron bars")
                .define("fences_to_walls_and_bars", true);
        WOODEN_TO_NETHER_FENCES = builder.comment("Makes wooden fences connect to nether brick fences")
                .define("wooden_to_nether_fences", true);
        WALL_SIGN_CONNECTIONS = builder.comment("Makes fences, walls, panes and bars connect to wall signs attached to them")
                .define("wall_signs", true);
        builder.pop();

        builder.icon("minecraft:bundle").push("misc");

        DYE_BLOCKS = builder.icon("minecraft:red_dye").comment("Allows dying blocks by right clicking them with dye")
                .define("dye_blocks", true);

        PASSENGER_NO_SUFFOCATION = builder.icon("minecraft:minecart").comment("Prevents entities from taking suffocation damage while riding another entity")
                .define("passenger_no_suffocation", false);

        PETS_FOLLOW_TELEPORTS = builder.icon("minecraft:bone").comment("Following pets teleport with you instantly when you teleport or go through a portal. Enderpearls will also keep you on your mount")
                .define("pets_follow_teleports", true);

        builder.push("smart_pickup_persistence");
        SMART_PICKUP_PERSISTENCE = builder.icon("minecraft:zombie_head")
                .comment("Mobs that pick up items stay for a while instead of forever. Tags amendments:persistent_on_pickup (entities) and amendments:keeps_mob_persistent (items) keep the vanilla behavior")
                .mainFeature();
        PICKUP_PERSISTENCE_TIME = builder.comment("Seconds a loaded mob can't despawn for after picking something up")
                .defineSlider("timer", 600, 0, 36000);
        builder.pop();


        builder.push("treading_water_swim")
                .icon("minecraft:water_bucket");
        SURFACE_SWIMMING = builder
                .comment("Holding jump in water keeps players at the surface with their head out instead of bobbing up and down")
                .define("surface_swimming", true);
        SURFACE_AUTO_FLOAT = builder.comment("Float at the surface automatically, without holding jump. Sneak to dive")
                .define("surface_auto_float", false);
        WATER_JUMP_NEEDS_DEPTH = builder.comment("Makes players able to only push themselves up in water when they deep enough in water up to their chest or next to a ledge")
                .define("water_jump_needs_depth", true);

        builder.pop();

        builder.icon("minecraft:shulker_box").push("container_pickup");
        HELD_CONTAINER_PICKUP = builder.comment("Makes oicked up items go straight into a container held in your offhand (like bundle or shulker). Tag amendments:held_pickup_blacklist")
                .define("held_container_pickup", PickupHands.OFFHAND);
        HELD_CONTAINER_PICKUP_SOUND = builder
                .define("pickup_sound", true);
        builder.pop();

        builder.icon("minecraft:torch").push("torch");

        TORCH_FIRE = builder.comment("Allows torches to set entities on fire")
                .feature("torch_fire");
        TORCH_FIRE_OFFHAND = builder.comment("Allows torches to set entities on fire when held in offhand given you are attacking with a sword")
                .define("torch_fire_offhand", false);
        TORCH_FIRE_DURATION = builder.comment("Duration of the on fire effect applied by torches. In seconds")
                .defineSlider("torch_fire_duration", 2, 1, 60);

        builder.pop();

        builder.icon("minecraft:lily_pad").push("lily_pad");
        LILY_PADS_ON = builder.comment("Allows lilypads to have any block placed ontop")
                .feature("better_lilypads");
        builder.pop();

        builder.icon("minecraft:copper_grate").push("bubble_column");
        BUBBLE_COLUMN_GRATES = builder.comment("Makes bubble columns to extend up through grate like blocks (amendments:bubble_column_passable tag)")
                .feature("bubble_column_grates");
        builder.pop();

        SPEC = builder.build();
        SPEC.forceLoad();
    }

    private static Map<MobEffect, MobEffect> getInverseEffects() {
        Map<MobEffect, MobEffect> map = new HashMap<>();
        map.put(MobEffects.DIG_SPEED.value(), MobEffects.DIG_SLOWDOWN.value());
        map.put(MobEffects.DIG_SLOWDOWN.value(), MobEffects.DIG_SPEED.value());
        map.put(MobEffects.MOVEMENT_SPEED.value(), MobEffects.MOVEMENT_SLOWDOWN.value());
        map.put(MobEffects.MOVEMENT_SLOWDOWN.value(), MobEffects.MOVEMENT_SPEED.value());
        map.put(MobEffects.DAMAGE_BOOST.value(), MobEffects.WEAKNESS.value());
        map.put(MobEffects.WEAKNESS.value(), MobEffects.DAMAGE_BOOST.value());
        map.put(MobEffects.HARM.value(), MobEffects.HEAL.value());
        map.put(MobEffects.HEAL.value(), MobEffects.HARM.value());
        map.put(MobEffects.LUCK.value(), MobEffects.UNLUCK.value());
        map.put(MobEffects.UNLUCK.value(), MobEffects.LUCK.value());
        return map;
    }

    public static void init() {

    }

    public static boolean isFlagOn(String s) {
        if (s.equals("dye_water")) {
            return DYE_WATER.get();
        }
        if (s.equals("dragon_charge")) {
            return DRAGON_CHARGE.get();
        }
        return false;
    }
}
