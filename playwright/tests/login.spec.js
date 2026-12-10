const { test, expect } = require('@playwright/test');
const { LoginPage } = require('../pages/loginPage');

test.beforeEach(async ({ page }) => {
  const loginPage = new LoginPage(page);
  await loginPage.goto();
});

test('valid login takes you to the inventory page', async ({ page }) => {
  const loginPage = new LoginPage(page);
  await loginPage.loginAs('standard_user', 'secret_sauce');

  await expect(page.locator('.inventory_list')).toBeVisible();
  await expect(page).toHaveURL(/inventory/);
});

test('locked out user sees the locked out error', async ({ page }) => {
  const loginPage = new LoginPage(page);
  await loginPage.loginAs('locked_out_user', 'secret_sauce');

  const message = await loginPage.getErrorMessage();
  expect(message).toContain('locked out');
});

test('wrong password shows an error and stays on the login page', async ({ page }) => {
  const loginPage = new LoginPage(page);
  await loginPage.loginAs('standard_user', 'wrong_password');

  const message = await loginPage.getErrorMessage();
  expect(message).toContain('Username and password do not match');
  await expect(page.locator('#login-button')).toBeVisible();
});
