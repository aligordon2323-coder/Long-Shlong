# Longer Water

Fabric mod for Minecraft Java 26.3. Water flows 10 blocks on flat ground instead of 7.
It still ends, and drains when you remove the source. Lava is unchanged.
No Fabric API needed. Install on the server and on every client.

## Build

GitHub builds it on every push: Actions tab, latest run, download `Artifacts`.
Use `longer-water-1.0.0.jar` (not the `-sources` one) and put it in your `mods` folder.

To change the distance, edit `EXTRA` in `LongerWater.java` (1 to 7).

Back up your world first.
