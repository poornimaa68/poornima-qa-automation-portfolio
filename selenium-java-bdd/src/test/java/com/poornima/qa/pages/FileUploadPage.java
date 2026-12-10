package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage {

    private final WebDriver driver = DriverFactory.getDriver();

    private final By fileInput = By.id("file-upload");
    private final By uploadButton = By.id("file-submit");
    private final By uploadedFileName = By.id("uploaded-files");

    public void uploadFile(String absolutePath) {
        // No need to click the input first — sendKeys on a file input sets
        // the file directly, which is also how it behaves in headless mode.
        DriverFactory.waitForVisible(fileInput, 10).sendKeys(absolutePath);
        driver.findElement(uploadButton).click();
    }

    public String getUploadedFileName() {
        return DriverFactory.waitForVisible(uploadedFileName, 10).getText();
    }
}
