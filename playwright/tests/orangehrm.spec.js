const { test, expect } = require('@playwright/test');
const { OrangeLoginPage } = require('../pages/orangeLoginPage');

test('valid login reaches the dashboard', async ({ page }) => {
  const loginPage = new OrangeLoginPage(page);
  await loginPage.goto();
  await loginPage.loginAs('Admin', 'admin123');

  await expect(loginPage.dashboardHeading).toBeVisible();
});

test('invalid login shows an error message', async ({ page }) => {
  const loginPage = new OrangeLoginPage(page);
  await loginPage.goto();
  await loginPage.loginAs('Admin', 'wrong_password');

  const message = await loginPage.getErrorMessage();
  expect(message).toContain('Invalid credentials');
});
