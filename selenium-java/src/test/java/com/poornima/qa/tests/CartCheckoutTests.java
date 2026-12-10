package com.poornima.qa.tests;

import com.poornima.qa.base.BaseTest;
import com.poornima.qa.pages.SauceCartPage;
import com.poornima.qa.pages.SauceCheckoutPage;
import com.poornima.qa.pages.SauceInventoryPage;
import com.poornima.qa.pages.SauceLoginPage;
import com.poornima.qa.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartCheckoutTests extends BaseTest {

    private SauceInventoryPage loginAsStandardUser() {
        navigateTo(Config.SAUCE_URL);
        new SauceLoginPage(driver).loginAs("standard_user", "secret_sauce");
        return new SauceInventoryPage(driver);
    }

    @Test(groups = "smoke")
    public void addTwoItemsThenCompleteCheckout() {
        SauceInventoryPage inventory = loginAsStandardUser();

        inventory.addProductToCart("Sauce Labs Backpack");
        inventory.addProductToCart("Sauce Labs Bike Light");
        Assert.assertEquals(inventory.getCartBadgeCount(), 2, "Cart badge should show 2 items");

        inventory.openCart();
        SauceCartPage cart = new SauceCartPage(driver);
        Assert.assertTrue(cart.getItemNames().contains("Sauce Labs Backpack"));
        Assert.assertTrue(cart.getItemNames().contains("Sauce Labs Bike Light"));

        cart.clickCheckout();
        SauceCheckoutPage checkout = new SauceCheckoutPage(driver);
        checkout.fillDetails("Test", "User", "12345");
        checkout.finishCheckout();

        Assert.assertEquals(checkout.getConfirmationHeader(), "Thank you for your order!");
    }

    @Test(groups = "regression")
    public void sortLowToHighPutsCheapestFirst() {
        SauceInventoryPage inventory = loginAsStandardUser();

        inventory.sortBy("Price (low to high)");

        Assert.assertEquals(inventory.getFirstProductName(), "Sauce Labs Onesie",
                "Onesie is the cheapest item at $7.99");
    }
}
