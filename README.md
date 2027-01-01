# 762 Client — Fabric 1.21.11

This is a fresh starter project for the 762 client. It includes a red/black ClickGUI opened with Right Shift and a GitHub Actions workflow that builds the mod.

## Included in this starter
- Fabric client mod for Minecraft 1.21.11 / Java 21
- Right Shift menu key
- Red-and-black category GUI
- Starter HUD preference toggles
- GitHub Actions build workflow

## Planned design work (not implemented in this starter)
The following requested features still need implementation and testing: custom Minecraft title-screen layout and hover server submenu; player preview and hold-H pickup animation; original 3D Korblox/Headless-inspired cosmetics; original CS2-inspired sword models; Ledger hardware-wallet-inspired 3D held item; Discord account text in the menu; and a secure online Discord-issued activation service. The starter does not include copied Roblox/CS2/Larp assets, a Discord bot, a license server, or combat automation.

## Build on GitHub
1. Create a repository named `762-larp` (or another unused name).
2. Extract this ZIP on your computer.
3. In the extracted folder, select **all contents**, including the hidden `.github` folder. Do not upload the outer folder or the ZIP file itself.
4. Upload the contents to the repository root and commit to the `main` branch.
5. Open **Actions** and select **Build 762 Client**. Pushes to `main` also trigger a build.
6. Open the successful workflow run, scroll to **Artifacts**, and download `762-client-1.21.11`.
7. Extract the artifact ZIP. Put the `.jar` inside your `.minecraft/mods` folder. Use Fabric Loader for Minecraft 1.21.11 and install Fabric API matching 1.21.11.

## Local build
Requires Java 21 and Gradle 9.2.0 or newer. Run `gradle build`. The JAR is written to `build/libs/`.

## Important
A successful Gradle build only confirms that this starter compiles. It does not mean the planned cosmetics, title-screen redesign, pickup animation, Discord activation, or other unimplemented features are present yet.
