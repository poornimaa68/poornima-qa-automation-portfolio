const { test, expect } = require('@playwright/test');
const { LoginPage } = require('../pages/loginPage');
const { InventoryPage } = require('../pages/inventoryPage');
const { CartPage } = require('../pages/cartPage');
const { CheckoutPage } = require('../pages/checkoutPage');

test.beforeEach(async ({ page }) => {
  const loginPage = new LoginPage(page);
  await loginPage.goto();
  await loginPage.loginAs('standard_user', 'secret_sauce');
});

test('add two items and check out end to end', async ({ page }) => {
  const inventory = new InventoryPage(page);
  const cart = new CartPage(page);
  const checkout = new CheckoutPage(page);

  await inventory.addProductToCart('Sauce Labs Backpack');
  await inventory.addProductToCart('Sauce Labs Bike Light');
  expect(await inventory.getCartBadgeCount()).toBe(2);

  await inventory.openCart();
  const items = await cart.getItemNames();
  expect(items).toContain('Sauce Labs Backpack');
  expect(items).toContain('Sauce Labs Bike Light');

  await cart.clickCheckout();
  await checkout.fillDetails('Jane', 'Doe', '12345');
  await checkout.finishCheckout();

  const header = await checkout.getConfirmationHeader();
  expect(header).toBe('Thank you for your order!');
});

test('sorting price low to high puts the cheapest product first', async ({ page }) => {
  const inventory = new InventoryPage(page);

  await inventory.sortBy('lohi');
  const firstName = await inventory.getFirstProductName();
  // The onesie is the cheapest item on the site at $7.99.
  expect(firstName).toBe('Sauce Labs Onesie');
});
