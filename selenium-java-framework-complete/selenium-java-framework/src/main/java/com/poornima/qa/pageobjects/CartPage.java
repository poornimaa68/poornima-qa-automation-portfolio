package com.poornima.qa.pageobjects;

import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

/** SauceDemo cart page. */
public class CartPage extends AbstractComponent {
    private final By cartItems = By.cssSelector(".inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) { super(driver); }

    public List<String> getCartItemNames() {
        // Wait until navigation to the cart page has finished, so the
        // inventory page DOM is no longer being replaced.
        wait.until(ExpectedConditions.urlContains("cart.html"));
        waitForElementToAppear(cartItems);

        // Re-find the elements on every attempt and read the text
        // immediately. Holding WebElement references across a page
        // re-render is what causes StaleElementReferenceException.
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                List<String> names = new ArrayList<>();
                for (WebElement item : driver.findElements(cartItems)) {
                    names.add(item.getText().trim());
                }
                return names;
            } catch (StaleElementReferenceException e) {
                if (attempt == 3) throw e;
                waitForElementToAppear(cartItems);
            }
        }
        return List.of();
    }

    public CheckoutPage checkout() {
        click(checkoutButton);
        return new CheckoutPage(driver);
    }
}
