# Facilitator notes: T4.4 Standards and governance

## Before the workshop

- Ask each participant for 3 real problems they saw in test PRs last month.
- Prepare a demo repo with branch protection, `CODEOWNERS` and `eslint-plugin-playwright` configured.

## Script (3 h)

1. **Presentation (30 min).** A good standard is short, justified and verifiable by a machine. Go through the table of GitHub tools and show the demo repo: a PR blocked by a check, a review requested by `CODEOWNERS` and an ESLint error for `waitForTimeout`.
2. **Group case (60 min).** Put everyone's PR problems together. Classify them into three columns: solved with a standard, with a tool or with training. For the tool ones, write the exact rule.
3. **Presentation and critique (45 min).** Each group presents its 5 main rules. The rest ask "how is it verified?" and "what is the exception process?".
4. **Deliverable kick-off (45 min).** Each person starts their standards proposal with the template.

## Questions to spark discussion

- Which rule in your team does nobody follow? Why?
- What is checked by hand in every PR that a machine could check?
- Who can change the secrets or workflows of your repo today?

## Signs of a good deliverable

- Each rule says why it exists and how it is verified.
- At least 3 rules verified automatically.
- An exception process with expiration and a change history.

## Mentoring follow-up

The criterion is having at least 3 rules verified in a real repo. Review the repo in the 1:1 session.
