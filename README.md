# minecraft-super

All our Minecraft projects in one repo. Each upstream project is a `git subtree`, so the code is
committed here and a plain `git clone` gets everything.

| Folder | Upstream | Branch |
|---|---|---|
| `mc-bridge` | https://github.com/selbereth/mc-bridge.git | `main` |
| `ae-all-pattern` | https://github.com/selbereth/ae-all-pattern.git | `main` |

## Patched mods

| Folder | What |
|---|---|
| `patches/compactmekanismmachines` | Server-only fix for Compact Mekanism Machines 0.1.9 (jar plus notes) |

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
