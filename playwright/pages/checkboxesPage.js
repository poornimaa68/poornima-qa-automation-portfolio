const { INTERNET_URL } = require('../config/urls');

class CheckboxesPage {
  constructor(page) {
    this.page = page;
    this.checkboxes = page.locator('#checkboxes input[type="checkbox"]');
  }

  async goto() {
    await this.page.goto(`${INTERNET_URL}/checkboxes`);
  }

  async toggleCheckbox(index) {
    await this.checkboxes.nth(index).click();
  }

  async isChecked(index) {
    return this.checkboxes.nth(index).isChecked();
  }
}

module.exports = { CheckboxesPage };
