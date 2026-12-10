package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;

public class OrangeDashboardPage {

    private final By dashboardHeading = By.xpath("//h6[text()='Dashboard']");
    private final By userDropdown = By.className("oxd-userdropdown-tab");

    public boolean isDashboardVisible() {
        return DriverFactory.waitForVisible(dashboardHeading, 15).isDisplayed();
    }

    public String getLoggedInUsername() {
        return DriverFactory.waitForVisible(userDropdown, 10).getText();
    }
}
