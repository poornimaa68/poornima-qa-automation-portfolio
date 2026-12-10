# Selenium Java BDD — QA Automation Portfolio

UI automation practice project covering login, cart and checkout, dropdowns,
checkboxes, dynamic loading, file upload, a practice form and a dashboard
login — written with Selenium 4, Cucumber-JVM 7 and TestNG.

## What it covers

| Site | What is tested |
| --- | --- |
| [SauceDemo](https://www.saucedemo.com) | Valid / locked-out / wrong-password login, add to cart, sort, checkout end to end |
| [The Internet](https://the-internet.herokuapp.com) | Dropdown, checkboxes, dynamic loading (both examples), file upload |
| [DemoQA](https://demoqa.com/automation-practice-form) | Practice form fill and confirmation modal |
| [OrangeHRM demo](https://opensource-demo.orangehrmlive.com) | Valid and invalid login, dashboard landing |

All four are public demo sites. The logins used (`standard_user` /
`secret_sauce`, `Admin` / `admin123`) are the sites' own published demo
credentials — no real accounts, no personal data anywhere in this project.

## Prerequisites

- Java 17
- Maven 3.9+
- Chrome (WebDriverManager downloads the matching ChromeDriver automatically)

## How to run

```bash
mvn test
```

Run headless (useful on CI or a machine without a display):

```bash
mvn test -Dheadless=true
```

Run a single feature or tag:

```bash
mvn test -Dcucumber.features=src/test/resources/features/saucedemo_login.feature
mvn test -Dcucumber.filter.tags="@smoke"
```

## Reports

- Cucumber HTML report: `target/cucumber-report.html`
- Screenshots of failed scenarios: `target/screenshots/`
- **Allure** — results are written to `target/allure-results` on every run
  (via the `allure-cucumber7-jvm` plugin in `TestRunner`). View them with:

  ```bash
  allure serve target/allure-results
  ```

  (Needs the Allure command-line tool installed separately.)

## Logging

Log4j2 writes to the console and to `logs/automation.log` (configured in
`src/test/resources/log4j2.xml`). The log has the meaningful steps — browser
start, login submitted, checkout complete — and failures at error level.
`logs/` is git-ignored, so log files are never committed.

## Structure

```
src/test/java/com/poornima/qa/
  utils/    DriverFactory.java, Config.java
  pages/    one page class per page (Page Object Model)
  steps/    Cucumber step definitions + Hooks
  runners/  TestRunner.java (TestNG + Cucumber)
src/test/resources/
  features/ one .feature file per area
  upload/   sample.txt used by the file-upload test
```

## Notes

- No `Thread.sleep` anywhere — every wait is an explicit `WebDriverWait`.
- One driver per thread (`ThreadLocal`), so scenarios can run in parallel
  later without sharing browser state.
- The OrangeHRM demo site is slow to load first thing in the morning, so the
  dashboard check waits for the heading rather than assuming it is there.
