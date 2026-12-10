package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class InternetDropdownPage {

    private final By dropdown = By.id("dropdown");

    public void selectOption(String value) {
        Select select = new Select(DriverFactory.waitForVisible(dropdown, 10));
        select.selectByValue(value);
    }

    public String getSelectedOption() {
        Select select = new Select(DriverFactory.waitForVisible(dropdown, 10));
        return select.getFirstSelectedOption().getText();
    }
}
