# Presenter notes: M2.16 Severity, priority and coverage

## Before the class

- Bring 5 real defects (anonymized) to classify as a group.
- Have the coverage matrix template in a shared sheet.

## Session script

1. **Severity vs priority (20 min).** Classify the 5 defects. Look for at least one with high severity and low priority, and one the other way around (the misspelled logo on the home page).
2. **Coverage matrix (25 min).** Fill in 3 rows of the orders module with the tests they already wrote. Leave a gap on purpose.
3. **What to automate (25 min).** With the table in the guide, each person classifies 5 manual tests from their work: automate now, later or never. Discuss the disagreements.
4. **Presenting coverage (20 min).** How to show it to the team: by risk and by requirement, not by number of tests. Practice a 1-minute explanation.

## Common mistakes

- Using severity and priority as synonyms.
- Measuring coverage by number of tests.
- Wanting to automate everything, including what changes every week.

## Reference answers

1. Severity is the technical impact; priority is the business urgency. Example: the misspelled logo on the home page has low severity and high priority.
2. When every requirement and high risk has tests that cover it at the right layer, and the remaining gaps are identified and accepted.
3. Personal answer. Look for them to name the technique that would have caught the bug (for example, a boundary value).

## Wrap-up

Present Project 2B: API layer, data-driven tests, the 25 transitions, 5 UI + API tests, the coverage matrix and a defect report with severity and priority.
