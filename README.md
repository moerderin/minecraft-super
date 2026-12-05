# minecraft-super

All our Minecraft projects in one repo. Each upstream project is a `git subtree`, so the code is
committed here and a plain `git clone` gets everything.

| Folder | Upstream | Branch |
|---|---|---|
| `mc-bridge` | https://github.com/selbereth/mc-bridge.git | `main` |
| `ae-all-pattern` | https://github.com/selbereth/ae-all-pattern.git | `main` |
| `ae-all-pattern-1.20.1` | https://github.com/selbereth/ae-all-pattern.git | `mc/1.20.1` |
| `ae2-status-ui` | https://github.com/moerderin/ae2-status-ui.git (no licence file yet) | `dev` |

The commands below show `main`; use the branch listed here for each project.

## New player setup

1. Install Git and Claude Code.
2. Clone the repo, for example into `C:\Code\minecraft-super`:

       git clone https://github.com/selbereth/minecraft-super.git C:\Code\minecraft-super

3. Open Claude Code in that folder and say: "Give me the latest update".

The repo is public, so reading it needs no GitHub account. Only people who push changes need write access; ask Sam.

## Patched mods

| Folder | What |
|---|---|
| `patches/compactmekanismmachines` | Server-only fix for Compact Mekanism Machines 0.1.9 (jar plus notes) |
| `patches/appliedenhancements` | Client fix for the AE2 Crafting Tree crash with Applied Enhancements 1.1.2 (jar plus notes) |
| `patches/ae2wtlib` | CLIENT ONLY: terminal tabs for the wireless terminal, replaces stock ae2wtlib 15.3.3 (jar, source patch, notes) |
| `patches/extendedae_plus` | CLIENT ONLY: pattern search filter toggle, replaces stock ExtendedAE Plus 1.6.3 (jar, source patch, notes) |

## Ready-to-install jars (`releases/`)

The published release jar of each subtree project that players run. "Give me the latest update" installs the
CLIENT ones into `mods\` (see [AGENTS.md](AGENTS.md)). Match a jar to its mod by the file name pattern.

| Jar | Mod pattern | Side | SHA-256 | Notes |
|---|---|---|---|---|
| `releases/mc-bridge/mcbridge-0.15.0.jar` | `mcbridge-*.jar` | Client; optional on a server | `25885d0ed78c311ee204bb0ec1a2d910e5f7e5c9617b8ac981197bb36a2b6534` | Release v0.15.0-build.12, taken from the release zip (`mod/`). Copying the jar is enough; `install.ps1` only does the same and needs the unzipped release. The mod writes its own MCP setup on first start. Server copy only when the player asks (its server half is permissive by default, read its `installer/README.txt`). |
| `releases/ae2-status-ui/ae2statusui-1.20.1-forge-0.3.2.jar` | `ae2statusui-*.jar` | Client; the same jar on a server adds the crafting tree | `c48ca134b740a3e425ad2daad122ef7485778b4aed71f0e1bfe5c372a59018b9` | Release v0.3.2. 0.3.1 to 0.3.2 only changed client code (search and Hide finished on the tree), so a server already on 0.3.1 does not need it. |
| `releases/ae-all-pattern/aeallpattern-1.20.1-forge-0.2.8-beta.1-pi1.jar` | `aeallpattern-*.jar` | Both: clients and the server must run this same build (network protocol 3; stock 0.2.6 and 0.2.7 are not compatible) | `60ea3adc2e49f515bded6a9ffd35a3df9e12ca4504702996028d86b88501f0d4` | Forge 1.20.1 build from the `ae-all-pattern-1.20.1` subtree (`mc/1.20.1`), built locally, not a published release. It is stock 0.2.8-beta.1 plus: Smart Doubling on normal AE2/ExtendedAE pattern providers, packaged-provider restart and selection fixes, a server guard against empty aggregate refreshes, and the Essenceforge split (client only). The server needs it and it replaces the 0.2.6 SERVERONLY jar. Replaces the old `0.2.6-beta.1` essenceforge-split, pifix and SERVERONLY builds, which are deprecated. |
| none for `ae-all-pattern` (`main`) | | | | `main` is the NeoForge 1.21.1 build and not for Project Infinity. |

## Commands (run from the repo root)

Replace `<name>` with a folder above and `<url>` with its upstream.

Pull upstream changes:

    git subtree pull --prefix=<name> <url> main

Send your changes to a new upstream branch, then open a PR from it:

    git subtree push --prefix=<name> <url> my-branch

No write access to the upstream? Push to your own fork's URL and open the PR from the fork.

Add another project:

    git subtree add --prefix=<name> <url> <branch>

## Rules

- Keep each commit to one project. Its message goes upstream with it, so keep private notes out.
- Add and pull without `--squash`, so history stays consistent.
- Don't rebase commits that include a subtree add or pull; it breaks the merge structure.
- Never commit game files, tokens or passwords.
- Releasing a subtree project is not done until this repo has it: pull the subtree and replace its jar in `releases/` in the same pull request (see AGENTS.md, "Publishing an update").
