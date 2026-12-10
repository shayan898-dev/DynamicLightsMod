# Dynamic Lights Mod

A Minecraft Forge mod that adds dynamic lighting to items held in both main hand and off-hand.

## Features

- **Dynamic Lighting**: Items that emit light (torches, lanterns, glowstone, etc.) will illuminate the area around you when held
- **Off-hand Support**: Works with items in both main hand and off-hand slots
- **Multiplayer Compatible**: See dynamic lights from other players (configurable)
- **Configurable**: Adjust update interval, max distance, and enable/disable features
- **Vanilla Items**: Supports all vanilla light-emitting items including:
  - Torches (regular, soul, redstone)
  - Lanterns (regular, soul)
  - Glowstone, Sea Lanterns, Shroomlights
  - Jack o'Lanterns, Glow Lichen
  - Candles (all colors)
  - Amethyst Clusters/Buds
  - Froglights (all variants)
  - End Rods
  - Any light-emitting block item

## Requirements

- Minecraft 1.21.1
- Forge 66.0.2

## Quick Install (No Building Required)

**Download the latest built JAR from GitHub Actions:**

1. Go to your repository → **Actions** tab
2. Click the latest successful workflow run
3. Scroll down to **Artifacts** → Download `DynamicLights-Mod`
4. Extract and place `DynamicLights-1.0.0.jar` in your mods folder:
   ```
   %appdata%\.minecraft\mods\
   ```

## Configuration

The mod creates a config file at `config/dynamiclights-common.toml`:

```toml
[dynamiclights.general]
# Enable dynamic lights mod
enableDynamicLights = true

# Enable dynamic lights from off-hand slot
enableOffHandLights = true

# Show dynamic lights from other players in multiplayer
enableOtherPlayersLights = true

# Maximum distance (in blocks) for dynamic light to render
maxLightDistance = 32

# Enable dynamic lights for all light-emitting block items
enableBlockItems = true

# How often to update dynamic lights (in ticks)
updateInterval = 2
```

## Building from Source

### Option 1: GitHub Actions (Automatic - Recommended)
1. Push this repo to GitHub
2. Go to **Actions** tab → Enable workflows
3. Push to main branch or create a tag
4. Download JAR from workflow artifacts

### Option 2: Local Build
1. Download Forge 1.21.1 MDK from https://files.minecraftforge.net
2. Extract and run `gradlew.bat genVSCodeRuns`
3. Copy this mod source into the MDK folder
4. Run `gradlew.bat build`
5. JAR in `build/libs/`

## License

MIT License - Feel free to use in modpacks!