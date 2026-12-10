package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InternetCheckboxesPage {

    private final WebDriver driver = DriverFactory.getDriver();

    private final By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public void toggleCheckbox(int index) {
        // 1-based in the feature file, 0-based in the list — convert here
        // so the steps read like a person counting checkboxes on the page.
        List<WebElement> boxes = driver.findElements(checkboxes);
        boxes.get(index - 1).click();
    }

    public boolean isChecked(int index) {
        List<WebElement> boxes = driver.findElements(checkboxes);
        return boxes.get(index - 1).isSelected();
    }
}
