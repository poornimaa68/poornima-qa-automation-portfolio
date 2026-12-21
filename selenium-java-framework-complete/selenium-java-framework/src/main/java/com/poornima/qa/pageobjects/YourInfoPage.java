package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** SauceDemo checkout step one: your information. */
public class YourInfoPage extends AbstractComponent {
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    public YourInfoPage(WebDriver driver) { super(driver); }
    public CheckoutPage submitInfo(String first, String last, String zip) {
        type(firstName, first); type(lastName, last); type(postalCode, zip); click(continueButton);
        return new CheckoutPage(driver);
    }
}
