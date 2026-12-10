const { test, expect } = require('@playwright/test');
const { PracticeFormPage } = require('../pages/practiceFormPage');

test('fill the practice form and get the confirmation modal', async ({ page }) => {
  const formPage = new PracticeFormPage(page);
  await formPage.goto();

  await formPage.fillForm({
    firstName: 'Jane',
    lastName: 'Doe',
    email: 'jane.doe@example.com',
    gender: 2,
    mobile: '5551234567',
    address: '123 Main Street',
  });
  await formPage.submitForm();

  const title = await formPage.getModalTitle();
  expect(title).toContain('Thanks for submitting the form');
});
