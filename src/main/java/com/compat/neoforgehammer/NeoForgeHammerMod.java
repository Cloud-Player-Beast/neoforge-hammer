package com.compat.neoforgehammer;

import com.compat.neoforgehammer.hammer.HammerRegistry;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/**
 * NeoForge Hammer — standalone port of the NeoForge Hammer from StaTech Companion Mod (stcm) 1.0.7,
 * the companion mod for StaTech Industry 2. Original author: TheStaticVoid. Port: Cloud-Player-Beast.
 */
@Mod(NeoForgeHammerMod.MODID)
public class NeoForgeHammerMod {
    /** Mod id / resource namespace. Must be a legal mod id (lowercase, digits, underscore). */
    public static final String MODID = "neoforge_hammer";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NeoForgeHammerMod(IEventBus modEventBus) {
        HammerRegistry.register(modEventBus);
        LOGGER.info("[{}] NeoForge Hammer loaded (independent port from StaTech Companion Mod 1.0.7)", MODID);
    }
}
