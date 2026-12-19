package com.compat.neoforgehammer.hammer;

import com.compat.neoforgehammer.NeoForgeHammerMod;
import net.neoforged.fml.ModList;

/**
 * Resolves the active {@link HammerRecipeSource} at mod construction time.
 *
 * <p>The MI adapter class is referenced only by name through reflection, so this core class
 * never resolves an {@code aztech.*} type. If MI is absent, if the adapter was excluded from the
 * build (core-only build without a local MI jar), or if the adapter fails to link against the
 * installed MI version, the source silently degrades to {@link HammerRecipeSource#EMPTY}.</p>
 */
public final class HammerRecipeSources {
    private static final String MI_MODID = "modern_industrialization";
    private static final String MI_SOURCE_CLASS = "com.compat.neoforgehammer.compat.mi.MiHammerRecipeSource";

    private static volatile HammerRecipeSource active = HammerRecipeSource.EMPTY;

    private HammerRecipeSources() {
    }

    public static HammerRecipeSource get() {
        return active;
    }

    public static void init() {
        if (!ModList.get().isLoaded(MI_MODID)) {
            active = HammerRecipeSource.EMPTY;
            NeoForgeHammerMod.LOGGER.info("[{}] Modern Industrialization not installed; hammer recipe list stays empty (graceful fallback)", NeoForgeHammerMod.MODID);
            return;
        }
        try {
            Class<?> sourceClass = Class.forName(MI_SOURCE_CLASS);
            Object source = sourceClass.getMethod("create").invoke(null);
            if (source instanceof HammerRecipeSource hammerSource) {
                active = hammerSource;
                NeoForgeHammerMod.LOGGER.info("[{}] Modern Industrialization detected; using its forge_hammer recipes", NeoForgeHammerMod.MODID);
                return;
            }
            NeoForgeHammerMod.LOGGER.warn("[{}] MI adapter returned an unexpected type; hammer recipe list falls back to empty", NeoForgeHammerMod.MODID);
        } catch (Throwable t) {
            NeoForgeHammerMod.LOGGER.warn("[{}] Modern Industrialization is loaded but the MI hammer adapter is unavailable; hammer recipe list falls back to empty", NeoForgeHammerMod.MODID, t);
        }
        active = HammerRecipeSource.EMPTY;
    }
}
