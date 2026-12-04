# M1.10 Git in the testing workflow (4 h)

## Objective

Work on test code the way a team does: one branch per task, small commits and reviewable pull requests.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | What is not committed: the `.gitignore` of a Playwright project |
| 25 min | Small commits and clear messages |
| 30 min | What a good test PR looks like and how to review it |
| 15 min | Keeping your branch up to date with `git pull` |

## Key concepts

This repo's `.gitignore` leaves out what is generated when the tests run:

```text
node_modules/
test-results/
playwright-report/
```

**A good test PR:**

- A single task (one lab, one feature).
- A description of what was automated and how to run it.
- The tests pass, and the report or a screenshot is attached.
- No `test.only`, `page.pause()` or `waitForTimeout`.
- Commits that tell the story: "Add login tests", "Fix cart locator".

**When reviewing someone's PR:** does each test name say what it checks? Are there assertions?
Are the locators robust? Can each test run on its own?

## Activity (2.5 h, throughout the level)

Each Level 1 lab is handed in on its own branch and its own PR. For the final project,
review a classmate's PR with the list above and leave at least 3 comments.

## Review questions (Git A question from the exam)

1. What is a branch and why is it used?
2. Why are `test-results/` and `playwright-report/` not committed?
