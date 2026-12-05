# ExtendedAE Plus 1.6.3, client pattern search filter

**CLIENT ONLY.** `extendedae_plus-1.6.3-searchfilter.jar` replaces the stock `extendedae_plus-1.6.3.jar`
in the client's `mods` folder. Do not put it on the server. The server keeps its own ExtendedAE Plus jar.

Built from stock 1.6.3, not from the server-only reloadfix jar.

## What it adds

A toggle on the ME Extended Pattern Access Terminal with two modes:

- "Only show pattern search results"
- "Show all patterns in a machine matching search results"

## What changed

`extendedae_plus-1.6.3-searchfilter.patch` is the source patch against stock 1.6.3. It touches three files:

- `config/ModConfig.java` (stores the toggle)
- `mixin/extendedae/client/gui/GuiExPatternTerminalMixin.java` (the terminal screen)
- `assets/extendedae_plus/lang/en_us.json` (toggle labels)

## Status

Verified working in game.

## Install

Replace the stock jar with this one on the client, then restart the game.
