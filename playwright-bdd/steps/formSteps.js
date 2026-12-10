const { createBdd } = require('playwright-bdd');
const config = require('../config/urls');
const { PracticeFormPage } = require('../pages/practiceFormPage');

const { Given, When, Then } = createBdd();

Given('I open the practice form page', async ({ page }) => {
  await page.goto(config.DEMOQA_URL);
});

When('I fill in the practice form', async ({ page }) => {
  // Demo data only — the form needs a valid-looking email and a 10-digit
  // mobile number, so these values are fixed on purpose.
  const formPage = new PracticeFormPage(page);
  await formPage.fillForm({
    firstName: 'Jane',
    lastName: 'Doe',
    email: 'jane.doe@example.com',
    mobile: '9876543210',
  });
});

When('I submit the form', async ({ page }) => {
  const formPage = new PracticeFormPage(page);
  await formPage.submit();
});

Then('the confirmation modal should be visible', async ({ page }) => {
  const formPage = new PracticeFormPage(page);
  await formPage.expectConfirmationModal();
});

Then('the modal should show {string}', async ({ page }, expectedText) => {
  const formPage = new PracticeFormPage(page);
  await formPage.expectModalContains(expectedText);
});
