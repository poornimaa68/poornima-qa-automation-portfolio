package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** The Internet dynamic loading example 1. */
public class DynamicLoadingPage extends AbstractComponent {
    private final By startButton = By.cssSelector("#start button");
    private final By finishText = By.cssSelector("#finish h4");
    private final By loading = By.id("loading");
    public DynamicLoadingPage(WebDriver driver) { super(driver); }
    public String startAndGetText() {
        click(startButton);
        waitForElementToDisappear(loading);
        return textOf(finishText);
    }
}
