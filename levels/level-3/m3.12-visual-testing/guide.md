# M3.12 Visual testing (optional)

## Objective

Detect visual changes a text assertion does not see (a button on top of another, a broken
color) without filling CI with false positives.

## Live session (1 h, when they are worth it)

| Time | Topic |
|---|---|
| 15 min | What a visual test detects and what it does not |
| 20 min | `toHaveScreenshot`: reference image, thresholds and masks |
| 25 min | Why they fail across machines: fonts, operating system, animations |

## Key concepts

```ts
test('product card', async ({ page }) => {
  await page.goto('/products.html');
  await expect(page.getByTestId('product-1')).toHaveScreenshot('product-1.png', {
    maxDiffPixelRatio: 0.01,          // tolerates 1 % of different pixels
    animations: 'disabled',
    mask: [page.locator('.price')],   // covers what changes often
  });
});
```

```bash
npx playwright test --update-snapshots   # creates or updates the reference images
```

- The first run **fails on purpose** and creates the reference image. Review it before you commit.
- The images depend on the operating system and the browser (the name includes `-chromium-linux`).
  Generate the reference ones in the same place where CI runs, for example with the Playwright Docker image:
  `docker run --rm -v $(pwd):/work -w /work mcr.microsoft.com/playwright:v1.63.0-noble npx playwright test --update-snapshots`.
- Take screenshots of **components**, not full pages: they fail less and the diff is easy to understand.
- Use visual tests for what matters to look right (checkout, landing page), not for everything.

## Lab (free practice)

Add 5 visual tests to your framework: product card, cart with 2 products, checkout
error, orders table (with a mask on the customer column) and the details dialog.
This module has no `lab.spec.ts` in the repo because the reference images depend on each machine.

## Selenium + Java track

There is no Java lab for this module. Selenium takes screenshots (`TakesScreenshot`), but it does not compare them. For visual testing in Java you add a tool such as Applitools Eyes, Percy or ashot plus your own image comparison. Practice the concept in the Playwright track or with that tool.

## Review questions

1. Why does a visual test pass on your Mac and fail on the Linux CI?
2. What do you mask in a table with data that changes?
3. Who should approve an update of the reference images?
