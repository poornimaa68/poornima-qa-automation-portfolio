package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** The Internet file upload page. */
public class FileUploadPage extends AbstractComponent {
    private final By fileInput = By.id("file-upload");
    private final By uploadButton = By.id("file-submit");
    private final By uploadedFiles = By.id("uploaded-files");
    public FileUploadPage(WebDriver driver) { super(driver); }
    public String uploadFile(String absolutePath) {
        driver.findElement(fileInput).sendKeys(absolutePath);
        click(uploadButton);
        return textOf(uploadedFiles);
    }
}
