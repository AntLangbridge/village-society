package com.anthony.villagesociety;

import com.anthony.villagesociety.debug.DebugCommands;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

/**
 * Entry point. Runs on both the player's game and a dedicated server.
 *
 * Rule for this project: nothing in this package, or any package except
 * {@code client}, may touch screen-drawing classes (Minecraft, Screen, render
 * code). A dedicated server crashes if it loads them.
 */
@Mod(VillageSociety.MOD_ID)
public class VillageSociety {
    public static final String MOD_ID = "villagesociety";
    public static final Logger LOGGER = LogUtils.getLogger();

    public VillageSociety(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Village Society loading");

        // Game events (commands, ticks, entities) go on the NeoForge bus.
        // Mod-loading events (registries, config) go on modEventBus.
        NeoForge.EVENT_BUS.addListener(DebugCommands::register);
    }
}
