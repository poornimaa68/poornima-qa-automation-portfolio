package com.poornima.qa.tests;

import com.poornima.qa.base.BaseTest;
import com.poornima.qa.pages.CheckboxesPage;
import com.poornima.qa.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckboxesTests extends BaseTest {

    @Test(groups = "smoke")
    public void checkBothThenUncheckFirst() {
        driver.get(Config.INTERNET_URL + "/checkboxes");

        CheckboxesPage checkboxes = new CheckboxesPage(driver);

        // checkbox 2 starts checked on this page, so only toggle checkbox 1 to check both
        if (!checkboxes.isChecked(1)) {
            checkboxes.toggleCheckbox(1);
        }
        Assert.assertTrue(checkboxes.isChecked(1), "Checkbox 1 should be checked");
        Assert.assertTrue(checkboxes.isChecked(2), "Checkbox 2 should be checked");

        checkboxes.toggleCheckbox(1);
        Assert.assertFalse(checkboxes.isChecked(1), "Checkbox 1 should be unchecked now");
        Assert.assertTrue(checkboxes.isChecked(2), "Checkbox 2 should still be checked");
    }
}
