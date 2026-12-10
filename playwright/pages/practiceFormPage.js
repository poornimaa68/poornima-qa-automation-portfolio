const { DEMOQA_URL } = require('../config/urls');

class PracticeFormPage {
  constructor(page) {
    this.page = page;
    this.firstNameInput = page.locator('#firstName');
    this.lastNameInput = page.locator('#lastName');
    this.emailInput = page.locator('#userEmail');
    this.mobileInput = page.locator('#userNumber');
    this.addressInput = page.locator('#currentAddress');
    this.submitButton = page.locator('#submit');
    this.modalTitle = page.locator('#example-modal-sizes-title-lg');
  }

  async goto() {
    await this.page.goto(DEMOQA_URL);
  }

  async fillForm(details) {
    await this.firstNameInput.fill(details.firstName);
    await this.lastNameInput.fill(details.lastName);
    await this.emailInput.fill(details.email);
    // Gender is a radio with a label, so click the label text rather than
    // the hidden input — that is also how a real user would do it.
    await this.page.locator(`label[for="gender-radio-${details.gender}"]`).click();
    await this.mobileInput.fill(details.mobile);
    await this.addressInput.fill(details.address);
  }

  async submitForm() {
    // The fixed footer can cover the submit button on smaller viewports,
    // so scroll it into view before clicking.
    await this.submitButton.scrollIntoViewIfNeeded();
    await this.submitButton.click();
  }

  async getModalTitle() {
    return this.modalTitle.textContent();
  }
}

module.exports = { PracticeFormPage };
