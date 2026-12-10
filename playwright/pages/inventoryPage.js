class InventoryPage {
  constructor(page) {
    this.page = page;
    this.cartBadge = page.locator('.shopping_cart_badge');
    this.cartLink = page.locator('.shopping_cart_link');
    this.sortDropdown = page.locator('.product_sort_container');
    this.firstProductName = page.locator('.inventory_item_name').first();
  }

  async addProductToCart(name) {
    // Scope to the product card first — the button text changes to "Remove"
    // after clicking, so matching by name is the only stable handle.
    await this.page
      .locator('.inventory_item')
      .filter({ hasText: name })
      .locator('button')
      .click();
  }

  async getCartBadgeCount() {
    return Number(await this.cartBadge.textContent());
  }

  async openCart() {
    await this.cartLink.click();
  }

  async sortBy(option) {
    await this.sortDropdown.selectOption(option);
    // The inventory list re-renders after sorting, so wait for the first
    // product name to settle before the test reads it.
    await this.firstProductName.waitFor({ state: 'visible' });
  }

  async getFirstProductName() {
    return this.firstProductName.textContent();
  }
}

module.exports = { InventoryPage };
