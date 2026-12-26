# Kusanagi Sword (Forge 1.20.1)

A Minecraft Java Edition Forge mod that adds the supplied Blockbench Kusanagi sword model and texture as an item in its own creative tab.

## Item stats

- Attack damage modifier: +1.0
- Attack speed: 1.0 total (the standard player base speed is 4.0, so the item applies -3.0)
- Stack size: 1

## Build

Requires Java 17 and Gradle 8.1.1 or newer.

```powershell
gradle build
```

The compiled mod jar will be created in `build\libs`. Copy that jar into the Minecraft instance's `mods` folder. The instance must use Minecraft 1.20.1 and Forge 47.x.

## Model

The OBJ mesh and MTL use the texture extracted from the supplied `.bbmodel` file. The OBJ loader is provided by Forge.