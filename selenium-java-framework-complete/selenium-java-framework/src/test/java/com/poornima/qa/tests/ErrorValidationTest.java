package com.poornima.qa.tests;
import com.poornima.qa.TestComponents.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
public class ErrorValidationTest extends BaseTest {
    @Test(groups = {"errorValidation"})
    public void lockedOutUserSeesError() {
        loginPage.loginAs("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }
    @Test(groups = {"errorValidation"})
    public void wrongPasswordSeesError() {
        loginPage.loginAs("standard_user", "wrong_password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));
    }
}
