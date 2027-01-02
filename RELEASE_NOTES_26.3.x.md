# 🐛 Cluttered 3.0.3 - Fabric 26.3.x Unofficial Port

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

- `cluttered-3.0.3-26.3.x-0.1.1-fabric-unofficial.jar`
- `cluttered-3.0.3-26.3.x-0.1.1-fabric-unofficial-sources.jar`

## 🐛 Fixes

- Sitting on a Cluttered chair no longer makes the player rubberband or get stuck. You can dismount normally again, without having to reconnect.

There are no content changes since 0.1.0.

## 🧪 Testing Status

- `sh ./gradlew build` completed successfully against the 26.3 baseline.
- The same released jar was tested in-game on Minecraft 26.3 with Fabric API 0.170.0+26.3.
- Sitting and dismounting worked in singleplayer and on a dedicated server, and dismounting worked after reconnecting to a singleplayer world.
- The jar was placed in `TestFabric263/mods`.

## 📝 Notes

- Shader packs are not specially integrated. Light-emitting blocks use vanilla Minecraft light emission, so shader behavior depends on the shader pack/resource-pack setup.
- This release should be labeled clearly as an unofficial Fabric port if shared.
- The project declares GNU GPL 3.0 licensing. Include or link to the matching source code when distributing this build.

## 🙏 Credits

Cluttered was originally created by blake and YellowChuJelly. Huge thanks to the original creators and contributors for the mod, its art direction, assets, models, textures, and the work that made this unofficial port possible.

This repository is an unofficial compatibility port. All original Cluttered rights, authorship, branding, and licensing remain with their respective owners.
