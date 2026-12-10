const { INTERNET_URL } = require('../config/urls');

class DropdownPage {
  constructor(page) {
    this.page = page;
    this.dropdown = page.locator('#dropdown');
  }

  async goto() {
    await this.page.goto(`${INTERNET_URL}/dropdown`);
  }

  async selectOption(value) {
    await this.dropdown.selectOption(value);
  }

  async getSelectedOption() {
    return this.dropdown.inputValue();
  }
}

module.exports = { DropdownPage };
