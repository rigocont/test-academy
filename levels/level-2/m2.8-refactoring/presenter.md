# Presenter notes: M2.8 Reading and refactoring someone else's code

## Before the class

- Open `m2.8-refactoring/lab.spec.ts`: it is the code with code smells.
- Pick a real PR (from a learner, with permission) for the live review.

## Session script

1. **Code smells (25 min).** Project `lab.spec.ts` and ask them to call out every smell they see. Write them into the table from the guide. Get to at least 6.
2. **Refactoring safely (25 min).** Run the tests, change one thing (a copied login for the fixture), run again. Repeat with another change. Insist: never two changes between runs.
3. **Live PR review (30 min).** Review the chosen PR with the smells table. Write the comments on GitHub in front of the group.
4. **Useful comments (10 min).** What, why and a suggestion. Compare "this is wrong" with the example from the guide.

## Common mistakes

- Refactoring everything at once and not knowing which change broke the test.
- Changing the behavior (what the test checks) while refactoring.
- Review comments that impose personal taste without explaining the risk.

## Reference answers

1. Because you would not know whether the failure comes from your change or was already there; first fix it, then improve it.
2. By making each new test check a single behavior and making sure two tests do not always fail for the same reason.

## Wrap-up

First they list the smells in the PR, then they refactor, and finally they review a classmate's PR.
