package com.poornima.qa.pages;

import com.poornima.qa.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class PracticeFormPage {

    private final WebDriver driver = DriverFactory.getDriver();

    private final By firstNameField = By.id("firstName");
    private final By lastNameField = By.id("lastName");
    private final By emailField = By.id("userEmail");
    private final By mobileField = By.id("userNumber");
    private final By submitButton = By.id("submit");
    private final By confirmationModalTitle = By.id("example-modal-sizes-title-lg");

    public void fillForm(String firstName, String lastName, String email,
                         String gender, String mobile) {
        DriverFactory.waitForVisible(firstNameField, 10).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(emailField).sendKeys(email);
        selectGender(gender);
        driver.findElement(mobileField).sendKeys(mobile);
    }

    private void selectGender(String gender) {
        // The radio inputs themselves are hidden behind their labels, so
        // clicking the label is the only click that actually registers.
        By genderLabel = By.xpath("//label[text()='" + gender + "']");
        driver.findElement(genderLabel).click();
    }

    public void submit() {
        // The submit button sits under the page footer on smaller windows,
        // so scroll it into view instead of hoping the click lands.
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(submitButton));
        driver.findElement(submitButton).click();
    }

    public String getConfirmationModalTitle() {
        return DriverFactory.waitForVisible(confirmationModalTitle, 10).getText();
    }
}
