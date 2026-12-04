# Presenter notes: M2.15 Applied test design

## Before the class

- Have the `TRANSITIONS` object from `app/orders.mjs` ready to check the table at the end (do not show it before).
- Bring a real user story (with no sensitive data) for the last block.

## Session script

1. **Boundaries and partitions (20 min).** Quick review with the quantity from 1 to 10. Ask how many tests are needed (4: 0, 1, 10, 11) and why not 10.
2. **State transitions (25 min).** Draw the order diagram. Fill in the first row of the table together (pending → ...). Ask what code an invalid transition should return (409).
3. **Decision tables (25 min).** Example: free shipping if the total is over $1,000 **and** the customer is a frequent one, or if there is a coupon. Build the combinations and see which ones collapse into the same result.
4. **From the story to the list of tests (20 min).** With the real story, have the group propose tests and say which technique each one uses.

## Common mistakes

- Testing only the valid transitions.
- Testing the 20 invalid ones by hand instead of generating them from the table.
- Starting from the implementation (`TRANSITIONS`) instead of the requirement: if the code has the bug, the test copies it.

## Reference answers

1. By applying techniques (partitions, boundaries, transitions, decision tables) to the requirements and reviewing the coverage matrix by risk, not by number of tests.
2. Four: 0 and 1 (lower boundary), 10 and 11 (upper boundary). You can add a middle value as the representative of the valid partition.

## Wrap-up

First the diagram and the table in the PR, then the code. The 25 combinations are written only once with a loop.
