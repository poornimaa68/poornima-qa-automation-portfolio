const { test, expect } = require('@playwright/test');
const { DynamicLoadingPage } = require('../pages/dynamicLoadingPage');

test('example 1 shows Hello World after loading', async ({ page }) => {
  const loadingPage = new DynamicLoadingPage(page);
  await loadingPage.openExample(1);
  await loadingPage.clickStart();

  const text = await loadingPage.waitForHello();
  expect(text).toBe('Hello World!');
});

test('example 2 renders the Hello World text after loading', async ({ page }) => {
  const loadingPage = new DynamicLoadingPage(page);
  await loadingPage.openExample(2);
  await loadingPage.clickStart();

  // Example 2 hides the element in the DOM until it loads, unlike example 1,
  // so the same wait covers both — no separate handling needed.
  const text = await loadingPage.waitForHello();
  expect(text).toBe('Hello World!');
});
