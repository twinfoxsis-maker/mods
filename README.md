# Scythecraft

A small Fabric mod for **Minecraft Java Edition 1.20.1**. It adds one straightforward iron-tier scythe: no elements, spells, special abilities, or extra combat effects.

## First release

- Item ID: `scythecraft:scythe`
- Display name: **Коса** (Russian) / **Scythe** (English)
- Custom 32×32 pixel texture
- Handheld item model
- Crafting recipe using two iron ingots and two sticks
- Iron-tier durability and repair material
- Added to the Combat creative tab
- Tagged as a sword so ordinary sword enchantments can apply

## Build

Requirements:
- JDK 17
- Internet access for the first dependency download

Run locally:

- Windows: double-click `build.bat`
- macOS/Linux: run `./build.sh`

The mod JAR is written to `build/libs/scythecraft-1.0.0.jar`.

## Install

1. Install Fabric Loader for Minecraft 1.20.1.
2. Install Fabric API for Minecraft 1.20.1.
3. Put `scythecraft-1.0.0.jar` into your `.minecraft/mods` folder.
4. Launch the Fabric 1.20.1 profile.

## Automatic builds

Every push to `main` runs the GitHub Actions build workflow. On success, download the **Scythecraft mod JAR** from the workflow run's Artifacts section.

The workflow builds the actual mod JAR; it does not upload source archives as a substitute.

## Project structure

- `src/main/java` — mod registration and item class
- `src/main/resources/assets/scythecraft` — item model, texture, icon, and translations
- `src/main/resources/data/scythecraft/recipes` — crafting recipe
- `.github/workflows/build.yml` — CI build and artifact upload

