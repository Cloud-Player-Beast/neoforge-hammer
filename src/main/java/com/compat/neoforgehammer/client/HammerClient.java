package com.compat.neoforgehammer.client;

import com.compat.neoforgehammer.NeoForgeHammerMod;
import com.compat.neoforgehammer.hammer.HammerRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = NeoForgeHammerMod.MODID, value = Dist.CLIENT)
public final class HammerClient {

    private HammerClient() {
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(HammerRegistry.MENU.get(), NeoForgeHammerScreen::new);
    }
}
