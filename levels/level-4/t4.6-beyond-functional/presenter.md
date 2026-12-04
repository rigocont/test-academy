# Facilitator notes: T4.6 Quality beyond functional

## Before the workshop

- Install k6 and run `k6-example.js` against the store. The products threshold fails on purpose (the API takes 600 ms): use it in the demo.
- Ask participants to install k6 before the workshop or prepare a shared machine for them.

## Script (3 h)

1. **Presentation (30 min).** Performance with k6 (scenarios, thresholds, types of test), contract testing with Pact, security (what is QA's job and what is not), accessibility with axe. End with the tool evaluation method.
2. **Group case (60 min).** Run `k6-example.js`, read the result (p95, error rate, thresholds) and change the products threshold so it passes. Then raise the virtual users until you find the point where the p95 shoots up.
3. **Discussion (45 min).** Who should own the performance tests in your organization? Which tool would you evaluate and with what criteria? Write the weighted criteria before naming tools.
4. **Deliverable kick-off (45 min).** Each person starts their comparative evaluation with the template.

## Questions to spark discussion

- Have you chosen a tool because "everyone uses it"? How did it go?
- What does it cost to leave the tool you use today?
- Which production defect would a contract test have caught?

## Signs of a good deliverable

- The criteria and their weights were defined before the proof of concept.
- All candidates were tried with the same real case and the same time box.
- It includes the total cost: licenses, learning, maintenance and exit.

## Mentoring follow-up

The criterion is that the evaluation ends in a documented decision, even if it is to discard every option.
