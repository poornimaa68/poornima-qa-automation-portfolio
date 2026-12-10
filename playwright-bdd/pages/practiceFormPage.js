const { expect } = require('@playwright/test');

class PracticeFormPage {
  constructor(page) {
    this.page = page;
    this.firstNameInput = page.locator('#firstName');
    this.lastNameInput = page.locator('#lastName');
    this.emailInput = page.locator('#userEmail');
    this.genderFemale = page.locator('label[for="gender-radio-2"]');
    this.mobileInput = page.locator('#userNumber');
    this.submitButton = page.locator('#submit');
    this.modalTitle = page.locator('#example-modal-sizes-title-lg');
    this.modal = page.locator('.modal-content');
  }

  async fillForm(details) {
    await this.firstNameInput.fill(details.firstName);
    await this.lastNameInput.fill(details.lastName);
    await this.emailInput.fill(details.email);
    await this.genderFemale.click();
    await this.mobileInput.fill(details.mobile);
  }

  async submit() {
    // The footer ad can sit on top of the submit button, so scroll it into
    // view first instead of force-clicking through it.
    await this.submitButton.scrollIntoViewIfNeeded();
    await this.submitButton.click();
  }

  async expectConfirmationModal() {
    await expect(this.modalTitle).toBeVisible();
    await expect(this.modalTitle).toHaveText('Thanks for submitting the form');
  }

  async expectModalContains(text) {
    await expect(this.modal).toContainText(text);
  }
}

module.exports = { PracticeFormPage };
