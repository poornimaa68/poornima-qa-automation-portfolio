const { INTERNET_URL } = require('../config/urls');

class DynamicLoadingPage {
  constructor(page) {
    this.page = page;
    this.startButton = page.locator('#start button');
    this.helloText = page.locator('#finish h4');
  }

  async openExample(number) {
    await this.page.goto(`${INTERNET_URL}/dynamic_loading/${number}`);
  }

  async clickStart() {
    await this.startButton.click();
  }

  async waitForHello() {
    // No fixed wait here — the element only exists once loading finishes,
    // so Playwright's auto-waiting on the assertion is what paces the test.
    await this.helloText.waitFor({ state: 'visible' });
    return this.helloText.textContent();
  }
}

module.exports = { DynamicLoadingPage };
