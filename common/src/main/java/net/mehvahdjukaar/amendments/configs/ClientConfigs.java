package net.mehvahdjukaar.amendments.configs;

import net.mehvahdjukaar.amendments.Amendments;
import net.mehvahdjukaar.amendments.common.PendulumAnimation;
import net.mehvahdjukaar.amendments.integration.CompatHandler;
import net.mehvahdjukaar.moonlight.api.ModSharedVariables;
import net.mehvahdjukaar.moonlight.api.platform.configs.ConfigBuilder;
import net.mehvahdjukaar.moonlight.api.platform.configs.ConfigType;
import net.mehvahdjukaar.moonlight.api.platform.configs.ModConfigHolder;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodTypeRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class ClientConfigs {

    public static void init() {
    }

    public static final Supplier<Boolean> TOOLTIP_HINTS;

    public static final Supplier<Double> LILY_OFFSET;
    public static final Supplier<Boolean> BELL_CONNECTION;
    public static final Supplier<Boolean> COLORED_BREWING_STAND;
    public static final Supplier<Boolean> SWINGING_SIGNS;
    public static final Supplier<Boolean> SIGN_ATTACHMENT;
    public static final Supplier<PendulumAnimation.Config> HANGING_SIGN_CONFIG;
    public static final Supplier<Double> ITEM_SCALE;
    public static final Supplier<Boolean> POTION_TEXTURE;
    public static final Supplier<Boolean> JUKEBOX_MODEL;
    public static final Supplier<Boolean> JUKEBOX_SPIN;
    public static final Supplier<Vec3> JUKEBOX_SPIN_PIVOT;
    public static final Supplier<Boolean> TEXTURE_PACK_SUPPORT;
    public static final Supplier<GenMode> DYNAMIC_ASSETS_GEN_MODE;

    public static final Supplier<Boolean> FAST_LANTERNS;
    public static final Supplier<Boolean> LANTERN_HOLDING;
    public static final Supplier<Boolean> LANTERN_HOLDING_UP;
    public static final Supplier<Double> LANTERN_HOLDING_SIZE;
    public static final Supplier<PendulumAnimation.Config> WALL_LANTERN_CONFIG;

    public static final Supplier<Boolean> TORCH_HOLDING;
    public static final Supplier<Double> TORCH_HOLDING_SIZE;
    public static final Supplier<Boolean> TORCH_HOLDING_FLAME;

    public static final Supplier<Boolean> CANDLE_HOLDER_HOLDING;
    public static final Supplier<Double> CANDLE_HOLDING_SIZE;

    public static final Supplier<Boolean> HOLDING_ANIMATION_FIXED;
    public static final Supplier<Boolean> CAMPFIRE_SMOKE;
    public static final Supplier<Boolean> TRADE_BUTTONS;
    public static final Supplier<Boolean> NO_EXPERIMENTAL_WARNING;
    public static final Supplier<Boolean> SURFACE_SWIM_ANIMATION;
    public static final Supplier<Boolean> SURFACE_SWIM_LEG_SPLAY;
    public static final Supplier<Boolean> RAISE_HOTBAR;
    public static final Supplier<Double> HOTBAR_SLOT_ANIMATION_SPEED;
    public static final Supplier<Boolean> HOTBAR_SLOT_ANIMATION_WRAP;
    public static final Supplier<SelectionLayer> HOTBAR_SLOT_LAYER;

    public static final Supplier<Boolean> PIXEL_CONSISTENT_SIGNS;
    public static final Supplier<List<Block>> SIGN_BLACKLIST;

    public static final Supplier<Boolean> COLORED_ARROWS;
    public static final Supplier<Boolean> AXOLOTL_BUCKET_VARIANTS;
    public static final Supplier<Boolean> FAST_HOOKS;

    public static final Supplier<Boolean> FIREBALL_3D;
    public static final Supplier<Boolean> GHAST_FIREBALL_TRAIL;
    public static final Supplier<Boolean> DRAGON_BREATH_EMISSIBE;
    public static final Supplier<Boolean> DRAGON_FIREBALL_TRAIL;

    public static final Supplier<Boolean> SNOWBALL_3D;
    public static final Supplier<Boolean> EXTRA_PARTICLES;
    public static final Supplier<Boolean> SLIMEBALL_3D;
    public static final Supplier<Boolean> MUDBALL_3D;
    public static final Supplier<Boolean> CHARGES_TUMBLE;
    public static final Supplier<Boolean> PROJECTILE_TUMBLE;

    public static final Supplier<Double> BRIGHTEN_SIGN_TEXT_COLOR;

    private static float signColorMult = 1.2f;
    private static float hsScale = 1;

    public static final ModConfigHolder SPEC;


    static {
        ConfigBuilder builder = ConfigBuilder.create(Amendments.MOD_ID, ConfigType.CLIENT);


        builder.icon("minecraft:comparator").push("general");
        TOOLTIP_HINTS = builder.define("tooltip_hints", true);
        TEXTURE_PACK_SUPPORT = builder.comment("Makes dynamically generated assets depend on texture packs too and not just vanilla files")
                .affectsDynamicPacks()
                .define("texture_pack_support", false);
        DYNAMIC_ASSETS_GEN_MODE = builder.gameRestart()
                .define("dynamic_assets_generation_mode", GenMode.CACHED);

        builder.pop();

        builder.icon("minecraft:oak_sign").push("sign");
        PIXEL_CONSISTENT_SIGNS = builder.comment("Gives signs a pixel consistent model and texture. Also affects other mods. This also makes them use a Block Model, making them render much much much faster than as block entities")
                .affectsDynamicPacks()
                .define("pixel_consistent", true);
        BRIGHTEN_SIGN_TEXT_COLOR = builder.comment("A scalar multiplier that will be applied to sign text making it brighter, supposedly more legible")
                .defineSlider("text_color_multiplier", 1.2d, 0, 5);
        SIGN_BLACKLIST = builder.comment("A list of sign blocks that will NOT be affected by the pixel consistent sign setting")
                .gameRestart()
                .defineBlockList("sign_blacklist", List.of());
        builder.pop();

        builder.icon("minecraft:snowball").push("projectiles");

        SNOWBALL_3D = builder.comment("Makes snowballs render in 3D")
                .gameRestart()
                .define("snowball_3d", false);
        EXTRA_PARTICLES = builder.comment("Makes snowballs leave a trail of snowflakes and spawn more of them on hit")
                .define("extra_particles", true);
        SLIMEBALL_3D = CompatHandler.SUPPLEMENTARIES ? builder.comment("Makes slimeballs render in 3D (supplementaries only)")
                .gameRestart()
                .define("slimeball_3d", true) : () -> false;
        MUDBALL_3D = CompatHandler.ENVIRONMENTAL ? builder.comment("Makes Environmental mud balls render in 3D (environmental only)")
                .gameRestart()
                .define("mudball_3d", false) : () -> false;
        FIREBALL_3D = builder.comment("Makes ghast & blazes fireballs render in 3D")
                .gameRestart()
                .define("fireball_3d", true);
        GHAST_FIREBALL_TRAIL = builder.comment("Makes ghast & blazes fireballs leave a trail of particles when moving")
                .define("ghast_fireball_trail", true);
        DRAGON_FIREBALL_TRAIL = builder.comment("Makes dragon fireballs leave a trail of particles when moving")
                .define("dragon_fireball_trail", true);
        CHARGES_TUMBLE = builder.comment("Makes 3D charges tumble in the air when moving")
                .define("charges_tumble", true);
        PROJECTILE_TUMBLE = builder.comment("Makes 3D snowballs, slimeballs (supp compat) and mud balls (environmental compat) tumble in the air when moving")
                .define("projectiles_tumble", false);
        builder.icon("minecraft:dragon_breath").push("dragon_fireball");
        DRAGON_BREATH_EMISSIBE = builder.comment("Makes dragon's breath particles emissive to better match new visuals")
                .define("dragon_breath_emissive", true);

        builder.pop();

        builder.pop();


        builder.icon("minecraft:lily_pad").push("lily_pad");
        LILY_OFFSET = builder.comment("set to 0 tho have lilypads at the same exact position as vanilla." +
                        "negative numbers will place them in their own blockspace right below avoiding any clipping." +
                        "best of both worlds at default as its barely within its space")
                .define("y_offset", -0.25 / 16d - 0.001, -1, 1);
        builder.pop();

        builder.icon("minecraft:bell").push("bell");
        BELL_CONNECTION = builder.comment("Visually attach chains and ropes to bells")
                .define("chain_attachment", true);
        builder.pop();

        builder.icon("minecraft:brewing_stand").push("brewing_stand");
        COLORED_BREWING_STAND = builder.comment("Colors the brewing stand potion texture depending on the potions it's brewing.\n" +
                        "If using a resource pack add tint index from 0 to 3 to the 3 potion layers")
                .define("brewing_stand_colors", true);
        builder.pop();

        builder.icon("minecraft:arrow").push("arrows");
        //Keep?
        COLORED_ARROWS = builder.comment("Makes tipped arrows show their colors when loaded with a crossbow")
                .affectsDynamicPacks()
                .define("crossbows_colors", true);
        builder.pop();

        if (!CompatHandler.QUARK) {
            builder.icon("minecraft:axolotl_bucket").push("buckets");
            AXOLOTL_BUCKET_VARIANTS = builder.comment("Makes Axolotl buckets show the color of the axolotl inside")
                    .affectsDynamicPacks()
                    .define("axolotl_variants", true);
            builder.pop();
        } else {
            AXOLOTL_BUCKET_VARIANTS = () -> false;
        }

        builder.icon("minecraft:tripwire_hook").push("tripwire_hook");
        FAST_HOOKS = builder.comment("Makes hooks render faster using a block model instead of tile renderer. Cost is that animated and enchanted items will appear static")
                .define("fast_hooks", false);
        builder.pop();

        builder.icon("minecraft:oak_hanging_sign").push("hanging_sign");
        ITEM_SCALE = builder.comment("Scale of items on hanging signs (unit is in pixel they would occupy). Set to 8 to better match the pixels on the sign")
                .defineSlider("item_pixel_scale", 10d, 0, 32);
        SWINGING_SIGNS = builder.comment("Makes signs swing!")
                .define("swinging_signs", true);
        SIGN_ATTACHMENT = builder.comment("Signs have visual attachment to walls and fences")
                .affectsDynamicPacks()
                .define("sign_attachment", true);
        HANGING_SIGN_CONFIG = builder.defineObject("swing_physics",
                PendulumAnimation.Config::new,
                PendulumAnimation.Config.CODEC);
        builder.pop();

        builder.icon("minecraft:lantern").push("lantern");
        FAST_LANTERNS = builder.comment("Makes wall lantern use a simple block model instead of the animated tile entity renderer. This will make them render much faster but will also remove the animation" +
                        "Note that this option only affect lanterns close by as the one far away render as fast by default")
                .define("fast_lanterns", false);

        WALL_LANTERN_CONFIG = builder.defineObject("swing_physics",
                PendulumAnimation.Config::new,
                PendulumAnimation.Config.CODEC);
        LANTERN_HOLDING_SIZE = builder.comment("Size lanterns when held in hand")
                .defineSlider("lantern_item_size", 10 / 16d, 0, 2);
        LANTERN_HOLDING = builder.comment("Gives a special animation to lanterns when held in hand")
                .gameRestart()
                .define("lantern_item_holding", true);
        LANTERN_HOLDING_UP = builder.comment("Makes lantern holding animation have the arm angled more upwards. Looks better if you have dynamic lights on")
                .define("lantern_item_holding_up", false);
        builder.pop();

        builder.icon("minecraft:cauldron").push("cauldron");
        POTION_TEXTURE = builder.comment("Gives a unique texture to potion cauldrons")
                .define("potion_texture", true);
        builder.pop();

        builder.icon("minecraft:jukebox").push("jukebox");
        JUKEBOX_MODEL = builder.comment("Use the new jukebox model")
                .gameRestart()
                .define("new_model", true);
        JUKEBOX_SPIN = builder.comment("Makes jukebox disc spin while playing")
                .define("disc_spin", true);
        JUKEBOX_SPIN_PIVOT = builder.comment("Pivot point the disc spins around, in pixels from the block corner")
                .defineVec3("disc_spin_pivot", new Vec3(8, 15.25, 8), 0, 16);
        builder.pop();

        builder.icon("minecraft:bundle").push("misc");

        TORCH_HOLDING = builder.icon("minecraft:torch").comment("Gives a special animation to torches when held in hand")
                .gameRestart()
                .define("torch_item_holding", true);
        TORCH_HOLDING_SIZE = builder.comment("Size lanterns when held in hand")
                .defineSlider("torch_item_size", 1d, 0, 2);
        TORCH_HOLDING_FLAME = builder.comment("Renders a flame particle on top of held torches")
                .define("torch_item_flame", false);

        CANDLE_HOLDER_HOLDING = builder.icon("supplementaries:candle_holder").comment("Gives a special animation to supplementaries candle holders when held in hand")
                .gameRestart()
                .define("candle_holder_item_holding", true);
        CANDLE_HOLDING_SIZE = builder.comment("Size of candle holders when held in hand")
                .defineSlider("candle_holder_item_size", 10 / 16d, 0, 2);


        HOLDING_ANIMATION_FIXED = builder.icon("minecraft:lantern").comment("Makes Torch and Lantern holding animation be fixed, not changing with player facing")
                .define("fixed_holding_animations", false);

        CAMPFIRE_SMOKE = builder.icon("minecraft:campfire").comment("Prevents campfire smoke from rendering if there is a solid block above it")
                .define("campfire_smoke_through_blocks", false);

        TRADE_BUTTONS = builder.icon("minecraft:emerald").comment("Gives the villager trade buttons the same look loom and stonecutter buttons have")
                .define("villager_trade_buttons", true);

        NO_EXPERIMENTAL_WARNING = builder.icon("minecraft:command_block").comment("Shuts up the experimental settings warning screen")
                .define("disable_experimental_warning", true);

        builder.push("treading_water_swim");
        SURFACE_SWIM_ANIMATION = builder.icon("minecraft:water_bucket")
                .comment("Players and humanoid mobs move their arms and legs like swimming when upright in water")
                .mainFeature();
        SURFACE_SWIM_LEG_SPLAY = builder.comment("Spread legs a bit sideways while swimming upright")
                .define("leg_splay", false);
        builder.pop();

        builder.pop();

        builder.icon("minecraft:iron_sword").push("hotbar");
        builder.push("slot_animation");
        HOTBAR_SLOT_ANIMATION_SPEED = builder.comment("Makes the selected hotbar slot slide to its new position. Higher is faster, 0 for vanilla behavior")
                .defineSlider("speed", 2.5d, 0, 5);
        HOTBAR_SLOT_ANIMATION_WRAP = builder.comment("If the hotbar slot animation wraps around the edges")
                .define("wrap", true);
        HOTBAR_SLOT_LAYER = builder.comment("Draws the sliding selection in front of or behind the items. AUTO puts it behind when the selection texture has a background")
                .define("layer", SelectionLayer.AUTO);
        builder.pop();
        RAISE_HOTBAR = builder.comment("Raises the hotbar by 2 pixels. could have issues with mods that add hotbar stuff")
                .define("raise_bar", false);
        builder.pop();

        builder.onChange(ClientConfigs::onChange);
        SPEC = builder.build();
        SPEC.forceLoad();

        ModSharedVariables.registerDouble("color_multiplier", () -> (double) signColorMult);
    }

    private static void onChange() {
        signColorMult = (float) (double) BRIGHTEN_SIGN_TEXT_COLOR.get();
        hsScale = (float) (double) ITEM_SCALE.get();
    }

    public static float getSignColorMult() {
        return signColorMult;
    }

    public static float getItemPixelScale() {
        return hsScale;
    }

    public static boolean isPixelConsistentSign(BlockState state) {
        if (!PIXEL_CONSISTENT_SIGNS.get()) {
            return false;
        }
        return KNOWN_WOOD_SIGNS.contains(state.getBlock());
    }

    public static boolean hasCustomHangingSignRenderer() {
        return SIGN_ATTACHMENT.get() || SWINGING_SIGNS.get() || CommonConfigs.HANGING_SIGN_ITEM.get();
    }

    private static final Set<Block> KNOWN_WOOD_SIGNS = new HashSet<>();

    public static void setup() {
        for (WoodType w : WoodTypeRegistry.INSTANCE) {
            Block b = w.getBlockOfThis("sign");
            Block b1 = w.getBlockOfThis("wall_sign");
            if (b != null) KNOWN_WOOD_SIGNS.add(b);
            if (b1 != null) KNOWN_WOOD_SIGNS.add(b1);
        }
        KNOWN_WOOD_SIGNS.removeAll(SIGN_BLACKLIST.get());
    }


}

