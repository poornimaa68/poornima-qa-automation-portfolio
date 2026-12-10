const { INTERNET_URL } = require('../config/urls');

class FileUploadPage {
  constructor(page) {
    this.page = page;
    this.fileInput = page.locator('#file-upload');
    this.uploadButton = page.locator('#file-submit');
    this.uploadedFiles = page.locator('#uploaded-files');
  }

  async goto() {
    await this.page.goto(`${INTERNET_URL}/upload`);
  }

  async uploadFile(path) {
    await this.fileInput.setInputFiles(path);
    await this.uploadButton.click();
  }

  async getUploadedFileName() {
    return this.uploadedFiles.textContent();
  }
}

module.exports = { FileUploadPage };
