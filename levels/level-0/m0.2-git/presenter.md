# Presenter notes: M0.2 Git for everyday work

## Before the class

- Check that everyone has a GitHub account and has set `git config --global user.name` and `user.email`.
- Prepare an empty demo repo in your account to do the full flow live.
- Have the GitHub pull requests view open to show how a review works.

## Session script

1. **Why Git (15 min).** Tell a real story: a test someone deleted by accident and that was recovered from the history. Tests are code and are reviewed like code.
2. **Local vs remote (20 min).** Draw the diagram from the guide on the whiteboard: folder, staging, commits, remote. Stress that `add` does not save anything yet: it only stages.
3. **Demo of the full flow (40 min).** Live: fork, clone, `git switch -c`, edit, `git status`, `git add`, `git commit`, `git push -u origin`, open the PR. After each command run `git status` and ask them to read the output out loud.
4. **Questions and mistakes (15 min).** Deliberately trigger a `git push` without `-u` on a new branch and read the error message with them: Git tells you which command to run.

## Common mistakes

- Committing `node_modules`: show that the repo's `.gitignore` already prevents it.
- Working directly on `main` instead of a branch.
- Messages like "changes": ask for messages that say what changed ("Complete exercise M0.3").
- Opening the PR against the original repo instead of their fork.

## Reference answers

1. A branch is an independent line of work; it lets you change things without affecting `main` until they are reviewed.
2. It copies a remote repository with its whole history to your computer.
3. Which files changed, which are staged for the commit and which branch you are on.

## Wrap-up

From today, every module is handed in as a branch and a pull request. Check that everyone has their first PR open before the next session.
