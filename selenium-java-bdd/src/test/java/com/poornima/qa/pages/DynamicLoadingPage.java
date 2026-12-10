package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicLoadingPage {

    private final WebDriver driver = DriverFactory.getDriver();

    private final By example1Link = By.linkText("Example 1: Element on page that is hidden");
    private final By example2Link = By.linkText("Example 2: Element rendered after the fact");
    private final By startButton = By.cssSelector("#start button");
    private final By loadedText = By.cssSelector("#finish h4");

    public void openExample1() {
        DriverFactory.waitForVisible(example1Link, 10).click();
    }

    public void openExample2() {
        DriverFactory.waitForVisible(example2Link, 10).click();
    }

    public void clickStart() {
        DriverFactory.waitForVisible(startButton, 10).click();
    }

    public String getLoadedText() {
        return DriverFactory.waitForVisible(loadedText, 10).getText();
    }

    public String waitForHello() {
        // Example 2 renders the element only after loading finishes, so
        // waiting for visibility is not enough — wait for the text itself.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(loadedText, "Hello World!"));
        return driver.findElement(loadedText).getText();
    }
}
