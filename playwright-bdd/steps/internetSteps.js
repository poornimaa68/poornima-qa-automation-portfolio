const path = require('path');
const { createBdd } = require('playwright-bdd');
const { expect } = require('@playwright/test');
const config = require('../config/urls');
const { InternetDropdownPage } = require('../pages/internetDropdownPage');
const { InternetCheckboxesPage } = require('../pages/internetCheckboxesPage');
const { DynamicLoadingPage } = require('../pages/dynamicLoadingPage');
const { FileUploadPage } = require('../pages/fileUploadPage');

const { Given, When, Then } = createBdd();

Given('I open the dropdown page', async ({ page }) => {
  await page.goto(`${config.INTERNET_URL}/dropdown`);
});

When('I select option {string} from the dropdown', async ({ page }, option) => {
  const dropdownPage = new InternetDropdownPage(page);
  await dropdownPage.selectOption(option);
});

Then('option {string} should be selected', async ({ page }, option) => {
  const dropdownPage = new InternetDropdownPage(page);
  await dropdownPage.expectSelectedOption(option);
});

Given('I open the checkboxes page', async ({ page }) => {
  await page.goto(`${config.INTERNET_URL}/checkboxes`);
});

When('I check both checkboxes', async ({ page }) => {
  const checkboxesPage = new InternetCheckboxesPage(page);
  await checkboxesPage.checkAll();
});

When('I uncheck the first checkbox', async ({ page }) => {
  const checkboxesPage = new InternetCheckboxesPage(page);
  await checkboxesPage.toggleCheckbox(0);
});

Then('the first checkbox should be unchecked', async ({ page }) => {
  const checkboxesPage = new InternetCheckboxesPage(page);
  await checkboxesPage.expectCheckboxState(0, false);
});

Then('the second checkbox should be checked', async ({ page }) => {
  const checkboxesPage = new InternetCheckboxesPage(page);
  await checkboxesPage.expectCheckboxState(1, true);
});

Given('I open the dynamic loading example {int} page', async ({ page }, example) => {
  await page.goto(`${config.INTERNET_URL}/dynamic_loading/${example}`);
});

When('I click the Start button', async ({ page }) => {
  const loadingPage = new DynamicLoadingPage(page);
  await loadingPage.clickStart();
});

Then('{string} should appear', async ({ page }, expectedText) => {
  // The page object already waits for "Hello World!" specifically; this
  // step just keeps the wording natural in the feature file.
  const loadingPage = new DynamicLoadingPage(page);
  await loadingPage.waitForHello();
  await expect(loadingPage.helloText).toHaveText(expectedText);
});

Given('I open the file upload page', async ({ page }) => {
  await page.goto(`${config.INTERNET_URL}/upload`);
});

When('I upload the file {string}', async ({ page }, filePath) => {
  const uploadPage = new FileUploadPage(page);
  const absolutePath = path.join(process.cwd(), filePath);
  await uploadPage.uploadFile(absolutePath);
});

Then('the uploaded file name {string} should be displayed', async ({ page }, fileName) => {
  const uploadPage = new FileUploadPage(page);
  await uploadPage.expectUploadedFileName(fileName);
});
