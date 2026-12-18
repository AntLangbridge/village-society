package com.anthony.villagesociety.debug;

import com.anthony.villagesociety.VillageSociety;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.PoiTypeTags;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.phys.AABB;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Operator-only debug commands. Server side, so they work on the dedicated server too.
 *
 *   /villagesociety version          which build is running
 *   /villagesociety scan [radius]    what vanilla thinks is around you: villagers by job, bells, beds, workstations
 *
 * scan is the starting point for M1: a settlement will be built from the same bells, beds and villagers.
 */
public final class DebugCommands {
    private static final int DEFAULT_RADIUS = 48;

    private DebugCommands() {}

    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal(VillageSociety.MOD_ID)
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("version").executes(ctx -> version(ctx.getSource())))
                .then(Commands.literal("scan")
                        .executes(ctx -> scan(ctx.getSource(), DEFAULT_RADIUS))
                        .then(Commands.argument("radius", IntegerArgumentType.integer(8, 256))
                                .executes(ctx -> scan(ctx.getSource(), IntegerArgumentType.getInteger(ctx, "radius"))))));
    }

    private static int version(CommandSourceStack source) {
        String version = ModList.get().getModContainerById(VillageSociety.MOD_ID)
                .map(c -> c.getModInfo().getVersion().toString())
                .orElse("unknown");
        source.sendSuccess(() -> Component.literal("Village Society " + version), false);
        return 1;
    }

    private static int scan(CommandSourceStack source, int radius) {
        ServerLevel level = source.getLevel();
        BlockPos centre = BlockPos.containing(source.getPosition());

        List<Villager> villagers = level.getEntitiesOfClass(Villager.class, new AABB(centre).inflate(radius));
        Map<String, Integer> byJob = new TreeMap<>();
        int babies = 0;
        for (Villager villager : villagers) {
            if (villager.isBaby()) {
                babies++;
                continue;
            }
            var key = BuiltInRegistries.VILLAGER_PROFESSION.getKey(villager.getVillagerData().getProfession());
            byJob.merge(key.getPath(), 1, Integer::sum);
        }

        // Points of interest only exist in loaded chunks, so a large radius can undercount.
        PoiManager pois = level.getPoiManager();
        long bells = pois.getCountInRange(type -> type.is(PoiTypes.MEETING), centre, radius, PoiManager.Occupancy.ANY);
        long beds = pois.getCountInRange(type -> type.is(PoiTypes.HOME), centre, radius, PoiManager.Occupancy.ANY);
        long claimedBeds = pois.getCountInRange(type -> type.is(PoiTypes.HOME), centre, radius, PoiManager.Occupancy.IS_OCCUPIED);
        long workstations = pois.getCountInRange(type -> type.is(PoiTypeTags.ACQUIRABLE_JOB_SITE), centre, radius, PoiManager.Occupancy.ANY);

        final int babyCount = babies;
        source.sendSuccess(() -> Component.literal(
                "Within " + radius + " blocks: " + villagers.size() + " villagers (" + babyCount + " children)"), false);
        source.sendSuccess(() -> Component.literal("Jobs: " + (byJob.isEmpty() ? "none" : byJob.toString())), false);
        source.sendSuccess(() -> Component.literal(
                "Bells: " + bells + "   Beds: " + beds + " (" + claimedBeds + " claimed)   Workstations: " + workstations), false);
        return villagers.size();
    }
}
