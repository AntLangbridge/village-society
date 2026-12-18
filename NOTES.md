# Project notes (paste at the start of each session)

## Target
- Minecraft 1.21.1, NeoForge 21.1.268, Java 21, ModDevGradle.
- Goes into buddy's pack: All of Create: The Singularity Protocol (v1.5.2 as of 2026-12-19, Create + GregTech CEu, KubeJS, FTB Quests).
- The pack runs on a dedicated server (G-Portal), so the mod must be server-safe.
- Mod id `villagesociety`, package `com.anthony.villagesociety`. The mod id must never change (saved worlds depend on it).

## Decisions
- Keep the vanilla `Villager` entity and replace its decision-making (Brain activities). This keeps Trading Floor, Jade, JEI and map mods working.
- Buddy is fine with villager behaviour changing in his pack.
- Client-only code lives only in the `client` package (`@Mod(dist = Dist.CLIENT)`).
- Tunables (contracts, rewards, settlement tiers) go in datapack JSON and config, not hard-coded, so buddy can rebalance from KubeJS.
- Test every milestone in a copy of the full pack before moving on.

## Known overlaps to check
Trading Floor (villagers on depots), Smarter Farmers (farmer AI), Integrated Villages (structures), Open Parties and Claims (no building in claims), Personality.

## Milestones
M0 Foundations → M1 Settlement core → M2 Villager decisions → M3 Blueprints & repair (release 1) → M4 Economy → M5 Family & population → M6 Growth & fortification (release 2) → M7 Off-screen sim → M8 Guilds & contracts (release 3) → M9 RPG layer → M10 Hardening.
Board: https://claude.ai/artifact/WTZHii4FkfkkmiFUFNpyw8

## Status
- M0 DONE (2026-12-19): builds, runClient/runServer split confirmed in logs, jar loads in the v1.5.2 pack ("All of Create - Test Mod" CurseForge profile = folder "All of Create The Singularity Protocol (1)") and /villagesociety scan works.

## Next
- Optional: /villagesociety goto (teleport to nearest village bell).
- M1: settlement object (anchored on a bell), saved with the world, `/villagesociety settlement info`.
