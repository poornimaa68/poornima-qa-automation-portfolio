# Selenium Java — TestNG Practice Suite

A small Selenium 4 + TestNG suite written against public demo sites. It is the
practice project in my QA automation portfolio: login, cart and checkout,
dropdowns, checkboxes, dynamic loading, file upload, a practice form, and an
HRM dashboard.

## What it covers

| Site | Tests |
| --- | --- |
| [SauceDemo](https://www.saucedemo.com) | Valid / locked-out / wrong-password login, add to cart, sort low-to-high, full checkout |
| [The Internet](https://the-internet.herokuapp.com) | Dropdown selection, checkboxes, dynamic loading (both examples), file upload |
| [DemoQA](https://demoqa.com/automation-practice-form) | Practice form fill and confirmation modal |
| [OrangeHRM](https://opensource-demo.orangehrmlive.com) | Valid and invalid login, dashboard check |

All logins used here are the sites' own published demo credentials
(`standard_user` / `secret_sauce` on SauceDemo, `Admin` / `admin123` on
OrangeHRM) — nothing real, nothing personal.

## Prerequisites

- Java 17
- Maven 3.8+

## How to run

```bash
mvn test
```

That runs the whole suite through `testng.xml`. To run a single class:

```bash
mvn -Dtest=com.poornima.qa.tests.LoginTests test
```

Headless mode (handy on CI, or when you don't want a browser window popping up):

```bash
mvn test -Dheadless=true
```

## Layout

```
src/test/java/com/poornima/qa/
├── base/      BaseTest — driver setup/teardown, shared wait helpers
├── utils/     Config — site URLs
├── pages/     Page objects, one class per page
└── tests/     TestNG test classes, grouped smoke / regression
src/test/resources/upload/
└── sample.txt — file used by the upload test
```

## Reports

- **Allure** — results are written to `target/allure-results` on every run.
  View them with:

  ```bash
  allure serve target/allure-results
  ```

  (Needs the Allure command-line tool installed separately.) The AspectJ
  weaver javaagent in the surefire config is what makes the TestNG adapter
  pick up the run — without it, no `allure-results` are written.
- **ExtentReports** — a single HTML report at
  `test-output/ExtentReport.html`, written by the TestNG listener in
  `src/test/java/com/poornima/qa/listeners/ExtentReportListener.java`.
  Open it in any browser after the run.

## Logging

Log4j2 writes to the console and to `logs/automation.log` (configured in
`src/test/resources/log4j2.xml`). The log has the meaningful steps — browser
start, navigation, login submitted, checkout complete — and failures at error
level. `logs/` is git-ignored, so log files are never committed.

- Every wait is an explicit `WebDriverWait` — no `Thread.sleep` anywhere.
- Page objects keep locators private and expose small methods that read like
  the steps a tester would actually take.
- The demo sites are third-party and can change; if a locator breaks, the
  page class is the only place that needs fixing.
