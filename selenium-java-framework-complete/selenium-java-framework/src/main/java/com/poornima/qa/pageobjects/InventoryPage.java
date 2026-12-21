package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** SauceDemo products page. */
public class InventoryPage extends AbstractComponent {
    private final By title = By.cssSelector(".title");
    private final By cartLink = By.cssSelector(".shopping_cart_link");
    public InventoryPage(WebDriver driver) { super(driver); }
    public String getTitle() { return textOf(title); }
    public void addProductToCart(String productId) { click(By.id("add-to-cart-" + productId)); }
    public CartPage goToCart() { click(cartLink); return new CartPage(driver); }
}
