# Presenter notes: M2.9 Git in a team

## Before the class

- Prepare a demo repo with two branches that change the same line of `LoginPage.errorMessage`.
- Set up the pairs for the activity before the session.

## Session script

1. **Branches, `switch` and `merge` (20 min).** Create two branches, make a commit on each and merge them. Show the result with `git log --oneline --graph`.
2. **Why a conflict appears (20 min).** Git cannot choose when two branches change the same lines. If they change different files or lines, it merges by itself.
3. **Conflict demo (35 min).** Trigger the conflict in `LoginPage`. Open the file in VS Code and go through the `<<<<<<<`, `=======` and `>>>>>>>` markers. Decide out loud what stays, delete the markers, run the tests and commit. Insist on running the tests before committing.
4. **Rejected push (15 min).** Let your branch fall behind so the push fails. Resolve it with `git pull`, tests and push. Explain why you never `push --force` on a shared branch.

## Common mistakes

- Leaving conflict markers in the file and committing.
- Resolving the conflict by always keeping "mine" without reading the other change.
- Not running the tests again after resolving.

## Reference answers

1. Merge joins two histories with an integration commit; rebase rewrites your commits on top of the other branch and leaves a linear history.
2. The remote rejects it; you have to bring in the changes (`git pull`), resolve conflicts, test and push again.
3. It replaces the remote history with yours; on a shared branch it wipes out work others already pushed.

## Wrap-up

Introduce Project 2A: 20 UI tests with Page Objects and fixtures, no `waitForTimeout`, passing with `--repeat-each=3` and reviewed by a classmate.
