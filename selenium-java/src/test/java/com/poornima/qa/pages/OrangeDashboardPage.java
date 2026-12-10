package com.poornima.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrangeDashboardPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // the dashboard heading only renders once login has actually landed
    private final By dashboardHeading = By.cssSelector(".oxd-topbar-header-breadcrumb h6");

    public OrangeDashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isDashboardVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeading))
                .getText().equals("Dashboard");
    }
}
