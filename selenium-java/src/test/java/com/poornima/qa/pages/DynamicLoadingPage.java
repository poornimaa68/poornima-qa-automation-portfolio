package com.poornima.qa.pages;

import com.poornima.qa.utils.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicLoadingPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By startButton = By.cssSelector("#start button");
    private final By helloText = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openExample(int exampleNumber) {
        // examples are /dynamic_loading/1 (hidden element) and /2 (rendered after load)
        driver.get(Config.INTERNET_URL + "/dynamic_loading/" + exampleNumber);
    }

    public void clickStart() {
        wait.until(ExpectedConditions.elementToBeClickable(startButton)).click();
    }

    public String waitForHelloText() {
        // the loader spins for a few seconds; wait for the text itself, not the spinner to vanish
        return wait.until(ExpectedConditions.visibilityOfElementLocated(helloText)).getText();
    }
}
