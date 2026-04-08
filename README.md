# Dungeons Perspective

A Minecraft Fabric mod that adds a top-down dungeon crawler camera perspective, perfect for creating that classic roguelike or dungeon crawler feel in Minecraft.

## Features

- **Top-Down Camera**: View your world from 20 blocks above, looking straight down
- **Toggle with F6**: Press F6 to instantly switch between normal and top-down view
- **/topdown Command**: Use the `/topdown` command for the same toggle functionality
- **Screen-Relative Movement**: In top-down mode, WASD moves your character relative to screen directions (W = up on screen, S = down, A = left, D = right)

## Screenshots

![Top-down aerial view](screenshot-1.png)

![World overview](screenshot-2.png)

![Action shot](screenshot-3.png)

## Requirements

- Minecraft 1.21.1
- Fabric Loader 0.16.0 or higher
- Fabric API

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) for Minecraft 1.21.1
2. Download [Fabric API](https://modrinth.com/mod/fabric-api) and place it in your `mods` folder
3. Download `dungeons-perspective-1.0.0.jar` from the releases and place it in your `mods` folder
4. Launch Minecraft with the Fabric profile

## Usage

1. Join a world
2. Press **F6** or type **/topdown** to toggle the top-down perspective
3. Use WASD to move - in top-down mode, movement is relative to the screen
4. Press F6 again to return to normal view

## Building from Source

```bash
git clone https://github.com/Simplifine-gamedev/dungeons-perspective.git
cd dungeons-perspective
./gradlew build
```

The built JAR will be in `build/libs/`.

## License

MIT License
