package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** SauceDemo login page. */
public class LoginPage extends AbstractComponent {
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    public LoginPage(WebDriver driver) { super(driver); }
    public InventoryPage loginAs(String user, String pass) {
        type(username, user); type(password, pass); click(loginButton);
        return new InventoryPage(driver);
    }
    public String getErrorMessage() { return textOf(errorMessage); }
}
