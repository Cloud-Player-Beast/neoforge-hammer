package com.compat.neoforgehammer.hammer;

import com.compat.neoforgehammer.NeoForgeHammerMod;
import com.compat.neoforgehammer.compat.mi.MiHammerRecipeSource;

/**
 * Holds the active {@link HammerRecipeSource}. Modern Industrialization (2.5+) is a hard
 * prerequisite and is wired directly at compile time: there is no mod detection, reflection,
 * or empty fallback. The recipe source always reads MI's {@code forge_hammer} recipe type.
 */
public final class HammerRecipeSources {
    private static volatile HammerRecipeSource active;

    private HammerRecipeSources() {
    }

    public static HammerRecipeSource get() {
        return active;
    }

    public static void init() {
        active = MiHammerRecipeSource.create();
        NeoForgeHammerMod.LOGGER.info("[{}] Using required Modern Industrialization forge_hammer recipes", NeoForgeHammerMod.MODID);
    }
}
