class CartPage {
  constructor(page) {
    this.page = page;
    this.itemNames = page.locator('.cart_item .inventory_item_name');
    this.checkoutButton = page.locator('#checkout');
  }

  async getItemNames() {
    return this.itemNames.allTextContents();
  }

  async clickCheckout() {
    await this.checkoutButton.click();
  }
}

module.exports = { CartPage };
