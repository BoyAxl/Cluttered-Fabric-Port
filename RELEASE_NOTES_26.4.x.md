# 🚀 Cluttered 3.0.3 - Fabric 26.4.x Unofficial Port

This is an unofficial Fabric port of Cluttered 3.0.3 for Minecraft 26.4.x.

## 📦 Compatibility

- Minecraft: 26.4.x
- Minecraft metadata range: `~26.4` (`>=26.4 <26.5`)
- Fabric Loader: 0.20.1 or newer
- Fabric API: 0.170.0 or newer
- Java: 25
- Loader: Fabric only

This build is not a Forge jar and is not an official upstream release.

## 🧱 Included Artifacts

- `cluttered-3.0.3-26.4.x-0.1.0-fabric-unofficial.jar`
- `cluttered-3.0.3-26.4.x-0.1.0-fabric-unofficial-sources.jar`

## ✨ Highlights

- Updated the baseline to Minecraft 26.4.1, Fabric Loader 0.20.1, Fabric API 0.170.1+26.4.1, Loom 1.20.2, and Gradle 9.9.4.
- Migrated block sounds, map colors, and wood types to the 26.4 APIs.
- Adapted tree growers, leaves, fluids, and client renderer registration to 26.4.
- Record players and the radio enter the new playlist mode when placed under a chest, like the vanilla jukebox.
- Includes all the content and fixes from the 26.3.x port.

## 🐛 Fixes

- Moved the eight Tarrey Town planters to a new base model, since Minecraft 26.4 removed the previous one.

## 🧪 Testing Status

- `sh ./gradlew build` completed successfully against the 26.4.1 baseline.
- 26 automated server checks passed on both 26.4 and 26.4.1, covering recipes, loot tables, beds, tree growth, sapling sources, planters, the hand drill, and record players.
- Automated client checks on 26.4.1 covered block lighting and animations with and without Complementary Reimagined, planters, shelf candle sounds, chairs, and editing 30 signs.
- Turning Complementary Reimagined on and off five times in a row with the game open did not crash.
- The jar was placed in `TestFabric264/mods`, and that instance started without errors in its log.

## 📝 Notes

- Shader packs are not specially integrated. Light-emitting blocks use vanilla Minecraft light emission, so shader behavior depends on the shader pack/resource-pack setup.
- This release should be labeled clearly as an unofficial Fabric port if shared.
- The project declares GNU GPL 3.0 licensing. Include or link to the matching source code when distributing this build.

## 🙏 Credits

Cluttered was originally created by blake and YellowChuJelly. Huge thanks to the original creators and contributors for the mod, its art direction, assets, models, textures, and the work that made this unofficial port possible.

This repository is an unofficial compatibility port. All original Cluttered rights, authorship, branding, and licensing remain with their respective owners.
