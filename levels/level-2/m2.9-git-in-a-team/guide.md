# M2.9 Git in a team (6 h)

## Objective

Work on a shared branch, integrate other people's changes and resolve simple conflicts.
Matches **Git Intermediate** in the framework.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Branches, `switch`, `merge` and what the history looks like |
| 20 min | Why a conflict appears |
| 35 min | Demo: trigger and resolve a conflict in a Page Object |
| 15 min | `git push` rejected because your branch is behind |

## Key concepts

```bash
git switch -c m2-pages              # create a branch and switch to it
git switch main                     # switch branches
git pull                            # bring in changes from the remote
git merge main                      # integrate main into your branch
git log --oneline --graph           # see the history
```

A conflict looks like this. You decide what stays, delete the markers and commit:

```text
<<<<<<< HEAD
    return this.page.getByRole('alert');
=======
    return this.page.locator('#error');
>>>>>>> main
```

If `git push` answers *rejected* because your branch is behind: `git pull`, resolve any
conflict, run the tests again and `push` again. Never `push --force` on a shared branch.

## Guided activity (4 h)

In pairs, on the same fork:

1. Both create a branch from `main`.
2. Each one changes `LoginPage.errorMessage` in a different way and commits.
3. The first one opens a PR and merges.
4. The second one runs `git merge main` on their branch, resolves the conflict, runs `npx playwright test m2.2` and pushes.

## Project 2A

A framework with Page Objects and fixtures for the store, with at least **20 UI tests**
(login, catalog, cart, checkout, orders and tools), no duplication, no
`waitForTimeout`, that passes with `--repeat-each=3` and is reviewed by a classmate in a PR.

## Review questions (Git B questions from the exam)

1. What is the difference between merge and rebase? (Rebase is covered in depth in Level 3.)
2. What happens if you `git push` and your branch is behind the remote?
3. What is `git push --force` and why is it dangerous on a shared branch?
