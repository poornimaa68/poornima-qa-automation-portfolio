package com.poornima.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FileUploadPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By fileInput = By.id("file-upload");
    private final By uploadButton = By.id("file-submit");
    private final By uploadedFileName = By.id("uploaded-files");

    public FileUploadPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void uploadFile(String absolutePath) {
        // no need to click the browse dialog — sendKeys straight into the hidden input
        wait.until(ExpectedConditions.presenceOfElementLocated(fileInput)).sendKeys(absolutePath);
        driver.findElement(uploadButton).click();
    }

    public String getUploadedFileName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(uploadedFileName)).getText();
    }
}
