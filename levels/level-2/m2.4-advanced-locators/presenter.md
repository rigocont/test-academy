# Presenter notes: M2.4 Advanced locators and strategy

## Before the class

- Open `/orders.html` in the store (you need to log in) and the stub of `framework/pages/OrdersPage.ts`.
- Create an order through the API with a unique customer for the demo, so you do not depend on the seed data.

## Session script

1. **Tables (20 min).** `getByRole('table', { name: 'Orders' })`, rows in `tbody tr`, cells by role. Show the roles in the DevTools accessibility tab.
2. **`filter`, `exact` and `nth` (25 min).** Look for the "#1" row without `exact: true` and show that it also matches "#12". Work out the "Status" column by reading the headers instead of assuming it is the third one.
3. **Dialogs and pagination (20 min).** Open an order's details (`<dialog>`) and search inside the dialog. Page through with "Next" until you find an order.
4. **Asking for testability (25 min).** Exercise: what would they ask development for on this table? (`aria-label` on the table, a `data-testid` per row with the order id, clear headers). Rehearse how to ask for it in a ticket.

## Common mistakes

- Using the seed orders: another test running in parallel changes their status.
- Working out columns with fixed indexes.
- Searching the whole page for something that is inside the dialog.

## Reference answers

1. Because other tests running in parallel may modify the existing orders; with their own data the result does not depend on the order or on other tests.
2. When the position is the data: column N worked out from the header, or the first element of a sorted list being checked.
3. An accessible name for the table, column headers, and a `data-testid` or attribute with the order id on each row.

## Wrap-up

`cell()` must work out the position by reading the headers: it is the main review criterion.
