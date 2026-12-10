const { ORANGE_URL } = require('../config/urls');

class OrangeLoginPage {
  constructor(page) {
    this.page = page;
    this.usernameInput = page.locator('input[name="username"]');
    this.passwordInput = page.locator('input[name="password"]');
    this.loginButton = page.locator('button[type="submit"]');
    this.errorMessage = page.locator('.oxd-alert-content-text');
    this.dashboardHeading = page.locator('h6', { hasText: 'Dashboard' });
  }

  async goto() {
    await this.page.goto(ORANGE_URL);
  }

  async loginAs(user, pass) {
    await this.usernameInput.fill(user);
    await this.passwordInput.fill(pass);
    await this.loginButton.click();
  }

  async getErrorMessage() {
    return this.errorMessage.textContent();
  }
}

module.exports = { OrangeLoginPage };
