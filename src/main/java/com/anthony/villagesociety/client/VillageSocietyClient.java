package com.anthony.villagesociety.client;

import com.anthony.villagesociety.VillageSociety;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

/**
 * Loaded only on a player's game, never on a dedicated server.
 * Debug overlays, screens and anything else that draws goes under this package.
 */
@Mod(value = VillageSociety.MOD_ID, dist = Dist.CLIENT)
public class VillageSocietyClient {
    public VillageSocietyClient(IEventBus modEventBus, ModContainer modContainer) {
        VillageSociety.LOGGER.info("Village Society client setup");
    }
}
