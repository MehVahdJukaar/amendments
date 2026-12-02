package net.mehvahdjukaar.amendments.integration;

import net.mehvahdjukaar.amendments.Amendments;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;

public class CompatHandler {

    public static final boolean FARMERS_DELIGHT;
    public static final boolean SUPPLEMENTARIES = PlatHelper.isModLoaded("supplementaries");
    public static final boolean SUPPSQUARED = PlatHelper.isModLoaded("suppsquared");
    public static final boolean QUARK = PlatHelper.isModLoaded("quark");
    public static final boolean TORCHSLAB = PlatHelper.isModLoaded("torch_slab");
    public static final boolean BUZZIER_BEES = PlatHelper.isModLoaded("buzzier_bees");
    public static final boolean SHIMMER = PlatHelper.isModLoaded("shimmer");
    public static final boolean SOUL_FIRED = PlatHelper.isModLoaded("soul_fire_d") && false; //TODO: add back
    public static final boolean CAVE_ENHANCEMENTS = PlatHelper.isModLoaded("cave_enhancements");
    public static final boolean FLAN = PlatHelper.isModLoaded("flan");
    public static final boolean BLUEPRINT = PlatHelper.isModLoaded("blueprint");
    public static final boolean CONFIGURED = PlatHelper.isModLoaded("configured");
    public static final boolean ALEX_CAVES = PlatHelper.isModLoaded("alexscaves");
    public static final boolean RATS = PlatHelper.isModLoaded("rats");
    public static final boolean THIN_AIR = PlatHelper.isModLoaded("thinair");
    public static final boolean CAVERNS_AND_CHASMS = PlatHelper.isModLoaded("caverns_and_chasms");
    public static final boolean FLYWHEEL = PlatHelper.isModLoaded("flywheel") && false;
    public static final boolean ENVIRONMENTAL = PlatHelper.isModLoaded("environmental");
    public static final boolean POLYTONE = PlatHelper.isModLoaded("polytone");
    public static final boolean SHADOW_DROP = PlatHelper.isModLoaded("shadowdrop");
    public static final boolean DYE_DEPOT = PlatHelper.isModLoaded("dye_depot");

    static {
        boolean fd = false;
        if (PlatHelper.isModLoaded("farmersdelight")) {
            try {
                Class.forName("vectorwing.farmersdelight.FarmersDelight");
                fd = true;
            } catch (Exception e) {
                Amendments.LOGGER.error("Farmers Delight Refabricated is not installed. Disabling Farmers Delight Module");
            }
        }
        FARMERS_DELIGHT = fd;
    }


}

