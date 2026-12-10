package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrangeLoginPage {

    private final WebDriver driver = DriverFactory.getDriver();

    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorMessage = By.cssSelector(".oxd-alert-content-text");

    public OrangeDashboardPage loginAs(String username, String password) {
        DriverFactory.waitForVisible(usernameField, 15).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
        return new OrangeDashboardPage();
    }

    public String getErrorMessage() {
        return DriverFactory.waitForVisible(errorMessage, 10).getText();
    }
}
