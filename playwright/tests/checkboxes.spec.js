const { test, expect } = require('@playwright/test');
const { CheckboxesPage } = require('../pages/checkboxesPage');

test('check both boxes, then uncheck the first', async ({ page }) => {
  const checkboxesPage = new CheckboxesPage(page);
  await checkboxesPage.goto();

  // The page loads with the second box already checked, so toggle each one
  // only if it needs it — clicking blindly would end up flipping the wrong state.
  if (!(await checkboxesPage.isChecked(0))) {
    await checkboxesPage.toggleCheckbox(0);
  }
  if (!(await checkboxesPage.isChecked(1))) {
    await checkboxesPage.toggleCheckbox(1);
  }

  expect(await checkboxesPage.isChecked(0)).toBe(true);
  expect(await checkboxesPage.isChecked(1)).toBe(true);

  await checkboxesPage.toggleCheckbox(0);
  expect(await checkboxesPage.isChecked(0)).toBe(false);
  expect(await checkboxesPage.isChecked(1)).toBe(true);
});
