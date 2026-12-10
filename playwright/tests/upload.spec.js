const path = require('path');
const { test, expect } = require('@playwright/test');
const { FileUploadPage } = require('../pages/fileUploadPage');

test('upload a file and see its name on the confirmation page', async ({ page }) => {
  const uploadPage = new FileUploadPage(page);
  await uploadPage.goto();

  const filePath = path.join(__dirname, '..', 'test-data', 'sample.txt');
  await uploadPage.uploadFile(filePath);

  const uploadedName = await uploadPage.getUploadedFileName();
  expect(uploadedName).toContain('sample.txt');
});
