# Spear Animation Fix

Ever switched from a spear to a block mid-jab and watched the block finish the stab? This fixes that.

`Minecraft 26.3` · `Fabric Loader 0.20.1+` · `Java 25` · `Client-side`

The mod remembers which item started the jab. If you switch items halfway through, the new item skips the rest of that animation. It works in first and third person.

## Build it yourself

Use JDK 25 and run the Gradle wrapper from the project folder.

- Windows — `.\gradlew.bat build`
- macOS or Linux — `./gradlew build`

The JAR goes in `build/libs/`. Drop it into the `mods` folder of a Fabric 26.3 instance.

## Still seeing it?

Try the [quick checks](docs/manual-testing.md) in both camera views. If the animation still carries over, [open an issue](https://github.com/cxebbxd-blip/Spear-Animation-Fix/issues/new) with your Minecraft and Fabric Loader versions, what you switched to and which view you were in.

[MIT license](LICENSE)
