# 762 Feature Roadmap

## Main menu
- Black background with a white dotted Bitcoin-style B graphic (original graphic).
- Center the standard Singleplayer / Multiplayer / Realms / Options / Quit controls.
- Show a configurable Discord username at the bottom.
- Add a character preview beside the menu.
- Multiplayer hover submenu with editable server entries, initially `donutsmp.net` and `mcpvp.club`.

## Character and item cosmetics
- Original Korblox-inspired leg cosmetic and Headless-inspired head cosmetic.
- Original CS2-inspired sword designs.
- Ledger hardware-wallet-inspired 3D held item: black body, small display, metallic trim and USB connector. It is a fictional cosmetic model, not a functional wallet.
- Hold-H character pickup interaction with a playful, non-damaging arm-flail animation.

## Client GUI
- Red/black theme, no large 762 wordmark inside the ClickGUI.
- Right Shift opens/closes the menu.
- Categories: Combat, Movement, Render, Player, World, Misc, HUD, Settings.

## Online activation (future work)
- Discord bot issues random activation codes via `/getkey`.
- A separate HTTPS license service validates codes; never embed a private server secret in the mod JAR.
- Add rate limits, one-time redemption, revocation, and clear privacy disclosures.
- Do not collect Minecraft or Discord passwords/tokens.

## Implementation status
Only the Fabric starter, ClickGUI shell, sample HUD preference toggles, and Actions build workflow are currently included. Items above are a design/implementation roadmap, not claims of existing functionality.
