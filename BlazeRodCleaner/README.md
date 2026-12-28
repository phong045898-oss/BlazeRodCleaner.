# Blaze Rod Cleaner (Minecraft Java 1.21.11)

A small **client-side Fabric mod**. It continuously scans the player's main inventory and drops Blaze Rod stacks only.

## What it does

- Checks the player's 27 storage slots and 9 hotbar slots (PlayerInventory indices 0-35).
- When it finds `minecraft:blaze_rod`, it performs the vanilla `THROW` slot action with button `1`.
- This is the equivalent of **Ctrl + Q / Drop Stack**: the entire Blaze Rod stack in that slot is dropped.
- It processes one matching stack per client tick, then scans again. Multiple Blaze Rod stacks are all handled.
- It does not target armor, the offhand, crafting slots, container inventories (such as chests), or any item other than Blaze Rod.

## Requirements

- Minecraft Java Edition **1.21.11**
- Java **21**
- Fabric Loader (the project is set to `0.20.1`)
- Fabric API `0.141.7+1.21.11`
- Gradle **9.2 or newer** (Loom 1.14 requires Gradle 9.2+)

## Build the mod

1. Install JDK 21.
2. Install Gradle 9.2 or newer and make sure `gradle --version` works in Command Prompt/PowerShell.
3. Open a terminal in this project folder (the folder containing `build.gradle`).
4. Run:

   **Windows:**
   ```bat
   gradle build
   ```

   **macOS / Linux:**
   ```bash
   gradle build
   ```

5. The built mod will be at:
   `build/libs/blaze-rod-cleaner-1.0.0.jar`

The first build needs internet access so Gradle can download Minecraft, Yarn mappings, Fabric Loader, and Fabric API dependencies.

## Install

1. Install Fabric for Minecraft 1.21.11.
2. Download/install Fabric API for Minecraft 1.21.11.
3. Put `blaze-rod-cleaner-1.0.0.jar` and the Fabric API JAR into the Minecraft `mods` folder.
4. Start the game using the Fabric 1.21.11 profile.

This mod is client-side, so it is installed in the Minecraft client. No separate server-side mod is required for its inventory click action.

## Important behavior

The mod starts working automatically after joining a world/server. It has no toggle key. Any Blaze Rod stack found in the player's main inventory will be dropped automatically. Keep Blaze Rods out of the main inventory when you do not want them dropped.
