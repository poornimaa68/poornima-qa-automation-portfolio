package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SauceInventoryPage {

    private final WebDriver driver = DriverFactory.getDriver();

    private final By pageTitle = By.className("title");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By sortDropdown = By.className("product_sort_container");
    private final By firstItemName = By.cssSelector(".inventory_item_name");

    public String getPageTitle() {
        return DriverFactory.waitForVisible(pageTitle, 10).getText();
    }

    public void addProductToCart(String productName) {
        // The button sits inside the same inventory item as the name, so
        // find the item first instead of relying on the button order.
        By addButton = By.xpath("//div[text()='" + productName + "']"
                + "/ancestor::div[@data-test='inventory-item']//button");
        DriverFactory.waitForVisible(addButton, 10).click();
    }

    public int getCartBadgeCount() {
        return Integer.parseInt(DriverFactory.waitForVisible(cartBadge, 5).getText());
    }

    public SauceCartPage openCart() {
        driver.findElement(cartLink).click();
        return new SauceCartPage();
    }

    public void sortBy(String visibleText) {
        String before = DriverFactory.waitForVisible(firstItemName, 10).getText();
        Select sort = new Select(DriverFactory.waitForVisible(sortDropdown, 10));
        sort.selectByVisibleText(visibleText);

        // The sort re-renders the list in place (the old nodes don't go
        // stale), so wait for the first item's text to actually change
        // instead of waiting on staleness — otherwise we read the old order.
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> !d.findElement(firstItemName).getText().equals(before));
    }

    public String getFirstProductName() {
        return DriverFactory.waitForVisible(firstItemName, 10).getText();
    }

    public List<String> getAllProductNames() {
        return driver.findElements(firstItemName).stream()
                .map(WebElement::getText)
                .toList();
    }
}
