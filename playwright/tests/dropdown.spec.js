const { test, expect } = require('@playwright/test');
const { DropdownPage } = require('../pages/dropdownPage');

test('select Option 2 from the dropdown', async ({ page }) => {
  const dropdownPage = new DropdownPage(page);
  await dropdownPage.goto();

  await dropdownPage.selectOption('2');
  expect(await dropdownPage.getSelectedOption()).toBe('2');
});
