# Presenter notes: M3.11 Advanced Git

## Before the class

- Run `node levels/level-3/m3.11-advanced-git/prepare-practice.mjs` and solve the 5 exercises once so you know the results.
- Have a second clean copy of the practice repo for the demo.

## Session script

1. **Branching strategies (20 min).** Trunk-based (short branches and frequent merges) vs GitFlow (`release/*`, `hotfix/*`). Ask which one each team uses and what hurts.
2. **Working tree, index and commits (20 min).** `git add -p` to stage part of a file; `git restore --staged` to take it out of the index. Show `git status` at each step.
3. **Rebase and interactive rebase (25 min).** In the practice repo: `git rebase -i main` on `feature/checkout`, squashing the 3 "wip" commits into one. Explain the golden rule: do not rewrite branches others use.
4. **Cherry-pick, revert, reset and reflog (25 min).** Revert the commit that breaks the suite on `main`, cherry-pick the hotfix, and recover an "accidental" `reset --hard` with `reflog`.

## Common mistakes

- `rebase` of a branch a teammate already pulled.
- `reset --hard` on `main` to undo a published commit.
- Panicking over "I lost my commits" without knowing `reflog`.

## Reference answers

1. Because `revert` does not rewrite published history: it creates a new commit that undoes the previous one and nobody loses work.
2. Their history and yours diverge; when they pull, commits get duplicated or hard-to-solve conflicts appear.
3. It is the area where you prepare the next commit; it lets you make small commits and split changes in the same file with `git add -p`.

## Wrap-up

When they finish, `git log --oneline --graph --all` must show a linear `main` with the revert, the hotfix and a single checkout commit.
