# Presenter notes: M1.10 Git in the testing workflow

## Before the class

- Pick two real learner PRs (one good and one that can be improved) and ask permission to review them live.
- Have the repo's `.gitignore` open.

## Session script

1. **What is not committed (20 min).** Run the suite and show the folders that appear: `test-results/` and `playwright-report/`. Explain why they do not go in the repo: they are generated on every run, they are heavy and they cause conflicts.
2. **Small commits (25 min).** Show a history full of "changes" and another one that tells the story ("Add login tests", "Fix cart locator"). Ask which one they would rather review.
3. **A good test PR (30 min).** Review the two PRs live with the list from the guide. Leave comments that teach: "what happens if it runs in parallel?" instead of "this is wrong".
4. **Branch up to date (15 min).** `git pull` from `main` into their branch and what to do with a simple conflict.

## Common mistakes

- Committing `test-results/` because it was added with `git add .` before there was a `.gitignore`.
- PRs with 3 labs mixed together.
- Review comments that only say "ok" or "wrong".

## Reference answers

1. A separate line of work; it lets you change things without affecting `main` until they are reviewed in a PR.
2. They are generated on every run, they are very heavy, they add nothing to the code and they cause conflicts between branches.

## Wrap-up

For the final project, everyone reviews a classmate's PR and leaves at least 3 comments.
