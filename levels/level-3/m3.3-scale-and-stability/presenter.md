# Presenter notes: M3.3 Scale and stability

## Before the class

- Prepare a suite with the 4 flaky versions that are commented out in `lab.spec.ts` (uncomment them in a branch of yours).
- Run that suite with `--repeat-each=10 --workers=8` before the class so you know how many failures to expect.

## Session script

1. **Workers and parallelism (20 min).** `fullyParallel`, `workers` and `test.describe.configure({ mode })`. Show in the report how tests are spread across workers.
2. **Sharding (20 min).** `--shard=1/4`: each machine runs a part. Splitting by duration keeps one shard from taking twice as long.
3. **Live analysis (40 min).** Run the flaky suite with `--repeat-each=10 --workers=8`. For each failure, the group classifies it with the table of causes in the guide (shared data, fixed wait, list order, race with the initial load, dependency between tests).
4. **The 5 causes and their fix (20 min).** Fix one of each type live and run again.
5. **Retries and quarantine (20 min).** `retries` is a safety net, not a fix. A `flaky` test in the report is a bug with an owner. Quarantine with `test.fixme()` and a ticket, 2 weeks at most.

## Common mistakes

- Raising `retries` so CI turns green.
- Setting `mode: 'serial'` everywhere to avoid data problems.
- Measuring stability with a single run.

## Reference answers

1. `count()` reads the number of elements only once; `toHaveCount()` retries until it matches or time runs out.
2. The next tests in the group are skipped: you do not know whether they work.
3. It depends on the time goal and the cost: with a 10-minute goal, about 4 or 5 shards, plus each machine's startup time. You adjust by measuring.
4. When preparing data against unstable services that are not what is under test, or in CI as a safety net while the cause is being fixed.

## Wrap-up

In their real suite: `--repeat-each=10`, classify the failures and fix the 3 most frequent ones. Ask for the time before and after `fullyParallel`.
