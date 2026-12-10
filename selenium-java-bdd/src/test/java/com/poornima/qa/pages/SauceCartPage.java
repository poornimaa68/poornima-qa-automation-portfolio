package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SauceCartPage {

    private final WebDriver driver = DriverFactory.getDriver();

    private final By itemNames = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText)
                .toList();
    }

    public SauceCheckoutPage clickCheckout() {
        DriverFactory.waitForVisible(checkoutButton, 10).click();
        return new SauceCheckoutPage();
    }
}
