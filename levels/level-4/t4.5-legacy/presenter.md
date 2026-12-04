# Facilitator notes: T4.5 Automation in legacy systems

## Before the workshop

- Ask a participant to prepare a 5-minute description of a real legacy system: technology, how it is tested today and what hurts.
- Have an example of a golden master (a saved and compared report or JSON file) to show.

## Script (3 h)

1. **Presentation (30 min).** Characterization tests: pin down what the system does today, even if it is wrong. Seams to control and observe without touching the code. Quick wins for the first 4 weeks. Golden master and the strangler pattern.
2. **Group case (60 min).** The participant describes their system. The group proposes the first 3 seams, the 5 flows for the nightly smoke suite and the first metric.
3. **Presentation and critique (45 min).** Compare each group's proposals. Which seam is the safest? Which one needs permissions the team does not have?
4. **Deliverable kick-off (45 min).** Each person starts the adoption plan for a legacy system in their organization.

## Questions to spark discussion

- Which system in your organization does nobody want to touch? Why?
- If you could only automate 5 flows of that system, which would they be?
- What happens today when that system fails in production? Who finds out first?

## Signs of a good deliverable

- It starts with quick wins that can be measured within 4 weeks.
- The seams include their risk.
- It says what it needs from the team that owns the system (access, data, environments).

## Mentoring follow-up

The criterion is carrying out phase 0 and reporting its metric. Check the nightly smoke suite working in the 1:1 session.
