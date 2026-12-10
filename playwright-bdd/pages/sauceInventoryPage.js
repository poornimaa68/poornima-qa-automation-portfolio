const { expect } = require('@playwright/test');

class SauceInventoryPage {
  constructor(page) {
    this.page = page;
    this.title = page.locator('.title');
    this.sortDropdown = page.locator('[data-test="product-sort-container"]');
    this.inventoryItems = page.locator('.inventory_item');
    this.cartBadge = page.locator('.shopping_cart_badge');
    this.cartLink = page.locator('.shopping_cart_link');
  }

  async expectLoaded() {
    await expect(this.title).toHaveText('Products');
  }

  async addProductToCart(productName) {
    // Each product card carries its own add button, so scope the click to
    // the card with the matching name instead of relying on list position.
    const item = this.page.locator('.inventory_item', { hasText: productName });
    await item.locator('button', { hasText: 'Add to cart' }).click();
  }

  async getCartCount() {
    if (await this.cartBadge.count() === 0) return 0;
    return Number(await this.cartBadge.textContent());
  }

  async sortBy(optionLabel) {
    await this.sortDropdown.selectOption({ label: optionLabel });
    // SauceDemo re-renders the list after sorting, so wait for the first
    // item to settle before reading it.
    await expect(this.inventoryItems.first()).toBeVisible();
  }

  async getPrices() {
    const prices = await this.page.locator('.inventory_item_price').allTextContents();
    return prices.map((text) => Number(text.replace('$', '')));
  }

  async openCart() {
    await this.cartLink.click();
  }
}

module.exports = { SauceInventoryPage };
