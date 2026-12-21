# Selenium Java Framework

A Selenium Java framework in the structure taught in the Rahul Shetty Academy
Selenium Java course (Base Test / Page Objects / Abstract Components), adapted
in my own code to the public practice applications used in my other
frameworks: SauceDemo, OrangeHRM, DemoQA and The Internet.
Demo credentials only (published by those demo sites).

## Prerequisites
- Java 17
- Maven
- Chrome (default), Firefox or Edge

## How to run
```bash
cd selenium-java-framework
mvn test                                      # full suite (testSuites/testng.xml)
mvn test -Dsuite=testSuites/regression.xml    # regression group only
mvn test -Dsuite=testSuites/errorValidation.xml
mvn test -Dheadless=true                      # headless Chrome
mvn test -Dbrowser=firefox                    # browser from GlobalData.properties / CLI
```
Note: Surefire is configured with suite XML files, so `-Dtest=LoginTest`
does not select a single class — use a suite file, or run one class from
your IDE's TestNG runner.
Checkout test data uses SauceDemo's `standard_user` for both data rows:
`problem_user` has a deliberately broken checkout (the Last Name field
does not keep its input), so it cannot complete a happy-path checkout.
Extent report: `reports/index.html` after a run. Logs: `logs/automation.log`.

## Folder by folder: why and how

### `pom.xml`
Maven project definition at the root: Java 17, Selenium, TestNG,
WebDriverManager, ExtentReports, Jackson, Log4j2 and Surefire.
Surefire runs `${suite}` (default `testSuites/testng.xml`); switch suites
with `-Dsuite=testSuites/regression.xml`. Create/edit this first.

### `testSuites/`
Separate TestNG XML files per run type (full, regression, error validation)
instead of editing one suite file. Each registers the Listeners class.

### `src/main/java/com/poornima/qa/pageobjects/`
Page Object Model classes, one per page. Each owns its private locators and
exposes action methods. In this structure page objects live in `src/main`,
unlike the older `selenium-java/` project where they are under `src/test`.
Create a new class here for each new page; fix a broken locator in one place.

### `src/main/java/com/poornima/qa/AbstractComponents/`
`AbstractComponent` is the parent of every Page Object. It holds reusable
explicit waits (visibility, invisibility, clickable, text) and click/type
helpers, so pages do not repeat wait code. Create this first.

### `src/main/java/com/poornima/qa/resources/`
`GlobalData.properties` (browser, headless, URLs, waits) read by BaseTest,
and `ExtentReporterNG` which builds the Extent HTML report in `reports/`.

### `src/test/java/com/poornima/qa/TestComponents/`
`BaseTest` holds common test configuration: read GlobalData.properties,
launch Chrome/Firefox/Edge via WebDriverManager, maximise, set waits, open
the app, screenshot helper, teardown. Every test extends it.
`Listeners` creates an Extent entry per test and attaches a screenshot on
failure. `Retry` retries a flaky failed test once.

### `src/test/java/com/poornima/qa/data/`
Data-driven testing: `TestData.json` plus `DataReader`, which reads the JSON
with Jackson into `List<HashMap<String,String>>` for TestNG DataProviders.

### `src/test/java/com/poornima/qa/tests/`
TestNG test classes only: flow and assertions, Page Object calls, no
locators and no driver setup. One class per feature, `Test` suffix, listed
in the suite XML files.

### `src/test/resources/`
Non-Java runtime files: `log4j2.xml` and `upload/sample.txt` fixture.

### `reports/`
Generated Extent report and failure screenshots. Git-ignored except
`.gitkeep`; do not commit generated reports.

## Generated folders (git-ignored, do not create manually)
`target/`, `reports/*`, `logs/`, `test-output/`
