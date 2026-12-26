# 🚀 Cluttered 3.0.3 - Fabric 26.3.x Unofficial Port

This is an unofficial Fabric port of Cluttered 3.0.3 for Minecraft 26.3.x.

## 📦 Compatibility

- Minecraft: 26.3.x
- Minecraft metadata range: `~26.3` (`>=26.3 <26.4`)
- Fabric Loader: 0.20.1 or newer
- Fabric API: 0.170.0 or newer
- Java: 25
- Loader: Fabric only

This build is not a Forge jar and is not an official upstream release.

## 🧱 Included Artifacts

- `cluttered-3.0.3-26.3.x-0.1.0-fabric-unofficial.jar`
- `cluttered-3.0.3-26.3.x-0.1.0-fabric-unofficial-sources.jar`

## 🚀 Port Changes

- Updated the baseline to Minecraft 26.3, Fabric Loader 0.20.1, Fabric API 0.170.0+26.3, Loom 1.20.2, and Gradle 9.9.4.
- Migrated loot tables, recipe advancements, tree features, and wandering trader trades to the 26.3 data formats.
- Moved composting, fuel, and log stripping to the 26.3 item components and Fabric's item API.
- Adapted Cluttered beds to the new vanilla bed logic, including sleeping height, occupied state, respawn point, and wake-up position.
- Adapted signs and their text editors to the 26.3 sign API.

## 🐛 Fixes

- Seven Cluttered bookshelf recipes no longer craft the vanilla bookshelf. The vanilla recipe is unchanged.
- Restored 34 recipes from the original mod that were missing in the Fabric port: outer corner counters, left and right door counters, and polaroid garlands.
- Cluttered saplings can be found again in dungeon, bonus, village house, mineshaft, and shipwreck supply chests, with the original mod's chances.
- Mushroom caps drop their saplings again, and Cluttered windows require Silk Touch again, as in the original mod.
- Cluttered mushroom saplings spread on grass blocks again.
- Tarrey Town planters accept plants again.
- The hand drill keeps a block's orientation when cycling variants, and no longer breaks the vanilla straw bed.
- Lit shelf candles play their ambient sound again.

## 🧪 Testing Status

- `sh ./gradlew build` completed successfully against the 26.3 baseline.
- Automated server checks passed for beds, saplings, signs, fuel, composting, log stripping, loot tables, recipes, and advancements.
- An automated client check rendered every Cluttered block without missing textures and opened both sign editors.
- Automated checks also covered tree growth, sapling drops, the hand drill, block lighting with and without shaders, and opening real structure chests in-game.
- The jar was placed in `TestFabric263/mods`.

## 📝 Notes

- Shader packs are not specially integrated. Light-emitting blocks use vanilla Minecraft light emission, so shader behavior depends on the shader pack/resource-pack setup.
- This release should be labeled clearly as an unofficial Fabric port if shared.
- The project declares GNU GPL 3.0 licensing. Include or link to the matching source code when distributing this build.

## 🙏 Credits

Cluttered was originally created by blake and YellowChuJelly. Huge thanks to the original creators and contributors for the mod, its art direction, assets, models, textures, and the work that made this unofficial port possible.

This repository is an unofficial compatibility port. All original Cluttered rights, authorship, branding, and licensing remain with their respective owners.
