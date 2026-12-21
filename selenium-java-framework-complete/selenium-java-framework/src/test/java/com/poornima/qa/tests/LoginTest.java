package com.poornima.qa.tests;
import com.poornima.qa.TestComponents.BaseTest;
import com.poornima.qa.pageobjects.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class LoginTest extends BaseTest {
    @Test(groups = {"smoke", "regression"})
    public void validLoginOpensProductsPage() {
        InventoryPage inventory = loginPage.loginAs("standard_user", "secret_sauce");
        Assert.assertEquals(inventory.getTitle(), "Products");
    }
}
