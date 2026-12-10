# Playwright BDD — QA Automation Portfolio

End-to-end tests written in plain JavaScript, using Gherkin features run
through the `playwright-bdd` package on top of Playwright Test.

## What it covers

- **SauceDemo** — login (valid, locked-out and wrong-password cases),
  adding items to the cart, sorting by price, and completing checkout.
- **the-internet (Herokuapp)** — dropdown selection, checkboxes,
  dynamic loading (both examples) and file upload.
- **DemoQA** — filling and submitting the automation practice form and
  checking the confirmation modal.

The tests use the page object pattern: one small class per page under
`pages/`, step definitions under `steps/` that call those classes, and
Gherkin scenarios under `features/`.

## Prerequisites

- Node.js 20 or newer (developed on Node 24)
- `playwright-bdd` 9.2.1 and `@playwright/test` 1.65.2 (pinned in
  `package.json` — the two projects in this repo use the same Playwright
  version so they share one downloaded browser)

## Install

```bash
npm install
npx playwright install chromium
```

## How to run

```bash
npm test
```

That runs two steps, in order:

1. `npx bddgen` — reads the `.feature` files and the step definitions in
   `steps/` and generates plain Playwright Test files into `.features-gen/`.
   You never edit those generated files; change the feature or the steps
   and re-run `bddgen`.
2. `npx playwright test` — runs the generated tests. The HTML report lands
   in `playwright-report/` after the run.

To run just the generation step on its own (for example to check that a new
scenario wires up to a step definition):

```bash
npm run bddgen
```

To watch the browser instead of running headless:

```bash
HEADLESS=false npm test
```

## Sites used

All three are public demo sites made for practising test automation — no
real accounts, no real data. SauceDemo's login uses the site's own public
demo credentials (`standard_user` / `secret_sauce`); nothing here is a real
password.

- https://www.saucedemo.com
- https://the-internet.herokuapp.com
- https://demoqa.com/automation-practice-form
