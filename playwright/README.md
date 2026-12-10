# Playwright Automation

End-to-end tests written in plain JavaScript with [Playwright](https://playwright.dev), using the page object pattern. Everything runs against public demo sites, so there is nothing to set up on the application side — just install and run.

## What it covers

- **SauceDemo** (`saucedemo.com`) — login (valid, locked-out and wrong-password cases), adding products to the cart, sorting, and a full checkout flow.
- **The Internet** (`the-internet.herokuapp.com`) — dropdown selection, checkboxes, dynamic loading, and file upload.
- **DemoQA** (`demoqa.com`) — filling and submitting the automation practice form.
- **OrangeHRM demo** (`opensource-demo.orangehrmlive.com`) — login and reaching the dashboard.

## Prerequisites

- Node.js 18 or newer
- npm (comes with Node)

## Install

```bash
npm install
npx playwright install chromium
```

## How to run

```bash
# run everything headless
npx playwright test

# run with a visible browser
npx playwright test --headed

# run a single spec
npx playwright test tests/login.spec.js
```

Test reports land in `playwright-report/` after a run; traces and screenshots are only captured when a test fails or is retried.

## Sites used

All four sites are public demos with their own published demo logins (for example `standard_user` / `secret_sauce` on SauceDemo). No real accounts or personal data are used anywhere in this project.
