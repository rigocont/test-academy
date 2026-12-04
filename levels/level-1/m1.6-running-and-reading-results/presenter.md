# Presenter notes: M1.6 Running and reading results

## Before the class

- On a separate branch, prepare the 3 breakages from the guide: "Sign on" button, changed locked message and changed Thermal mug price.
- Run the broken suite once so you have the HTML report and traces ready in case something fails live.

## Session script

1. **Command line (20 min).** `-g`, `--project`, `--headed --workers=1`, `--last-failed`. Ask them to run only the cart tests with `-g`.
2. **The HTML report (25 min).** `npm run report`: filters, the steps of each test, screenshot, video if there is one and trace. Open a trace and go through the timeline, the network and the console.
3. **Three different failures (30 min).** One breakage at a time. For each one, read the error with the group using the table in the guide and decide: app bug or test bug? The renamed button is debatable: if the change was intentional, the test is updated.
4. **Reporting the bug (15 min).** Write the price report together: steps, expected, actual, evidence (screenshot and trace attached), environment and version.

## Common mistakes

- Reading only the last line of the error. The useful information is usually in the *call log*.
- Concluding "app bug" without opening the trace.
- Forgetting to revert the changes to the app after the activity.

## Reference answers

1. Every action with its before and after, the network, the console, the locators used and the time of each step.
2. The locator found more than one element and Playwright does not know which one to target; it needs to be more specific.
3. Steps to reproduce, expected and actual result, evidence (screenshot, trace, logs), environment and the test that caught it.

## Wrap-up

Revert the changes to the app at the end. The activity is done on a separate branch that is not merged.
