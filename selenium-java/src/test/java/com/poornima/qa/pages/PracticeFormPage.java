package com.poornima.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticeFormPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstNameField = By.id("firstName");
    private final By lastNameField = By.id("lastName");
    private final By emailField = By.id("userEmail");
    private final By genderMale = By.cssSelector("label[for='gender-radio-1']");
    private final By genderFemale = By.cssSelector("label[for='gender-radio-2']");
    private final By mobileField = By.id("userNumber");
    private final By submitButton = By.id("submit");
    private final By modalTitle = By.id("example-modal-sizes-title-lg");

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillForm(String firstName, String lastName, String email,
                         String gender, String mobile) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(emailField).sendKeys(email);
        // the radio inputs themselves are hidden behind their labels, and
        // the page ads can sit on top of the labels — scroll into view first
        WebElement genderLabel = gender.equalsIgnoreCase("female")
                ? driver.findElement(genderFemale) : driver.findElement(genderMale);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", genderLabel);
        wait.until(ExpectedConditions.elementToBeClickable(genderLabel)).click();
        driver.findElement(mobileField).sendKeys(mobile);
    }

    public void submitForm() {
        // the footer ad sits on top of the button in headless Chrome, so a
        // plain click gets intercepted — scroll it to the middle of the
        // viewport and click it with JS instead
        WebElement submit = driver.findElement(submitButton);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", submit);
        wait.until(ExpectedConditions.visibilityOf(submit));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
    }

    public String getModalTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle)).getText();
    }
}
