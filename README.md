# Broglis Plants 1.2 — NeoForge (Unofficial Port)

Discover unusual plants in Minecraft, from snapping flytraps and carnivorous pitfall plants to mandrakes, giant lily pads and thorn-covered sandbox trees.

**Original creator:** [Brogli (broglii)](https://www.curseforge.com/minecraft/mc-mods/broglis-plants) · **Unofficial NeoForge port:** MikiKox1 · **License:** [MIT](LICENSE)

## Downloads and requirements

| Minecraft | Version | Minimum NeoForge | Java | Minimum GeckoLib | Links |
| --- | --- | --- | --- | --- | --- |
| **1.21.1** | **1.2** | 21.1.150 | 21 | 4.9.6 | [Source](https://github.com/MikiKox1/broglis-plants-neoforge-port/tree/minecraft/1.21.1) · [Release](https://github.com/MikiKox1/broglis-plants-neoforge-port/releases/tag/v1.2-mc1.21.1-neoforge) |
| **26.1.2** | **1.2** | 26.1.2.100 | 25 | 5.5.3 | [Source](https://github.com/MikiKox1/broglis-plants-neoforge-port/tree/minecraft/26.1.2) · [Release](https://github.com/MikiKox1/broglis-plants-neoforge-port/releases/tag/v1.2-mc26.1.2-neoforge) |
| **26.3** | **1.2** | 26.3.0.76 | 25 | 5.5.7 | [Source](https://github.com/MikiKox1/broglis-plants-neoforge-port/tree/minecraft/26.3) · [Release](https://github.com/MikiKox1/broglis-plants-neoforge-port/releases/tag/v1.2-mc26.3-neoforge) |
| **26.4.1** | **1.2** | 26.4.1.0-beta | 25 | 5.6 | [Source](https://github.com/MikiKox1/broglis-plants-neoforge-port/tree/minecraft/26.4.1) · [Release](https://github.com/MikiKox1/broglis-plants-neoforge-port/releases/tag/v1.2-mc26.4.1-neoforge) |

Install GeckoLib 4.x for Minecraft 1.21.1 or 5.x for Minecraft 26.x, matching your NeoForge version. Do not combine this port with the original Forge mod.

## Content

- Flytraps snap at nearby creatures; sticky sundews slow them down.
- Feed pitfall plants meat to receive a bone.
- Uprooted mandrakes scream when nearby creatures approach.
- Stinky flowers release nauseating spores.
- Sandbox trees have poisonous thorns and explosive seed pods; strip their logs to carve totems.
- Giant lily pads grow to full size when they reach the surface and have enough space.

## Compatibility

The original mod ID and content are preserved. Compatible modded Overworld biomes can generate plants through eight configurable habitat tags, while vegetation support follows the target Minecraft and NeoForge substrate APIs. No additional biome mod is required. World generation applies to new chunks.

## Changelogs

[1.21.1](CHANGELOG-1.21.1.md) · [26.1.2](CHANGELOG-26.1.2.md) · [26.3](CHANGELOG-26.3.md) · [26.4.1](CHANGELOG-26.4.1.md)

## Build from source

This branch targets Minecraft **1.21.1**. Use **Java 21** and run:

```sh
./gradlew build
```

On Windows use `gradlew.bat build`. The output is in `build/libs/`.

## Credits

Brogli created the original mod and assets. The unofficial NeoForge port is maintained by MikiKox1.

Original mod: [CurseForge](https://www.curseforge.com/minecraft/mc-mods/broglis-plants) · [Modrinth](https://modrinth.com/mod/broglis-plants).

See [LICENSE](LICENSE), [NOTICE](NOTICE) and [SOURCE_PROVENANCE.md](SOURCE_PROVENANCE.md).
