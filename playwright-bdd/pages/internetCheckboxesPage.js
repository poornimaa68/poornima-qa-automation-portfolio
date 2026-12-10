const { expect } = require('@playwright/test');

class InternetCheckboxesPage {
  constructor(page) {
    this.page = page;
    this.checkboxes = page.locator('#checkboxes input[type="checkbox"]');
  }

  async toggleCheckbox(index) {
    await this.checkboxes.nth(index).click();
  }

  async checkAll() {
    const count = await this.checkboxes.count();
    for (let i = 0; i < count; i++) {
      if (!(await this.checkboxes.nth(i).isChecked())) {
        await this.checkboxes.nth(i).check();
      }
    }
  }

  async expectCheckboxState(index, checked) {
    if (checked) {
      await expect(this.checkboxes.nth(index)).toBeChecked();
    } else {
      await expect(this.checkboxes.nth(index)).not.toBeChecked();
    }
  }
}

module.exports = { InternetCheckboxesPage };
