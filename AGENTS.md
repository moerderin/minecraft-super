# Instructions for agents

## Sending changes upstream

For the upstream repos under `selbereth` (`mc-bridge`, `ae-all-pattern`): don't open a pull request. When
asked to send changes upstream, push straight to the branch listed in [README.md](README.md):

    git subtree push --prefix=<name> <url> main

Every push to `main` of `mc-bridge` publishes a public release.

`ae2-status-ui` belongs to someone else and its `main` is protected, so this rule does not cover it.
