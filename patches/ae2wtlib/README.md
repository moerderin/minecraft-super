# AE2 Wireless Terminal Library 15.3.3, client terminal tabs

**CLIENT ONLY.** `ae2wtlib-15.3.3-forge-tabs.jar` replaces the stock `ae2wtlib-15.3.3-forge.jar` in the
client's `mods` folder. The server keeps the stock ae2wtlib jar. Nothing needs to change on the server,
because the tabs use only the stock cycle packet.

## What it adds

Left-side tabs on the universal wireless terminal, one per installed terminal. Clicking a tab jumps
straight to that terminal.

## What changed

`ae2wtlib-tabs.patch` is the source patch against stock 15.3.3. It adds one file,
`src/main/java/de/mari_023/ae2wtlib/client/TerminalTabs.java`, and changes nothing else.

## Status

- Built, and installed on the author's client.
- The latest fix has not yet been checked in game. Treat the tab behaviour as untested after that fix.

## Install

Replace the stock jar with this one on the client, then restart the game.
