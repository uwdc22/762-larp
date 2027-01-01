# 762 Client — Minecraft 1.21.11

A fresh Fabric client project with a red-and-black utility menu. The menu opens with **Right Shift**. The current starter build includes a working screen layout and sample HUD preference toggles; it does not implement combat automation or a Discord key server.

## Build on GitHub

1. Create a new empty GitHub repository.
2. Upload the contents of this folder (not the outer folder itself).
3. Open **Actions** and select **Build 762 Client**.
4. Run the workflow, or push to `main` to trigger it automatically.
5. When it finishes, open the workflow run and download the artifact named `762-client-1.21.11`.
6. Put the JAR from the downloaded ZIP into your `.minecraft/mods` folder. Install Fabric Loader for Minecraft 1.21.11 and Fabric API too.

## Local build

Requires Java 21 and Gradle 9.2.0 or newer. Run `gradle build`. The JAR is written to `build/libs/`.
