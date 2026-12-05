# Instructions for agents

## Sending changes upstream

For the upstream repos under `selbereth` (`mc-bridge`, `ae-all-pattern`): don't open a pull request. When
asked to send changes upstream, push straight to the branch listed in [README.md](README.md):

    git subtree push --prefix=<name> <url> main

Every push to `main` of `mc-bridge` publishes a public release.

`ae2-status-ui` is not under `selbereth`: it is the `moerderin/ae2-status-ui` repo (branch `dev`, see
[README.md](README.md)), and its `main` is protected, so the rule above does not cover it.

## "Give me the latest update"

When a player says this, or a variant such as "give me the latest updates", "get the latest updates" or "update me", do the following:

1. Find the player's instance. CurseForge's default is `%USERPROFILE%\curseforge\minecraft\Instances\<instance>\`, and the instance is the Project Infinity one. If there are several matches or none, ask the player once. Remember the path in your own memory. Never write it to the repo.
2. `git pull` `main` of `selbereth/minecraft-super` in the local clone. Clone it first if it is missing.
3. Read the "Patched mods" table in [README.md](README.md) and each `patches/<mod>/README.md`.
4. Check that Minecraft is closed. If it is open, ask the player to close it and stop until they do.
5. For every CLIENT patch, in the instance's `mods\` folder:
   - Skip it if a jar with the same SHA-256 is already there.
   - If the stock jar that the patch replaces is still in `mods\`, move it into a dated backup folder next to `mods\`.
   - If an older patched jar with the same file name but a different SHA-256 is there, replace it. The stock jar is already in the backup folder from the first install, so do not back up the old patched jar as "stock".
   - Copy the patched jar into `mods\`.
6. Never install a server-only patch on a client. Put server patches on the server only, and only when the player asks.
7. Report which subtree projects (`mc-bridge`, `ae-all-pattern`, `ae2-status-ui`) changed since the last pull. Do not build or install them unless asked.
8. Tell the player what was installed, and how to roll back (copy the backed-up stock jar into `mods\` and remove the patched one).
