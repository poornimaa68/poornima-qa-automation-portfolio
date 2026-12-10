package com.poornima.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckboxesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void toggleCheckbox(int index) {
        // index is 1-based, the way a tester would count them on the page
        List<org.openqa.selenium.WebElement> boxes =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(checkboxes));
        boxes.get(index - 1).click();
    }

    public boolean isChecked(int index) {
        List<org.openqa.selenium.WebElement> boxes =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(checkboxes));
        return boxes.get(index - 1).isSelected();
    }
}
