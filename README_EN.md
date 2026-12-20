# NeoForge Hammer

A standalone mod for Minecraft 1.21.1 and NeoForge 21.1.x (mod ID `neoforge_hammer`, current version 0.1.1).

It turns Modern Industrialization's forge hammer recipes into a single block you can right-click to interact with — the **NeoForge Hammer**. No multiblock, no power or fluid hookup: place the hammer, put in your materials and a forging tool, pick a recipe, and take the finished item out.

## Features

- **Right-click to open the hammer screen**: one material input slot, one tool slot, one output slot, plus your own inventory and hotbar.
- **Works from Modern Industrialization forge hammer recipes**: the screen lists what the current materials can make, up to 4 columns by 3 rows. Hover to preview the result and click an icon to select that recipe.
- **Costs are settled when you take the result**: removing the output consumes the matching materials in one go and uses up tool durability as the recipe requires. If the tool breaks in the process, a sound plays and the slot is cleared. Recipes that do not need a tool simply produce their result.
- **Tool slot**: accepts Modern Industrialization forging tools only.
- **Convert to and from the Modern Industrialization forge hammer**: in a crafting table, `modern_industrialization:forge_hammer` and `neoforge_hammer:neoforge_hammer` are interchangeable one-for-one with shapeless recipes.
- **Dedicated creative tab**: a "NeoForge Hammer" tab holds the hammer.
- The block can be mined with a pickaxe; a stone pickaxe or better is required. Breaking it drops the items stored inside.

## Requirements

| Item | Requirement |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.x |
| Java | 21 |
| Modern Industrialization | **Required**, version 2.5 or higher |
| Installation side | Client and server; single-player needs the client only |

Modern Industrialization is a required dependency: without it, or with a version below 2.5, this mod will not load. This mod does not install Modern Industrialization for you and does not include any of its files.

## Installation

1. Prepare Minecraft 1.21.1, NeoForge 21.1.x and Java 21 on both client and server.
2. Install Modern Industrialization 2.5 or higher.
3. Put `neoforge_hammer-0.1.1.jar` into the `mods/` folder on the client and the server.
4. Launch the game and pick it up from the "NeoForge Hammer" creative tab, or convert a Modern Industrialization forge hammer into it in a crafting table.

## Source and license

NeoForge Hammer is an independent, unofficial port of the hammer of the same name from **StaTech Companion Mod**, the companion mod for the **StaTech Industry 2** modpack. Original author: **TheStaticVoid**. The hammer in the original mod is largely derived from the forge hammer implementation in Modern Industrialization (MIT license, copyright Azercoco, Technici4n and contributors). Port and adaptation: Cloud-Player-Beast.

This mod is not affiliated with the original author or the StaTech Industry 2 modpack team, and has not been reviewed or endorsed by them. It is released under the **MIT license**, keeping upstream copyright and license notices; see [LICENSE](LICENSE) and [THIRD_PARTY_NOTICES](THIRD_PARTY_NOTICES).

## Building

Building requires Java 21; the Gradle launcher scripts are included in the repository. Before compiling, you must supply your own Modern Industrialization jar as a compile input; see [libs/README.md](libs/README.md) for how to place it and what is required. Third-party jars are not distributed with this repository.

## Version notes

See [CHANGELOG.md](CHANGELOG.md). 中文说明：[README.md](README.md).
