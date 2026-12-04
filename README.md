# Test Automation Academy

A learning path for QA engineers who want to grow in automation, from zero
(no programming) to expert level.

- **Stack:** TypeScript + Playwright, for UI and API testing.
- **Format:** mixed. Short live sessions and self-paced labs.
- **Levels:** 0 to 4, aligned with the *QA Experience Assessment Framework*.

| Level | Name | Role at the end |
|---|---|---|
| 0 | Foundations | Ready to automate |
| 1 | Beginner | QA Jr |
| 2 | Intermediate | QA Mid |
| 3 | Advanced | QA Sr |
| 4 | Expert | Lead / Principal |

## Getting started

You need Node.js 20 or later and Git.

```bash
git clone https://github.com/rigocont/test-academy.git
cd test-academy
npm install
npx playwright install chromium
npm run test:level0     # Level 0 exercises (at first almost all of them fail: that is normal)
npm run app             # opens the practice store at http://localhost:3000
```

## Repo structure

| Folder | What is in it |
|---|---|
| `docs/` | Competency matrix, placement exam and curriculum per level |
| `levels/level-0/` | Class guides and TypeScript exercises with tests that check them |
| `levels/level-1/` | Class guides and Playwright labs (UI and API) |
| `levels/level-2/` | Your own framework (Page Objects, fixtures, API clients) and its labs |
| `levels/level-3/` | Architecture, environments, CI/CD, mocking, schemas, security, strategy and metrics |
| `levels/level-4/` | Leadership workshops, mentoring and deliverable templates |
| `presenter-material/` | Presentation PDF per class (slides and presenter notes) and the executive presentation |
| `app/` | Practice store: login, products, cart, checkout, orders, tools and a REST API with a token, no dependencies |
| `scripts/` | `verify-solutions.mjs`: checks that every solution passes; `generate-pdfs.mjs`: builds the PDFs |

| Command | What it does |
|---|---|
| `npm run test:level0` to `test:level3` | Runs the exercises or labs of a level |
| `npx playwright test m1.3 --ui` | Runs one module in UI mode |
| `npm run app` | Starts the practice store |
| `npm run report` | Opens the last HTML report |
| `npm run pdfs` | Regenerates the presentation PDFs and the executive presentation |
| `npm run verify-solutions` | For instructors: runs the tests with the reference solutions |

> The solutions (`solution.ts`, `solution.spec.ts` and `*.solution.ts`) are in the same repo so that
> instructors maintain them next to the material. For a real group it is better to publish a copy
> for the learners without those files, or move the solutions to a private repo.

## Documents

- [Competency matrix per level](docs/00-competency-matrix.md)
- [Placement exam](docs/01-placement-exam.md)
- [Curriculum per level](docs/curriculum/README.md)
- [Level 0 material](levels/level-0/README.md)
- [Level 1 material](levels/level-1/README.md)
- [Level 2 material](levels/level-2/README.md)
- [Level 3 material](levels/level-3/README.md)
- [Level 4 program](levels/level-4/README.md)
- [Presentation material in PDF](presenter-material/README.md)
- [Executive presentation (PDF)](presenter-material/academy-executive-presentation.pdf)

## Status

1. ✅ Competency matrix and placement exam
2. ✅ Detailed curriculum per level
3. ✅ Pilot material for Level 0 and Level 1
4. ✅ Material for Levels 2 to 4
