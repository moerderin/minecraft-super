# Instructions for agents

## Sending changes upstream

For the upstream repos under `selbereth` (`mc-bridge`, `ae-all-pattern`): don't open a pull request. When
asked to send changes upstream, push straight to the branch listed in [README.md](README.md):

    git subtree push --prefix=<name> <url> main

Every push to `main` of `mc-bridge` publishes a public release.

`ae2-status-ui` is not under `selbereth`: it is the `moerderin/ae2-status-ui` repo (branch `dev`, see
[README.md](README.md)), and its `main` is protected, so the rule above does not cover it.

## "Give me the latest update"

When a player says this, do the following:

1. `git pull` `main` of `selbereth/minecraft-super` in the local clone. Clone it first if it is missing.
2. Read the "Patched mods" table in [README.md](README.md) and each `patches/<mod>/README.md`.
3. Check that Minecraft is closed. If it is open, ask the player to close it and stop until they do.
4. For every CLIENT patch, in the instance's `mods\` folder:
   - Move the stock jar that the patch replaces into a dated backup folder next to `mods\`.
   - Copy the patched jar into `mods\`.
   - Skip it if a jar with the same SHA-256 is already there.
5. Never install a server-only patch on a client. Put server patches on the server only, and only when the player asks.
6. Report which subtree projects (`mc-bridge`, `ae-all-pattern`, `ae2-status-ui`) changed since the last pull. Do not build or install them unless asked.
7. Tell the player what was installed, and how to roll back (copy the backed-up stock jar into `mods\` and remove the patched one).
