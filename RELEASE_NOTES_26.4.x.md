# 🐛 Cluttered 3.0.3 - Fabric 26.4.x Unofficial Port

This is an unofficial Fabric port of Cluttered 3.0.3 for Minecraft 26.4.x.

## 📦 Compatibility

- Minecraft: 26.4.x
- Minecraft metadata range: `~26.4` (`>=26.4 <26.5`)
- Fabric Loader: 0.20.1 or newer
- Fabric API: 0.169.4 or newer
- Java: 25
- Loader: Fabric only

This build is not a Forge jar and is not an official upstream release.

## 🧱 Included Artifacts

- `cluttered-3.0.3-26.4.x-0.1.2-fabric-unofficial.jar`
- `cluttered-3.0.3-26.4.x-0.1.2-fabric-unofficial-sources.jar`

## 🐛 Fixes

- Sitting on a Cluttered chair no longer makes the player rubberband or get stuck. You can dismount normally again, without having to reconnect.

There are no content changes since 0.1.1.

## 🧪 Testing Status

- `sh ./gradlew build` completed successfully against the 26.4.1 baseline.
- The same released jar was tested in-game on Minecraft 26.4 with Fabric API 0.169.4+26.4 and on 26.4.1 with 0.170.1+26.4.1.
- On both versions, sitting and dismounting worked in singleplayer and on a dedicated server, and dismounting worked after reconnecting to a singleplayer world.
- The jar was placed in `TestFabric264/mods`.

## 📝 Notes

- Shader packs are not specially integrated. Light-emitting blocks use vanilla Minecraft light emission, so shader behavior depends on the shader pack/resource-pack setup.
- This release should be labeled clearly as an unofficial Fabric port if shared.
- The project declares GNU GPL 3.0 licensing. Include or link to the matching source code when distributing this build.

## 🙏 Credits

Cluttered was originally created by blake and YellowChuJelly. Huge thanks to the original creators and contributors for the mod, its art direction, assets, models, textures, and the work that made this unofficial port possible.

This repository is an unofficial compatibility port. All original Cluttered rights, authorship, branding, and licensing remain with their respective owners.
