# 🐛 Cluttered 3.0.3 - Fabric 26.2.x Unofficial Port

This is an unofficial Fabric port of Cluttered 3.0.3 for Minecraft 26.2.x.

## 📦 Compatibility

- Minecraft: 26.2.x
- Minecraft metadata range: `~26.2` (`>=26.2 <26.3`)
- Fabric Loader: 0.19.3 or newer
- Fabric API: 0.154.0 or newer
- Java: 25
- Loader: Fabric only

This build is not a Forge jar and is not an official upstream release.

## 🧱 Included Artifacts

- `cluttered-3.0.3-26.2.x-0.1.2-fabric-unofficial.jar`
- `cluttered-3.0.3-26.2.x-0.1.2-fabric-unofficial-sources.jar`

## 🐛 Fixes

- Seven Cluttered bookshelf recipes no longer craft the vanilla bookshelf. The vanilla recipe is unchanged.
- Restored 34 recipes from the original mod that were missing in the Fabric port: outer corner counters, left and right door counters, and polaroid garlands.
- Cluttered saplings can be found again in dungeon, bonus, village house, mineshaft, and shipwreck supply chests, with the original mod's chances.
- Mushroom caps drop their saplings again, and Cluttered windows require Silk Touch again, as in the original mod.
- Cluttered mushroom saplings spread on grass blocks again.
- Tarrey Town planters accept plants again.
- The hand drill keeps a block's orientation when cycling variants.
- Lit shelf candles play their ambient sound again.

## 🧪 Testing Status

- `sh ./gradlew build` completed successfully against the 26.2 baseline.
- Automated server checks covered recipes, chest loot, block drops, planters, mushroom spreading, tree growth, the hand drill, beds, and signs.
- The jar was placed in `NetTestFabric/mods`.

## 📝 Notes

- Shader packs are not specially integrated. Light-emitting blocks use vanilla Minecraft light emission, so shader behavior depends on the shader pack/resource-pack setup.
- This release should be labeled clearly as an unofficial Fabric port if shared.
- The project declares GNU GPL 3.0 licensing. Include or link to the matching source code when distributing this build.

## 🙏 Credits

Cluttered was originally created by blake and YellowChuJelly. Huge thanks to the original creators and contributors for the mod, its art direction, assets, models, textures, and the work that made this unofficial port possible.

This repository is an unofficial compatibility port. All original Cluttered rights, authorship, branding, and licensing remain with their respective owners.
