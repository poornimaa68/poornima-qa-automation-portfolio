# QA Automation Portfolio — Poornima Kanagaraj

A hands-on automation portfolio: four small frameworks, same set of public
practice sites, two languages. Built to show how I structure real test
automation work — page objects, explicit waits, BDD where it earns its keep,
and plain test code where it doesn't.

## The four projects

| Project | Stack | Style |
|---|---|---|
| [selenium-java-bdd](selenium-java-bdd/) | Java 17, Selenium 4, Cucumber 7, TestNG, WebDriverManager, Allure, Log4j2 | BDD — Gherkin features + step definitions |
| [selenium-java](selenium-java/) | Java 17, Selenium 4, TestNG, WebDriverManager, Allure, ExtentReports, Log4j2 | Plain TestNG tests, no Cucumber |
| [playwright-bdd](playwright-bdd/) | Node.js, Playwright, playwright-bdd | BDD in JavaScript, run through Playwright Test |
| [playwright](playwright/) | Node.js, @playwright/test | Playwright Test, no BDD |

Every project automates the same kind of flows on the same demo sites, so
the four can be compared side by side: login (valid / locked-out / wrong
password), add-to-cart and checkout end to end, dropdowns, checkboxes,
dynamic loading waits, file upload, and a practice form.

## Sites used

All of them are public demo sites built for practising automation — no real
accounts, no real data:

- https://www.saucedemo.com — login, cart, checkout
- https://the-internet.herokuapp.com — dropdown, checkboxes, dynamic loading, file upload, hovers
- https://demoqa.com/automation-practice-form — form fill and submit
- https://opensource-demo.orangehrmlive.com — login and dashboard

The only credentials in this repo are the ones those sites publish
themselves for demo use (`standard_user` / `secret_sauce` on SauceDemo,
`Admin` / `admin123` on OrangeHRM). There is nothing else to log in with.

## How to run

Each project has its own README with the exact commands. Short version:

```bash
# Selenium Java (either project)
cd selenium-java-bdd     # or selenium-java
mvn test

# Playwright (either project)
cd playwright            # or playwright-bdd
npm install
npx playwright install chromium
npx playwright test      # or: npm test (playwright-bdd runs bddgen first, then playwright test)
```

Run headed (watch the browser) with `-Dheadless=false` for the Maven
projects and `HEADLESS=false npm test` for the Playwright ones.

## Reporting and logging (Selenium projects)

- **Allure** — both Java projects write `target/allure-results`; view with
  `allure serve target/allure-results`.
- **ExtentReports** — `selenium-java` also writes a single HTML report to
  `test-output/ExtentReport.html`.
- **Log4j2** — both Java projects log to the console and to
  `logs/automation.log`.

## What I was aiming for

- Page Object Model everywhere, so a locator change is a one-line fix.
- Explicit waits only — no `Thread.sleep`, no implicit waits.
- BDD only where the readable feature file adds something (the checkout
  flow); plain tests everywhere else.
- Small, boring, readable code. If a helper is only used once, it lives
  next to the test that uses it instead of in a shared utility.
