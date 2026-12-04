# Presenter notes: M3.12 Visual testing (optional)

## Before the class

- Create a visual test of the product card and generate its reference image.
- Prepare a small CSS change (a margin or a color) to show the diff.

## Session script

1. **What it detects and what it does not (15 min).** It detects overlapping elements, broken colors and cut-off text. It does not detect whether the data is correct or whether the page works.
2. **`toHaveScreenshot` (20 min).** First run (it fails and creates the reference), CSS change and the diff in the report: expected, actual and difference. Add `maxDiffPixelRatio`, `animations: 'disabled'` and `mask` over the price.
3. **Differences between machines (25 min).** Show the name of the reference file (`-chromium-linux`). Explain why a Mac image fails on the Linux CI (fonts and antialiasing) and the solution with the Playwright Docker image.

## Common mistakes

- Screenshots of full pages with data that changes.
- Updating the references with `--update-snapshots` without reviewing the change.
- Thresholds so high that nothing fails.

## Reference answers

1. Because the operating system draws fonts and borders differently; the references are generated on the same system that runs CI.
2. The columns with variable data (customer, dates, totals), or the whole table if only its structure matters.
3. Someone from design or the product owner together with QA: they decide whether the visual change is intentional.

## Wrap-up

Free practice: 5 visual tests in their framework. There is no `lab.spec.ts` in the repo because the references depend on each machine.
