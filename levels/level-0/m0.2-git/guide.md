# M0.2 Git for everyday work (10 h)

## Objective

Use Git safely to save your work and hand it in as a pull request.
Matches **Git Beginner** in the framework.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 15 min | Why a QA uses Git: tests are code and are reviewed like code |
| 20 min | Local vs remote repository, what a commit is |
| 40 min | Demo of the full flow: fork, clone, branch, commit, push, pull request |
| 15 min | Questions and common mistakes |

## Key concepts

```text
Your computer                               GitHub
┌──────────────────────────────┐           ┌──────────────┐
│ folder → staging → commits   │  push →   │   remote     │
│ (edit)    (add)    (commit)  │  ← pull   │  (origin)    │
└──────────────────────────────┘           └──────────────┘
```

| Command | What it does |
|---|---|
| `git clone <url>` | Copies a remote repository to your computer |
| `git status` | Shows which files you changed and which are ready to commit |
| `git add <file>` | Stages a change for the next commit |
| `git commit -m "message"` | Saves the staged changes with a message |
| `git push` | Uploads your commits to the remote |
| `git pull` | Brings in the changes from the remote |
| `git switch -c <branch>` | Creates a new branch and switches to it |

**Good commit messages:** say what changed, in the imperative. "Complete exercise M0.4" yes;
"changes" or "asdf" no.

## Lab (4 h + 4 h of practice during the level)

1. **Fork** the academy repo on GitHub and clone your fork.
2. Create a branch for the module: `git switch -c m0.3-variables`.
3. Complete a small exercise (for example the first two `TODO`s of M0.3).
4. Check with `git status`, stage with `git add` and commit.
5. Push the branch with `git push -u origin m0.3-variables`.
6. Open a **pull request** on GitHub against the `main` branch of your fork and ask the instructor for a review.
7. From here on, every module is handed in the same way: one branch and one pull request.

**Done when:** you have an open pull request with at least 2 commits and good messages.

## Review questions (these are the Git A questions from the placement exam)

1. What is a branch and what is it for?
2. What is `git clone` for?
3. What does `git status` show?

## For the instructor

- Before the session, check that everyone has a GitHub account.
- Common mistake: committing `node_modules`. The repo's `.gitignore` already prevents it; show it.
