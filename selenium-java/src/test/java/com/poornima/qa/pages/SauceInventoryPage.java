package com.poornima.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SauceInventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By inventoryList = By.className("inventory_list");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By sortDropdown = By.className("product_sort_container");
    private final By firstProductName = By.className("inventory_item_name");

    public SauceInventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addProductToCart(String productName) {
        // the button id is built from the product name, e.g. add-to-cart-sauce-labs-backpack
        String slug = productName.toLowerCase().replace(" ", "-");
        By addButton = By.id("add-to-cart-" + slug);
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public int getCartBadgeCount() {
        return Integer.parseInt(
                wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText());
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public void sortBy(String visibleText) {
        // the sort re-renders the list in place (the old nodes don't go
        // stale), so wait for the first item's text to actually change
        // instead of waiting on staleness — otherwise we read the pre-sort name
        String before = wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstProductName)).getText();
        new Select(driver.findElement(sortDropdown)).selectByVisibleText(visibleText);
        wait.until(driver -> !driver.findElement(firstProductName).getText().equals(before));
    }

    public String getFirstProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstProductName)).getText();
    }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryList)).isDisplayed();
    }
}
