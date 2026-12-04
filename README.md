![Testing Practice · Test Automation Academy](assets/brand/banner.jpg)

# Test Automation Academy

A learning path for QA engineers who want to grow in automation, from zero
(no programming) to expert level.

- **Tool agnostic:** one curriculum, two exercise tracks for UI and API testing:
  **Playwright + TypeScript** and **Selenium + Java**. See [Tool tracks](docs/02-tracks.md).
- **Format:** mixed. Short live sessions and self-paced labs, at ~6 h/week for people on an account
  or ~30 h/week for people on the bench ([Mixed schedule](docs/04-schedule.md)).
- **Levels:** 0 to 4, aligned with the *QA Experience Assessment Framework*.

| Level | Name | Role at the end |
|---|---|---|
| 0 | Foundations | Ready to automate |
| 1 | Beginner | QA Jr |
| 2 | Intermediate | QA Mid |
| 3 | Advanced | QA Sr |
| 4 | Expert | Lead / Principal |

## Getting started

You need Git and Node.js 20 or later (it runs the practice store). Then follow your track.

```bash
git clone https://github.com/rigocont/test-academy.git
cd test-academy
npm run app             # opens the practice store at http://localhost:3000

# Playwright + TypeScript track
npm install
npx playwright install chromium
npm run test:level0     # Level 0 exercises (at first almost all of them fail: that is normal)

# Selenium + Java track (needs JDK 21, Maven and Chrome)
cd selenium-java
mvn test -Plevel0
```

## Repo structure

| Folder | What is in it |
|---|---|
| `docs/` | Competency matrix, placement exam, tool tracks and curriculum per level |
| `levels/` | The shared, tool-agnostic theory: class guides (with a section per track) and presenter notes for Levels 0–3, and the Level 4 workshops |
| `playwright-ts/` | Playwright + TypeScript track: Level 0 exercises, Level 1–3 labs and the Level 2 framework |
| `selenium-java/` | Selenium + Java track (Maven): Level 0 exercises, Level 1–3 labs and the Level 2 framework |
| `presenter-material/` | Presentation PDF per class (slides and presenter notes) and the executive presentation |
| `app/` | Practice store: login, products, cart, checkout, orders, tools and a REST API with a token, no dependencies |
| `assets/brand/` | Visual identity of the academy (AQUA): colors, Ubuntu font, cover image and banner |
| `scripts/` | `verify-solutions.mjs` and `verify-java-solutions.mjs`: check that every solution passes; `generate-pdfs.mjs`: builds the PDFs |

| Command | What it does |
|---|---|
| `npm run test:level0` to `test:level3` | Runs the Playwright exercises or labs of a level |
| `mvn test -Plevel0` / `-Plevel1` (in `selenium-java/`) | Runs the Java exercises or labs of a level |
| `npx playwright test m1.3 --ui` | Runs one module in UI mode |
| `npm run app` | Starts the practice store |
| `npm run report` | Opens the last HTML report |
| `npm run pdfs` | Regenerates the presentation PDFs and the executive presentation |
| `npm run verify-solutions` | For instructors: runs the Playwright tests with the reference solutions |
| `npm run verify-java` | For instructors: runs the Java tests with the reference solutions |

> The solutions (`solution.ts`, `solution.spec.ts`, `*.solution.ts` and `selenium-java/solutions/`) are in the same repo so that
> instructors maintain them next to the material. For a real group it is better to publish a copy
> for the learners without those files, or move the solutions to a private repo.

## Documents

- [Competency matrix per level](docs/00-competency-matrix.md)
- [Placement exam](docs/01-placement-exam.md)
- [Tool tracks](docs/02-tracks.md)
- [Metrics: time, exit criteria and learning hours](docs/03-metrics.md)
- [Mixed schedule: bench and assigned tracks](docs/04-schedule.md)
- [Organization: org chart, roles and peer mentoring](docs/05-organization.md)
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
5. ✅ Tool agnostic: shared curriculum, Playwright + TypeScript track (Levels 0–3) and Selenium + Java track (Levels 0–1)
6. ✅ Selenium + Java labs for Levels 2 and 3
