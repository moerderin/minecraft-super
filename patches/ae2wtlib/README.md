# AE2 Wireless Terminal Library 15.3.3, client terminal tabs

**CLIENT ONLY.** `ae2wtlib-15.3.3-forge-tabs.jar` replaces the stock `ae2wtlib-15.3.3-forge.jar` in the
client's `mods` folder. The server keeps the stock ae2wtlib jar. Nothing needs to change on the server,
because the tabs use only the stock cycle packet. ExtendedAE stays stock on the client.

SHA-256 of `ae2wtlib-15.3.3-forge-tabs.jar`:

    c5afd7467d8ade37495493609f43e6a75a41c387c77fa86d55ab3cd66c7c9bd4

## What it adds

- Tabs are real toolbar buttons at the very top of AE2's left toolbar. There is one per installed
  terminal, with an icon and a name tooltip. The active terminal has a white outline.
- The old "Open next Terminal" button stays.
- The three terminals (Crafting, Pattern Encoding, ExtendedAE Extended Pattern Access) share one window
  position. Their size follows AE2's Terminal Style setting.

## What changed

`ae2wtlib-tabs.patch` is the source patch against stock 15.3.3. It adds `client/TerminalTabs.java` and
`client/TerminalSizing.java`, adds client-only mixins (`ExPatternRowsMixin`, `ItemTerminalRowsMixin`,
`ScreenPositionMixin`), and registers them in `ae2wtlib.mixins.json`.

## Status

- Earlier versions were checked in game by the user.
- This latest version (SHA-256 `c5afd746...`, tabs at the top of the toolbar) is verified in game by the
  user on 2026-12-05. The tabs stay put.

## Install

Replace the stock jar with this one on the client, then restart the game. To check whether an install
is current, compare its SHA-256 with the hash above.
