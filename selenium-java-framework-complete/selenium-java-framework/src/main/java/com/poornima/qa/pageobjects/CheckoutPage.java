package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** SauceDemo checkout overview and confirmation. */
public class CheckoutPage extends AbstractComponent {
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By confirmation = By.cssSelector(".complete-header");
    public CheckoutPage(WebDriver driver) { super(driver); }
    public void fillYourInfo(String first, String last, String zip) {
        type(firstName, first); type(lastName, last); type(postalCode, zip); click(continueButton);
    }
    public String finishCheckout() { click(finishButton); return textOf(confirmation); }
}
