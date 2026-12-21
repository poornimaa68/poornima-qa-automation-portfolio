package com.poornima.qa.tests;
import com.poornima.qa.TestComponents.BaseTest;
import com.poornima.qa.pageobjects.CartPage;
import com.poornima.qa.pageobjects.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class CartTest extends BaseTest {
    @Test(groups = {"regression"})
    public void addedProductAppearsInCart() {
        InventoryPage inventory = loginPage.loginAs("standard_user", "secret_sauce");
        inventory.addProductToCart("sauce-labs-backpack");
        CartPage cart = inventory.goToCart();
        Assert.assertTrue(cart.getCartItemNames().contains("Sauce Labs Backpack"));
    }
}
