# AE2 Wireless Terminal Library 15.3.3, client terminal tabs

**CLIENT ONLY.** `ae2wtlib-15.3.3-forge-tabs.jar` replaces the stock `ae2wtlib-15.3.3-forge.jar` in the
client's `mods` folder. The server keeps the stock ae2wtlib jar. Nothing needs to change on the server,
because the tabs and the JEI "+" use only the stock cycle packet. ExtendedAE stays stock on the client.

SHA-256 of `ae2wtlib-15.3.3-forge-tabs.jar`:

    610d10ea22acf8d4ac6396b34e569a85bbb89343fa3d06e741b6aee5998d57fc

## What it adds

- Tabs are real toolbar buttons at the very top of AE2's left toolbar. There is one per installed
  terminal, with an icon and a name tooltip. The active terminal has a white outline.
- The old "Open next Terminal" button stays.
- The three terminals (Crafting, Pattern Encoding, ExtendedAE Extended Pattern Access) share one window
  position. Their size follows AE2's Terminal Style setting.
- JEI "+" on recipes opened from the universal terminal's Crafting Terminal and Extended Pattern Access
  terminal. Clicking it switches to the Pattern Encoding Terminal and fills in the recipe (crafting or
  processing). On the Crafting Terminal, Shift+click "+" on a crafting-table recipe fills the crafting
  grid the old way (AE2's own handler). The tooltip explains this.

## What changed

`ae2wtlib-tabs.patch` is the source patch against stock 15.3.3. It adds `client/TerminalTabs.java`,
`client/TerminalSizing.java` and `client/PatternEncodeRequest.java`, and `reijei/JEIPlugin.java` and
`reijei/EncodeInPatternTerminalTransfer.java` for the JEI "+". It adds client-only mixins
(`ExPatternRowsMixin`, `ItemTerminalRowsMixin`, `ScreenPositionMixin`), registers them in
`ae2wtlib.mixins.json`, and adds the tooltip text to `lang/en_us.json`.

## Status

- Earlier versions were checked in game by the user.
- Tabs (SHA-256 `610d10ea...`, which includes the tabs verified on 2026-12-05) are verified in game.
- The JEI "+" feature is installed on the author's client but not yet tested in game.

## Install

Replace the stock jar with this one on the client, then restart the game. To check whether an install
is current, compare its SHA-256 with the hash above.
