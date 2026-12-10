package com.poornima.qa.tests;

import com.poornima.qa.base.BaseTest;
import com.poornima.qa.pages.SauceInventoryPage;
import com.poornima.qa.pages.SauceLoginPage;
import com.poornima.qa.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(groups = "smoke")
    public void validLoginLandsOnInventory() {
        navigateTo(Config.SAUCE_URL);

        new SauceLoginPage(driver).loginAs("standard_user", "secret_sauce");

        Assert.assertTrue(new SauceInventoryPage(driver).isLoaded(),
                "Inventory list should be visible after a valid login");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test(groups = "regression")
    public void lockedOutUserSeesLockedOutError() {
        navigateTo(Config.SAUCE_URL);

        SauceLoginPage loginPage = new SauceLoginPage(driver);
        loginPage.loginAs("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("locked out"),
                "Expected a locked-out error, got: " + loginPage.getErrorMessage());
    }

    @Test(groups = "regression")
    public void wrongPasswordShowsError() {
        navigateTo(Config.SAUCE_URL);

        SauceLoginPage loginPage = new SauceLoginPage(driver);
        loginPage.loginAs("standard_user", "wrong_password");

        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase()
                        .contains("username and password do not match"),
                "Expected a credentials error, got: " + loginPage.getErrorMessage());
    }
}
