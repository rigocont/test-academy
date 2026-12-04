# Presenter notes: M2.5 Synchronization and tricky cases

## Before the class

- Open `/tools.html` in the store: it has an alert, confirm, prompt, new tab, iframe, upload and download.
- Have a small CSV file at hand for the upload demo.

## Session script

1. **Dialogs (25 min).** Click the `confirm` button without handling it and show that Playwright cancels it by itself. Then `page.once('dialog', d => d.accept())` before the click. For the `prompt`, `d.accept('text')`.
2. **New tabs (20 min).** `waitForEvent('popup')` before clicking "Open user manual". Check the title of the new tab.
3. **iframes (20 min).** Try `page.getByLabel('Your question')` and watch it fail. Explain that the iframe is another document and use `contentFrame()`.
4. **Files (25 min).** Upload the CSV with `setInputFiles` and download the inventory with `waitForEvent('download')`. Read the downloaded content to check it.

## Common mistakes

- Registering `waitForEvent` after the action: the event has already happened.
- Using `page.on('dialog')` instead of `once` and accepting dialogs the test did not expect.
- Checking only that the download exists, without checking its content.

## Reference answers

1. By waiting for specific states and events (web-first assertions, `waitForEvent`, `waitForResponse`) registered before the action, never with fixed times.
2. Because the tab opens during the click; if you start listening afterwards, the event has already happened.
3. Because it is inside an iframe, which is another document; you have to go in with `contentFrame()` or `frameLocator`.

## Wrap-up

There are 7 tests. For more practice: `the-internet.herokuapp.com` (frames, windows, uploads and downloads).
