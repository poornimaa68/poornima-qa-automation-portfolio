package com.poornima.qa.AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Parent class for every Page Object.
 * Holds reusable explicit-wait helpers so pages do not repeat wait code.
 */
public abstract class AbstractComponent {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected AbstractComponent(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public WebElement waitForElementToAppear(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean waitForTextToAppear(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    protected void click(By locator) {
        // Re-find the element on every attempt: a page re-render between
        // finding and clicking makes the old reference stale.
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                waitForElementToBeClickable(locator).click();
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 3) throw e;
            }
        }
    }

    protected void type(By locator, String value) {
        WebElement element = waitForElementToAppear(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String textOf(By locator) {
        return waitForElementToAppear(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForElementToAppear(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
