# Facilitator notes: T4.1 Testability by design

## Before the workshop

- Ask each participant to bring the design (or the epic) of a feature for next quarter.
- If possible, invite an architect or SRE for the second half: the case gets much better with their point of view.

## Script (3 h)

1. **Presentation (30 min).** The 4 questions: control, observe, isolate, understand. Use the store as an example: `/api/reset` and `?delay=` are testability hooks; `X-Request-Id` is observability. Ask which labs would not exist without them.
2. **Group case (60 min).** Groups of 3. Each group takes a design and fills in the diagnosis table (✅/⚠️/❌ per component). At the end, each group picks the 2 proposals with the best cost-benefit ratio.
3. **Presentation and critique (45 min).** Each group presents in 8 minutes. The rest play the skeptical architect: "how much does it cost?", "who maintains it?", "what happens if we do not do it?".
4. **Deliverable kick-off (45 min).** Each person starts their proposal with the template. Walk around and review the diagnosis.

## Questions to spark discussion

- Which test in your current suite is slow only because there is no way to prepare the data?
- How many hours of manual regression would a data setup endpoint save?
- What can you never reproduce in a test environment? What would it take?

## Signs of a good deliverable

- It talks about the cost of not doing it in hours or defects, not in "quality".
- The proposals are small and concrete (an endpoint, a header, a flag), not "rewrite the system".
- It has real reviewers and an agreements section.

## Mentoring follow-up

In the 1:1 session, check who the proposal was presented to and what they answered. The criterion is that at least one proposal is included in the design.
