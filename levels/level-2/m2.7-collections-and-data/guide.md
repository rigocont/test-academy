# M2.7 Collections and data (8 h)

## Objective

Handle test data from files and organize it with `Map` and `Set`.

## Live session (1.5 h)

| Time | Topic |
|---|---|
| 20 min | Test data: in the code, in files or generated |
| 25 min | Reading JSON and CSV with `fs` |
| 25 min | `Map` and `Set`: when they beat an array or an object |
| 20 min | Unique data for parallel tests: `framework/data/generators.ts` |

## Key concepts

```ts
import { readFileSync } from 'node:fs';
const users = JSON.parse(readFileSync('data/users.json', 'utf-8'));

const byCategory = new Map<string, Product[]>();   // key → value, keeps the order
byCategory.set('home', [mug]);
byCategory.get('home');

const seen = new Set<number>();                     // values without repeats
seen.add(3); seen.has(3);                           // true
[...new Set([1, 1, 2])];                            // [1, 2]
```

| You need | Use |
|---|---|
| An ordered list | Array |
| To look up by key many times | `Map` |
| To know whether something already appeared | `Set` |
| A record with fixed fields | Object with an `interface` |

**Generated data:** `uniqueCustomer()` builds a name that is never repeated across tests or
runs. For more variety you can use a library like `@faker-js/faker`.

## Lab (4 h + 2 h of practice)

Complete `exercise.ts` and run `npx playwright test m2.7`. Your `readCsv` is reused in M2.13.

## Review questions

1. When is it better to keep test data in a file and not in the code?
2. What advantage does `Map` have over an object for grouping?
