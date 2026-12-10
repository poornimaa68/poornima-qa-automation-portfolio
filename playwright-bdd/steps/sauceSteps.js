const { createBdd } = require('playwright-bdd');
const { expect } = require('@playwright/test');
const config = require('../config/urls');
const { SauceLoginPage } = require('../pages/sauceLoginPage');
const { SauceInventoryPage } = require('../pages/sauceInventoryPage');
const { SauceCartPage } = require('../pages/sauceCartPage');
const { SauceCheckoutPage } = require('../pages/sauceCheckoutPage');

const { Given, When, Then } = createBdd();

// Page objects are cheap wrappers around the same page, so each step just
// builds the one it needs instead of sharing them through a world object.

Given('I open the SauceDemo login page', async ({ page }) => {
  await page.goto(config.SAUCE_URL);
});

Given('I am logged in to SauceDemo as {string}', async ({ page }, username) => {
  const loginPage = new SauceLoginPage(page);
  const inventoryPage = new SauceInventoryPage(page);
  await page.goto(config.SAUCE_URL);
  await loginPage.loginAs(username, 'secret_sauce');
  await inventoryPage.expectLoaded();
});

When('I log in with username {string} and password {string}', async ({ page }, username, password) => {
  const loginPage = new SauceLoginPage(page);
  await loginPage.loginAs(username, password);
});

Then('I should see the inventory page', async ({ page }) => {
  const inventoryPage = new SauceInventoryPage(page);
  await inventoryPage.expectLoaded();
});

Then('I should see the error message {string}', async ({ page }, expectedMessage) => {
  const loginPage = new SauceLoginPage(page);
  await loginPage.expectErrorMessage(expectedMessage);
});

When('I add {string} to the cart', async ({ page }, productName) => {
  const inventoryPage = new SauceInventoryPage(page);
  await inventoryPage.addProductToCart(productName);
});

When('I open the cart', async ({ page }) => {
  const inventoryPage = new SauceInventoryPage(page);
  await inventoryPage.openCart();
});

Then('the cart should contain {int} items', async ({ page }, count) => {
  const cartPage = new SauceCartPage(page);
  await cartPage.expectItemCount(count);
});

When('I proceed to checkout', async ({ page }) => {
  const cartPage = new SauceCartPage(page);
  await cartPage.proceedToCheckout();
});

When('I fill in the checkout details with first name {string}, last name {string} and postal code {string}', async ({ page }, firstName, lastName, postalCode) => {
  const checkoutPage = new SauceCheckoutPage(page);
  await checkoutPage.fillDetails(firstName, lastName, postalCode);
});

When('I finish the checkout', async ({ page }) => {
  const checkoutPage = new SauceCheckoutPage(page);
  await checkoutPage.finishCheckout();
});

Then('I should see the order confirmation {string}', async ({ page }, expectedText) => {
  const checkoutPage = new SauceCheckoutPage(page);
  await checkoutPage.expectOrderComplete(expectedText);
});

When('I sort the products by {string}', async ({ page }, optionLabel) => {
  const inventoryPage = new SauceInventoryPage(page);
  await inventoryPage.sortBy(optionLabel);
});

Then('the products should be sorted from lowest to highest price', async ({ page }) => {
  const inventoryPage = new SauceInventoryPage(page);
  const prices = await inventoryPage.getPrices();
  const sorted = [...prices].sort((a, b) => a - b);
  expect(prices).toEqual(sorted);
});
