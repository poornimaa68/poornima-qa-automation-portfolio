const { expect } = require('@playwright/test');

class InternetDropdownPage {
  constructor(page) {
    this.page = page;
    this.dropdown = page.locator('#dropdown');
  }

  async selectOption(value) {
    await this.dropdown.selectOption(value);
  }

  async expectSelectedOption(value) {
    await expect(this.dropdown).toHaveValue(value);
  }
}

module.exports = { InternetDropdownPage };
