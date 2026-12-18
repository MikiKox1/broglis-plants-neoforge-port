# Changelog — Minecraft 1.21.1 (NeoForge)

## 1.2

Initial release.

- **NeoForge port:** Migrated the original Forge 1.20.1 mod to Minecraft 1.21.1, preserving the `broglisplants` mod ID, original content, recipes, sounds and animations.
- **Plants and gameplay:** Flytraps, sundews, pitfall plants, mandrakes, stinky flowers, sandbox trees, carved totems and giant lily pads retain their original behaviors.
- **Modded biomes:** Eight configurable biome tags extend plant generation to compatible swamp, jungle and spooky Overworld biomes without requiring a specific biome mod. The original vanilla habitats are preserved.
- **GeckoLib 4:** Adapted animated plants, entities and block entities to the 1.21.1 NeoForge rendering API.
- **World generation:** Uses native 1.21.1 feature placement and biome modifiers; supports modded soils tagged as dirt or exposed through NeoForge's plant-support hook.
- **Client and server:** Adapted registries, entity data, block entities and gameplay interactions to the target version.

### Requirements

- **Minecraft:** 1.21.1 (exact version)
- **NeoForge:** 21.1.150 or newer for Minecraft 1.21.1
- **Java:** 21
- **GeckoLib:** [4.9.6](https://modrinth.com/mod/geckolib/version/k7D9pAsm) or compatible newer 4.x (required)

### Credits

**Original mod:** Brogli (broglii), MIT License. **Unofficial NeoForge port:** MikiKox1.

[Release 1.2](https://github.com/MikiKox1/broglis-plants-neoforge-port/releases/tag/v1.2-mc1.21.1-neoforge)
