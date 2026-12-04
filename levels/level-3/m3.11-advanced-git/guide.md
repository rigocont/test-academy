# M3.11 Advanced Git (10 h)

## Objective

Handle history safely: release and hotfix branches, cleaning up commits before the merge,
bringing a fix to another branch and undoing a change that broke `main` without losing work.

## Live session (1.5 h, branching strategies)

| Time | Topic |
|---|---|
| 20 min | Trunk-based vs GitFlow: `release/*` and `hotfix/*` branches |
| 20 min | Working tree, index (staging) and commits: `git add -p`, `git restore --staged` |
| 25 min | `rebase`, `rebase -i` (squash, reword, drop) and when NOT to rewrite history |
| 25 min | `cherry-pick`, `revert`, `reset` and `reflog` to rescue work |

## Key concepts

| I want to... | Command | Does it rewrite history? |
|---|---|---|
| Bring what is new in main into my branch | `git rebase main` (or `git merge main`) | rebase does |
| Squash my "wip" commits into one | `git rebase -i main` → `squash` | Yes |
| Bring a hotfix to another branch | `git cherry-pick <sha>` | No |
| Undo a commit that is already in main | `git revert <sha>` | No (it creates a new commit) |
| Undo my last local commit | `git reset --soft HEAD~1` | Yes |
| Recover something I "lost" | `git reflog` and `git switch -c rescue <sha>` | No |

- **Golden rule:** do not rewrite (rebase, reset, push --force) a branch another person uses. On `main` and
  `release/*` only `revert`.
- **Suite rollback:** if a commit broke CI, `git revert` and a PR. Investigate afterwards (M3.10).
- **Squash merge** on GitHub does the squash for you when the PR is merged; you do not need `rebase -i` if the team uses it.
- **Tags** mark releases: `git tag v1.1 && git push --tags`.

## Lab (3 h + 5 h of practice)

Prepare the practice repository (it does not touch this repo):

```bash
node levels/level-3/m3.11-advanced-git/prepare-practice.mjs
cd <the path it prints>
```

1. **Revert:** the last commit on `main` breaks the suite. Undo it without rewriting history.
2. **Cherry-pick:** bring the hotfix from `release/1.0` to `main`.
3. **Squash:** on `feature/checkout` squash the 3 commits into one called "Add checkout tests"
   with `git rebase -i main`.
4. **Rebase:** put `feature/checkout` on top of the current `main` and merge with `--ff-only`.
5. **Reflog:** run `git reset --hard HEAD~2` on `main`, and recover those commits with `git reflog`.

When you finish, `git log --oneline --graph --all` must show a linear `main` with the revert, the hotfix and a
single checkout commit.

## Review questions

1. Why `revert` and not `reset` on `main`?
2. What happens if you `rebase` a branch your teammate already pulled?
3. What is the index for? Give a case where `git add -p` saved you.
