package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceCheckoutPage {

    private static final Logger log = LogManager.getLogger(SauceCheckoutPage.class);

    private final WebDriver driver = DriverFactory.getDriver();

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By zipField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By confirmationHeader = By.className("complete-header");

    public void fillDetails(String firstName, String lastName, String zip) {
        DriverFactory.waitForVisible(firstNameField, 10).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(zipField).sendKeys(zip);
        driver.findElement(continueButton).click();
    }

    public void finishCheckout() {
        DriverFactory.waitForVisible(finishButton, 10).click();
        log.info("Checkout finished");
    }

    public String getConfirmationHeader() {
        String header = DriverFactory.waitForVisible(confirmationHeader, 10).getText();
        log.info("Order confirmation shown: {}", header);
        return header;
    }
}
