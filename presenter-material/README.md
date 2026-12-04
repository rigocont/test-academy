![Testing Practice · Test Automation Academy](../assets/brand/banner.jpg)

# Presentation material

PDFs ready for whoever teaches each class, and the academy's executive presentation.

| File | For whom |
|---|---|
| [`academy-executive-presentation.pdf`](academy-executive-presentation.pdf) | Managers and account heads: plan, timing, goals, milestones, benefits and investment |
| `level-0/` to `level-3/` | Presenters: one PDF per class (M0.1 to M3.12) |
| `level-4/` | Facilitators: one PDF per workshop (T4.1 to T4.6) |

## What each class PDF contains

1. **Slides to project:** cover, objective, agenda with times, concepts and code,
   practice (lab), review questions and wrap-up.
2. **Presenter notes** (at the end, not projected): preparation before the class, script
   for each block of the agenda, common learner mistakes, reference answers and wrap-up.

## How they are generated

The PDFs are not edited by hand. They come from two files per class:

- `levels/<level>/<class>/guide.md` → slides
- `levels/<level>/<class>/presenter.md` → presenter notes

and the executive presentation comes from `docs/executive-presentation.html`.

```bash
npm run pdfs                    # regenerates everything
npm run pdfs -- m2.3 m3.5       # only those classes
npm run pdfs -- executive       # only the executive presentation
```

If you change a guide or its notes, regenerate its PDF and push it in the same PR.
