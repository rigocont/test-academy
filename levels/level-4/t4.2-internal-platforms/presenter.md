# Facilitator notes: T4.2 Internal automation platforms

## Before the workshop

- Ask 2 or 3 participants to share the folder structure of their framework (only the tree, no sensitive code).
- Have a minimal example of an internal npm package or a reusable workflow (`workflow_call`) ready.

## Script (3 h)

1. **Presentation (30 min).** What is shared and what is not. The 4 ways to share and their cost. Semantic versioning with an example: renaming a fixture is a MAJOR change. Adoption is earned with a pilot, not with an email.
2. **Group case (60 min).** Compare the frameworks' trees. Mark in one color what is repeated (login, base client, reporters, config) and in another what is specific to the product. Design the public API of a package with what is repeated.
3. **Presentation and critique (45 min).** Each group presents its package. Mandatory questions from the rest: who maintains it?, how is a version published?, what happens if a team needs something different?
4. **Deliverable kick-off (45 min).** Each person starts the design of their shared asset with the template.

## Questions to spark discussion

- How many times has the same login been written in your organization?
- What happened the last time someone changed a shared utility without warning?
- What is easier to adopt: a package or a template? Why?

## Signs of a good deliverable

- A small scope in version 1.0, with an explicit list of what it does not include.
- A named pilot team and a success metric.
- Owners, a support channel and a release process defined.

## Mentoring follow-up

The criterion is that a pilot team uses it in its CI. If after two mentoring sessions there is no pilot, review together whether the asset solves a real problem.
