# Port 1.2 — Minecraft 26.3

Initial release of the unofficial NeoForge port of Broglis Plants 1.2.

## Changes

- **NeoForge port:** Migrated the original Forge 1.20.1 mod to Minecraft 26.3, preserving the `broglisplants` mod ID, original content, recipes, sounds and animations.
- **Plants and gameplay:** Flytraps, sundews, pitfall plants, mandrakes, stinky flowers, sandbox trees, carved totems and giant lily pads retain their original behaviors.
- **Modded biomes:** Eight configurable biome tags extend plant generation to compatible swamp, jungle and spooky Overworld biomes without requiring a specific biome mod. The original vanilla habitats are preserved.
- **GeckoLib 5:** Adapted animations, models, entity and block-entity render states, particles and native item definitions to Minecraft 26.3.
- **World generation:** Updated configured features to the 26.3 registry and codecs. Native count, offset and air placements preserve the original flower patch distribution; modded vegetation substrates are supported.
- **Block interactions:** Preserved axe carving of sandbox logs and totems, and fuel values through native item components.
- **Client and server:** Adapted registries, entity data, block entities and gameplay interactions to the target version.

## Requirements

- **Minecraft:** 26.3 (exact version)
- **NeoForge:** 26.3.0.76 or newer for Minecraft 26.3
- **Java:** 25
- **GeckoLib:** [5.5.7](https://modrinth.com/mod/geckolib/version/2s1O42FX) or compatible newer 5.x (required)

## Credits

**Original mod:** Brogli (broglii), MIT License. **Unofficial NeoForge port:** MikiKox1.
