# M2.5 Synchronization and tricky cases (14 h)

## Objective

Automate browser dialogs, new tabs, iframes and files.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 25 min | Dialogs: `alert`, `confirm`, `prompt` |
| 20 min | New tabs and windows |
| 20 min | iframes |
| 25 min | Uploading and downloading files |

## Key concepts

**The event rule:** register the wait **before** the action that triggers it.

```ts
// Dialogs: Playwright dismisses them by itself if nobody handles them.
page.once('dialog', (d) => d.accept());          // or d.dismiss(), or d.accept('text') on a prompt
await page.getByRole('button', { name: 'Empty cart' }).click();

// New tab
const popupPromise = page.waitForEvent('popup');
await page.getByRole('link', { name: 'Open user manual' }).click();
const manual = await popupPromise;

// iframe: the page's locators cannot see what is inside it
const support = page.getByTitle('Support').contentFrame();
await support.getByLabel('Your question').fill('Hello');

// Upload a file
await page.getByLabel('Upload products file').setInputFiles('path/to/file.csv');

// Download a file
const downloadPromise = page.waitForEvent('download');
await page.getByRole('button', { name: 'Download inventory' }).click();
const download = await downloadPromise;
const path = await download.path();
```

## Lab (4 h + 10 h of practice)

Solve the 7 pending tests in `lab.spec.ts`. For more practice, use
`the-internet.herokuapp.com` (frames, multiple windows, uploads and downloads).

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_5_tricky_cases/`.
Run it with `mvn test -Dtest='academy/level2/m2_5_tricky_cases/**'` from `selenium-java/`.

Solve `TrickyCasesLabTest.java`.

| Case | Selenium |
|---|---|
| alert, confirm, prompt | `wait.until(alertIsPresent())`, then `accept()`, `dismiss()` or `sendKeys()` |
| New tab | `getWindowHandles()` and `switchTo().window(handle)` |
| iframe | `wait.until(frameToBeAvailableAndSwitchToIt(...))`, then `switchTo().defaultContent()` to come back |
| Upload | `sendKeys` with the absolute path on the `<input type="file">` |
| Download | `Browser.chrome(downloads)` saves files in a folder you choose; wait until the file exists |

Selenium does not close dialogs by itself. While a dialog is open, the next command fails with `UnhandledAlertException`.

## Review questions (Automation B question from the exam)

1. How do you handle asynchronous behavior in UI automation?
2. Why does `waitForEvent('popup')` go before the click?
3. Why does `page.getByLabel('Your question')` not find the widget's field?
