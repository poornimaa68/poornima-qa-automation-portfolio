package com.poornima.qa.steps;

import com.poornima.qa.pages.SauceCartPage;
import com.poornima.qa.pages.SauceCheckoutPage;
import com.poornima.qa.pages.SauceInventoryPage;
import com.poornima.qa.pages.SauceLoginPage;
import com.poornima.qa.utils.Config;
import com.poornima.qa.utils.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class SauceSteps {

    private SauceLoginPage loginPage;
    private SauceInventoryPage inventoryPage;
    private SauceCartPage cartPage;
    private SauceCheckoutPage checkoutPage;

    @Given("I am on the SauceDemo login page")
    public void i_am_on_the_saucedemo_login_page() {
        DriverFactory.getDriver().get(Config.SAUCE_URL);
        loginPage = new SauceLoginPage();
    }

    @Given("I am logged in to SauceDemo as {string}")
    public void i_am_logged_in_to_saucedemo_as(String username) {
        DriverFactory.getDriver().get(Config.SAUCE_URL);
        loginPage = new SauceLoginPage();
        inventoryPage = loginPage.loginAs(username, "secret_sauce");
    }

    @When("I log in as {string} with password {string}")
    public void i_log_in_as_with_password(String username, String password) {
        inventoryPage = loginPage.loginAs(username, password);
    }

    @Then("I should see the inventory page")
    public void i_should_see_the_inventory_page() {
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
    }

    @Then("I should see the error message {string}")
    public void i_should_see_the_error_message(String expectedMessage) {
        Assert.assertEquals(loginPage.getErrorMessage(), expectedMessage);
    }

    @When("I add {string} and {string} to the cart")
    public void i_add_two_products_to_the_cart(String firstProduct, String secondProduct) {
        inventoryPage.addProductToCart(firstProduct);
        inventoryPage.addProductToCart(secondProduct);
    }

    @Then("the cart badge should show {int}")
    public void the_cart_badge_should_show(int expectedCount) {
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), expectedCount);
    }

    @When("I open the cart")
    public void i_open_the_cart() {
        cartPage = inventoryPage.openCart();
    }

    @Then("the cart should contain {string} and {string}")
    public void the_cart_should_contain(String firstProduct, String secondProduct) {
        List<String> items = cartPage.getItemNames();
        Assert.assertTrue(items.contains(firstProduct), "Cart is missing " + firstProduct);
        Assert.assertTrue(items.contains(secondProduct), "Cart is missing " + secondProduct);
    }

    @When("I proceed to checkout")
    public void i_proceed_to_checkout() {
        checkoutPage = cartPage.clickCheckout();
    }

    @When("I fill in the checkout details")
    public void i_fill_in_the_checkout_details(DataTable details) {
        Map<String, String> data = details.asMap(String.class, String.class);
        checkoutPage.fillDetails(data.get("firstName"), data.get("lastName"), data.get("zip"));
    }

    @When("I finish the checkout")
    public void i_finish_the_checkout() {
        checkoutPage.finishCheckout();
    }

    @Then("I should see the order confirmation {string}")
    public void i_should_see_the_order_confirmation(String expectedHeader) {
        Assert.assertEquals(checkoutPage.getConfirmationHeader(), expectedHeader);
    }

    @When("I sort products by {string}")
    public void i_sort_products_by(String sortOption) {
        inventoryPage.sortBy(sortOption);
    }

    @Then("the first product should be {string}")
    public void the_first_product_should_be(String expectedProduct) {
        Assert.assertEquals(inventoryPage.getFirstProductName(), expectedProduct);
    }
}
