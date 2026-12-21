package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** OrangeHRM demo login page. */
public class OrangeHrmLoginPage extends AbstractComponent {
    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By error = By.cssSelector(".oxd-alert-content-text");
    public OrangeHrmLoginPage(WebDriver driver) { super(driver); }
    public OrangeHrmDashboardPage loginAs(String user, String pass) {
        type(username, user); type(password, pass); click(loginButton);
        return new OrangeHrmDashboardPage(driver);
    }
    public String getError() { return textOf(error); }
}
