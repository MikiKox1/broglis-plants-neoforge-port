# Changelog — Minecraft 26.3 (NeoForge)

## 1.2

Initial release.

- Ported Broglis Plants 1.2 from Forge 1.20.1 to Minecraft 26.3 on NeoForge, keeping the `broglisplants` mod ID, content, recipes, sounds and animations.
- Kept the original behavior of flytraps, sundews, pitfall plants, mandrakes, stinky flowers, sandbox trees, carved totems and giant lily pads.
- Added eight configurable habitat tags for compatible modded swamp, jungle and spooky Overworld biomes. Vanilla habitats are unchanged and no biome mod is required.
- Adapted animations, models, entity and block entity rendering, particles and item definitions to GeckoLib 5 and Minecraft 26.3.
- Updated configured features for the 26.3 registry and codecs. Native count, offset and air placements preserve flower patch distribution and support modded soils.
- Kept axe carving of sandbox logs and totems, and fuel values through native item components.
- Adapted registries, entity data, block entities and gameplay interactions for client and server.

### Requirements

- **Minecraft:** 26.3 (exact version)
- **NeoForge:** 26.3.0.76 or newer for Minecraft 26.3
- **Java:** 25
- **GeckoLib:** [5.5.7](https://modrinth.com/mod/geckolib/version/2s1O42FX) or compatible newer 5.x (required)

### Credits

**Original mod:** Brogli (broglii), MIT License. **Unofficial NeoForge port:** MikiKox1.

[Release 1.2](https://github.com/MikiKox1/broglis-plants-neoforge-port/releases/tag/v1.2-mc26.3-neoforge)
