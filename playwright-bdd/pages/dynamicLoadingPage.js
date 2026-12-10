const { expect } = require('@playwright/test');

class DynamicLoadingPage {
  constructor(page) {
    this.page = page;
    this.startButton = page.locator('#start button');
    this.helloText = page.locator('#finish h4');
    this.loadingBar = page.locator('#loading');
  }

  async clickStart() {
    await this.startButton.click();
  }

  async waitForHello() {
    // Auto-waiting does the polling here — no fixed sleep while the spinner
    // runs, the assertion just waits until the text shows up. The example
    // deliberately takes ~5s to load and the demo site is slow on top of
    // that, so the 5s expect default isn't enough — give it 15s.
    await expect(this.helloText).toBeVisible({ timeout: 15000 });
    await expect(this.helloText).toHaveText('Hello World!');
  }
}

module.exports = { DynamicLoadingPage };
