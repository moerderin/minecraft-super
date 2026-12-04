# Applied Enhancements 1.1.2, client crafting tree fix

`appliedenhancements-1.1.2-forge-treefix.jar` is the stock 1.1.2 jar (Forge 1.20.1) with two mixins
turned off. It goes in the client's `mods` folder in place of the stock jar. The server keeps the stock jar.

## The crash

Pressing the crafting tree button (from AE2 Crafting Tree, `ae2ct` 1.20.1-1.1.1) on AE2's craft confirm
screen closes the game:

    InvalidInjectionException: 'static' modifier of handler method does not match target in
    com/neuvillette/ae2ct/gui/CraftingTreeWidget::appliedenhancements$attachExactTotals

Applied Enhancements injects a static method into the tree widget's constructor, which Mixin rejects.

## What changed

Only `appliedenhancements.mixins.json` differs from the stock jar. These two entries are removed:

- `Ae2CraftingTreeWidgetMixin` (the one that crashes)
- `Ae2CraftingTreeHelperMixin` (only uses data the first one supplies)

The tree then shows `ae2ct`'s own amounts. Applied Enhancements' exact display of huge amounts is lost
in the tree only; its other features are unchanged.

`ae2ct` itself is still needed on both client and server.

Tested in game on 2026-12-04 (Project Infinity, Forge 47.4.28): the tree opened from the craft confirm
screen for an Iron Jetpacks Basic Coil and showed item tooltips, with no crash.

## Origin and licence

- Mod: Applied Enhancements, by HibikiShino, https://github.com/AyaYumi/AppliedEnhancements
- Licence: MIT. The licence file is still inside the jar.
