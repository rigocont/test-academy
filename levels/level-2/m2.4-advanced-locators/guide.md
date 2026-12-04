# M2.4 Advanced locators and strategy (10 h)

## Objective

Automate dynamic tables, pagination and modal dialogs with locators that do not depend on fixed positions.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Tables: rows, cells and headers by role |
| 25 min | `filter({ has })`, `exact: true`, `nth()` and when it is fine to use it |
| 20 min | Modal dialogs (`<dialog>`) and pagination |
| 25 min | How to ask the development team for testability |

## Key concepts

```ts
const table = page.getByRole('table', { name: 'Orders' });
const rows = table.locator('tbody tr');

// Row by the content of a cell. exact: true prevents "#1" from matching "#12".
const row = rows.filter({ has: page.getByRole('cell', { name: '#1', exact: true }) });

// Column by its header, not by a fixed position
const headers = await table.getByRole('columnheader').allTextContents();
const statusCell = row.getByRole('cell').nth(headers.indexOf('Status'));

// Go through rows
for (const r of await rows.all()) { ... }
```

`nth()` is fine when the position **is the data** (column N according to the header).
It is wrong when it is an assumption ("product 4 is the mug").

**Asking for testability:** when there is no stable role or text, ask the development team for a
`data-testid` or an accessible label (`aria-label`). It improves both automation and accessibility.

## Lab (4 h + 6 h of practice)

Complete `framework/pages/OrdersPage.ts`. Run `npx playwright test m2.4`.
`cell()` must work out the position by reading the headers.

## Selenium + Java track

**Lab:** `selenium-java/src/test/java/academy/level2/m2_4_advanced_locators/`, code in `selenium-java/src/test/java/academy/framework/pages/OrdersPage.java`.
Run it with `mvn test -Dtest='academy/level2/m2_4_advanced_locators/**'` from `selenium-java/`.

The tests in `AdvancedLocatorsLabTest.java` are already written. Complete `OrdersPage`.

- `orderRow(1)` must not find `#12`. Use XPath with an exact match, for example `tr[td[1][normalize-space()='#1']]`.
- `cell(orderId, column)` looks up the column's position from its header text, then builds `.../td[n]`.
- `searchCustomer` sets the value and sends **one** `input` event with `JavascriptExecutor`. `sendKeys` sends one event, and one request, per letter, and the answers can arrive out of order.
- When no `ExpectedCondition` fits, write your own as a lambda: `wait.until(d -> ...)`.

## Review questions

1. Why do the tests create their own orders instead of using the existing ones?
2. When is it acceptable to use `nth()`?
3. What would you ask development for to make this table easier to test?
