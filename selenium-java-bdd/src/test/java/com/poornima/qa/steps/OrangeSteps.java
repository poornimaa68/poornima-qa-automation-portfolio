package com.poornima.qa.steps;

import com.poornima.qa.pages.OrangeDashboardPage;
import com.poornima.qa.pages.OrangeLoginPage;
import com.poornima.qa.utils.Config;
import com.poornima.qa.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class OrangeSteps {

    private OrangeLoginPage loginPage;
    private OrangeDashboardPage dashboardPage;

    @Given("I am on the OrangeHRM login page")
    public void i_am_on_the_orangehrm_login_page() {
        DriverFactory.getDriver().get(Config.ORANGE_URL);
        loginPage = new OrangeLoginPage();
    }

    @When("I log in to OrangeHRM as {string} with password {string}")
    public void i_log_in_to_orangehrm_as_with_password(String username, String password) {
        dashboardPage = loginPage.loginAs(username, password);
    }

    @Then("I should see the OrangeHRM dashboard")
    public void i_should_see_the_orangehrm_dashboard() {
        Assert.assertTrue(dashboardPage.isDashboardVisible(), "Dashboard did not load");
    }

    @Then("the logged in username should be displayed")
    public void the_logged_in_username_should_be_displayed() {
        String username = dashboardPage.getLoggedInUsername();
        Assert.assertFalse(username.isBlank(), "No username shown in the header");
    }

    @Then("I should see the OrangeHRM error message {string}")
    public void i_should_see_the_orangehrm_error_message(String expectedMessage) {
        Assert.assertEquals(loginPage.getErrorMessage(), expectedMessage);
    }
}
