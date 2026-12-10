package com.poornima.qa.tests;

import com.poornima.qa.base.BaseTest;
import com.poornima.qa.pages.OrangeDashboardPage;
import com.poornima.qa.pages.OrangeLoginPage;
import com.poornima.qa.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrangeHrmTests extends BaseTest {

    @Test(groups = "smoke")
    public void validLoginReachesDashboard() {
        driver.get(Config.ORANGE_URL);

        new OrangeLoginPage(driver).loginAs("Admin", "admin123");

        Assert.assertTrue(new OrangeDashboardPage(driver).isDashboardVisible(),
                "Dashboard should be visible after a valid login");
    }

    @Test(groups = "regression")
    public void invalidLoginShowsError() {
        driver.get(Config.ORANGE_URL);

        OrangeLoginPage loginPage = new OrangeLoginPage(driver);
        loginPage.loginAs("Admin", "wrong_password");

        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("invalid"),
                "Expected an invalid-credentials error, got: " + loginPage.getErrorMessage());
    }
}
