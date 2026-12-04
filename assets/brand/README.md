# Academy visual identity

![Banner](banner.jpg)

Taken from `AQUA_Executive_Deck.pptx` (Testing Practice), so the academy's material looks like the
rest of the practice's presentations.

| Token | Color | Use |
|---|---|---|
| Blue | `#0058AB` | Primary: labels, links, numbers, Level 1 |
| Cyan | `#1DB8F2` | Vibrant accent: highlights, bars, Level 2 |
| Navy | `#121A38` | Dark panels, code blocks, closing slide |
| Teal | `#00828E` | Level 0 |
| Orange | `#BE4D00` | Level 3 |
| Wine | `#8F3237` | Level 4 |
| Ink / muted | `#212121` / `#5F6368` | Body and secondary text |
| Panel / line | `#EEF4FA` / `#C9D6E6` | Light-blue panels and borders |

- **Font:** Ubuntu (300, 400, 500, 700) and Ubuntu Mono, in `fonts/` under the Ubuntu Font Licence 1.0 (`fonts/UFL.txt`).
- **Slides:** white background, title in navy, small blue spade at the top right (`spade.svg`), footer
  "Testing Practice · Test Automation Academy" on the left.
- **Cover:** the blurred blue photo of the AQUA deck (`cover.jpg`) with a navy overlay and white text.
- **Closing:** navy background with cyan and blue bars.

- **Markdown docs:** each main README and document starts with `banner.jpg` (source: `banner.html`).

`brand.css` holds the tokens and fonts. `scripts/pdf-styles.css` (class PDFs) and
`docs/executive-presentation.html` use them.
