package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceLoginPage {

    private static final Logger log = LogManager.getLogger(SauceLoginPage.class);

    private final WebDriver driver = DriverFactory.getDriver();

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    public SauceInventoryPage loginAs(String username, String password) {
        log.info("Logging in to SauceDemo as {}", username);
        DriverFactory.waitForVisible(usernameField, 10).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
        log.info("Login submitted for {}", username);
        return new SauceInventoryPage();
    }

    public String getErrorMessage() {
        return DriverFactory.waitForVisible(errorMessage, 10).getText();
    }
}
