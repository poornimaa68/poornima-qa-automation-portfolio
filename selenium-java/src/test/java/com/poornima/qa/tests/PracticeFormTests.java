package com.poornima.qa.tests;

import com.poornima.qa.base.BaseTest;
import com.poornima.qa.pages.PracticeFormPage;
import com.poornima.qa.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PracticeFormTests extends BaseTest {

    @Test(groups = "smoke")
    public void fillFormAndSeeConfirmationModal() {
        driver.get(Config.DEMOQA_URL);

        PracticeFormPage form = new PracticeFormPage(driver);
        form.fillForm("Test", "User", "test.user@example.com",
                "Female", "9876543210");
        form.submitForm();

        Assert.assertEquals(form.getModalTitle(), "Thanks for submitting the form");
    }
}
