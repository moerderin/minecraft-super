# minecraft-super

All our Minecraft projects in one repo. Each upstream project is a `git subtree`, so the code is
committed here and a plain `git clone` gets everything.

| Folder | Upstream | Branch |
|---|---|---|
| `mc-bridge` | https://github.com/selbereth/mc-bridge.git | `main` |
| `ae-all-pattern` | https://github.com/selbereth/ae-all-pattern.git | `main` |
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
