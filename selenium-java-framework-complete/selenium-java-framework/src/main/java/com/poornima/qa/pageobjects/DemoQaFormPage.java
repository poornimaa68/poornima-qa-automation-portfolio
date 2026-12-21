package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** DemoQA practice form (basic fields). */
public class DemoQaFormPage extends AbstractComponent {
    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By email = By.id("userEmail");
    private final By submit = By.id("submit");
    private final By modalTitle = By.id("example-modal-sizes-title-lg");
    public DemoQaFormPage(WebDriver driver) { super(driver); }
    public void fillBasicDetails(String first, String last, String mail) {
        type(firstName, first); type(lastName, last); type(email, mail);
    }
    public String submitForm() {
        // Gender label click is handled by tests if needed; this submits basic form.
        click(By.xpath("//label[text()='Female']"));
        type(By.id("userNumber"), "9876543210");
        // DemoQA's footer/ads can intercept a normal click on Submit,
        // so scroll it into view and click via JavaScript.
        org.openqa.selenium.WebElement button = waitForElementToAppear(submit);
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", button);
        return textOf(modalTitle);
    }
}
