# Village Society

A NeoForge mod that gives villagers a self-running society: families, repairs, villages that grow into fortified cities, guilds and contracts for villagers and players, and an RPG layer on top.

Built for **Minecraft 1.21.1 / NeoForge 21.1.268**, to run in *All of Create: The Singularity Protocol*. It must work on a dedicated server.

## Getting started

1. Install JDK 21 (Eclipse Temurin 21) and IntelliJ IDEA.
2. Open this folder in IntelliJ and let Gradle finish importing (first time: several minutes).
3. Run `gradlew runClient` to play, or `gradlew runServer` to test a dedicated server.
   - First server run: set `eula=true` in `run/eula.txt`, then run again.
4. `gradlew build` puts the jar in `build/libs/`.

Every push to GitHub also builds the jar: Actions tab, latest run, **villagesociety-jar**.

## Debug commands (operators)

- `/villagesociety version` shows which build is running.
- `/villagesociety scan [radius]` lists villagers by job, plus bells, beds and workstations nearby (default radius 48).

## Code layout

- `com.anthony.villagesociety` holds shared code that runs on client and server.
- `...client` holds code that only runs on a player's game. **Anything that draws to the screen goes here and only here**, or a dedicated server will crash.
- `...debug` holds the operator commands.

See `NOTES.md` for decisions and progress.
