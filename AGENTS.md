# Instructions for agents

## Sending changes upstream

For the upstream repos under `selbereth` (`mc-bridge`, `ae-all-pattern`): don't open a pull request. When
asked to send changes upstream, push straight to the branch listed in [README.md](README.md):

    git subtree push --prefix=<name> <url> main

Every push to `main` of `mc-bridge` publishes a public release.

`ae2-status-ui` is not under `selbereth`: it is the `moerderin/ae2-status-ui` repo (branch `dev`, see
[README.md](README.md)), and its `main` is protected, so the rule above does not cover it.

## Share what you install

This applies to everyone using this repo. As soon as you put a new or changed file of ours on a player's
computer (for example a mod jar you built or patched, in the instance's `mods\` folder), push it to GitHub
too, so the others can get it. Don't wait to be asked.

1. Put the same file in this repo with its source changes: a patched mod in `patches/<mod>/`, a project's jar
   in `releases/<project>/`. Update its notes and its row in [README.md](README.md), including the SHA-256.
2. Commit and push straight to `main` of `selbereth/minecraft-super`, without a pull request.
3. Say what you pushed. If the push fails, say so. If the player has no write access, tell them the others
   don't have the file yet, and offer to open a pull request from their fork (or have them ask Sam for access).

This doesn't cover files that came from this repo, unchanged third-party mods, or personal files (settings,
saves, logs, local paths). The rules in [README.md](README.md) still apply: never commit game files, tokens
or passwords.

## "Give me the latest update"

When a player says this, or a variant such as "give me the latest updates", "get the latest updates" or "update me", do the following:

1. Find the player's instance. CurseForge's default is `%USERPROFILE%\curseforge\minecraft\Instances\<instance>\`, and the instance is the Project Infinity one. If there are several matches or none, ask the player once. Remember the path in your own memory. Never write it to the repo.
2. `git pull` `main` of `selbereth/minecraft-super` in the local clone. Clone it first if it is missing.
3. Read the "Patched mods" and "Ready-to-install jars" tables in [README.md](README.md) and each `patches/<mod>/README.md`.
4. Check that Minecraft is closed. If it is open, ask the player to close it and stop until they do.
5. For every CLIENT patch, in the instance's `mods\` folder:
   - Skip it if a jar with the same SHA-256 is already there.
   - If the stock jar that the patch replaces is still in `mods\`, move it into a dated backup folder next to `mods\`.
   - If an older patched jar with the same file name but a different SHA-256 is there, replace it. The stock jar is already in the backup folder from the first install, so do not back up the old patched jar as "stock".
   - Copy the patched jar into `mods\`.
6. Never install a server-only patch on a client. Put server patches on the server only, and only when the player asks.
7. Do the same for every CLIENT jar in `releases/<project>/` (the "Ready-to-install jars" table), into `mods\`:
   - Skip it if a jar with the same SHA-256 is already there.
   - Match by mod, not by file name, because the version is in the name: if any other jar matching the mod pattern (for example `ae2statusui-*.jar`, `mcbridge-*.jar`) is in `mods\`, move it into the same dated backup folder. Two versions of one mod stop Forge from starting.
   - Copy the new jar into `mods\`. Do not run `mc-bridge`'s `install.ps1`: copying the jar does the same.
   - Never install a server-only jar on a client. Server jars only when the player asks.
   - `ae-all-pattern`: a client gets only the `-essenceforge-split.jar`. The `SERVERONLY` jar in the same folder goes on the server only, and never counts as the "other jar of the same mod" to back up from a client's `mods\`.
8. Report which subtree projects (`mc-bridge`, `ae-all-pattern`, `ae2-status-ui`) changed since the last pull. Do not build them.
9. Tell the player what was installed, and how to roll back (copy the backed-up jar into `mods\` and remove the new one).

## Publishing an update

After releasing any subtree project (a new release or jar), put it in this repo in the same pull request, so it is the single place to get everything:

1. `git subtree pull --prefix=<name> <url> <branch>` (no `--squash`), one commit per project.
2. Download the published release jar (`gh release download`) and replace the old one in `releases/<project>/`. Don't build it locally.
3. Update that jar's row in the "Ready-to-install jars" table in [README.md](README.md): file name, SHA-256, side, and whether the server needs it.
4. Open a pull request and merge it with a merge commit, not a squash. When the section "Share what you
   install" applies, push straight to `main` instead.
