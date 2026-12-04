# Presenter notes: M3.10 Root cause analysis

## Before the class

- Prepare a real escaped defect (anonymized) with its timeline for the case.
- Have a trace with a network failure and another with a frontend failure to compare.

## Session script

1. **Classify before investigating (20 min).** Test, product or environment? Go through the table of questions in the guide.
2. **Tools (25 min).** Trace (actions, network, console), backend logs with X-Request-Id. Compare the two traces: in one the API returns 500 (backend), in the other the API answers correctly and the screen shows something else (frontend).
3. **Intermittent bugs (20 min).** Reproduce with `--repeat-each`, slow CPU (in DevTools, *Performance* > *CPU throttling*) and slow network. Write down the frequency before investigating.
4. **Real case (25 min).** Do the 5 whys of the escaped defect. Stop the group when the action is "be more careful" and ask for a concrete action: a test, a validation, an alert or a process change.

## Common mistakes

- Confusing the trigger (Friday's deploy) with the root cause (no contract test).
- Actions with no owner or date.
- Not answering why the suite did not catch the defect.

## Reference answers

1. Examples: frontend (the button changed its text), backend (the API that enables the button returned an error), environment (the service was slow because of load), test (ambiguous locator).
2. Because a network error can also appear inside an assertion message; classifying it as an assertion would send people to investigate in the wrong place.
3. The trigger is the event that made the problem visible; the root cause is the condition that allowed it to exist.

## Wrap-up

Deliverable: RCA of a real defect from their team using the template.
