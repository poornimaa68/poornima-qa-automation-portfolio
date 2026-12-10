package com.poornima.qa.steps;

import com.poornima.qa.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Hooks {

    @Before
    public void setUp() {
        DriverFactory.getDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            takeScreenshot(scenario.getName());
        }
        DriverFactory.quitDriver();
    }

    private void takeScreenshot(String scenarioName) {
        WebDriver driver = DriverFactory.getDriver();
        if (!(driver instanceof TakesScreenshot)) {
            return;
        }
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String safeName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");
        Path target = Path.of("target", "screenshots", safeName + ".png");
        try {
            Files.createDirectories(target.getParent());
            Files.copy(screenshot.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println("Could not save screenshot for " + scenarioName + ": " + e.getMessage());
        }
    }
}
