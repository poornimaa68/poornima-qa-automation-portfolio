package com.poornima.qa.tests;
import com.poornima.qa.TestComponents.BaseTest;
import com.poornima.qa.pageobjects.DemoQaFormPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class DemoQaFormTest extends BaseTest {
    @Test(groups = {"regression"})
    public void submitPracticeForm() {
        openUrl("demoQaUrl");
        DemoQaFormPage form = new DemoQaFormPage(driver);
        form.fillBasicDetails("Poornima", "Kanagaraj", "poornima@example.com");
        Assert.assertTrue(form.submitForm().contains("Thanks for submitting"));
    }
}
