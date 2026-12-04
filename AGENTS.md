# Instructions for agents

## Sending changes upstream

For the upstream repos under `selbereth` (`mc-bridge`, `ae-all-pattern`): don't open a pull request. When
asked to send changes upstream, push straight to the branch listed in [README.md](README.md):

    git subtree push --prefix=<name> <url> main

Every push to `main` of `mc-bridge` publishes a public release.

`ae2-status-ui` is not under `selbereth`: it is the `moerderin/ae2-status-ui` repo (branch `dev`, see
[README.md](README.md)), and its `main` is protected, so the rule above does not cover it.
