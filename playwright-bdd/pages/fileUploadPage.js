const { expect } = require('@playwright/test');

class FileUploadPage {
  constructor(page) {
    this.page = page;
    this.fileInput = page.locator('#file-upload');
    this.uploadButton = page.locator('#file-submit');
    this.uploadedFileName = page.locator('#uploaded-files');
  }

  async uploadFile(filePath) {
    // setInputFiles works on the hidden input directly, no need to drive
    // the OS file picker.
    await this.fileInput.setInputFiles(filePath);
    await this.uploadButton.click();
  }

  async expectUploadedFileName(fileName) {
    await expect(this.uploadedFileName).toBeVisible();
    await expect(this.uploadedFileName).toHaveText(fileName);
  }
}

module.exports = { FileUploadPage };
