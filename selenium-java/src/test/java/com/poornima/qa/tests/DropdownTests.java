package com.poornima.qa.tests;

import com.poornima.qa.base.BaseTest;
import com.poornima.qa.pages.DropdownPage;
import com.poornima.qa.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DropdownTests extends BaseTest {

    @Test(groups = "smoke")
    public void selectOptionTwo() {
        driver.get(Config.INTERNET_URL + "/dropdown");

        DropdownPage dropdownPage = new DropdownPage(driver);
        dropdownPage.selectOption("Option 2");

        Assert.assertEquals(dropdownPage.getSelectedOption(), "Option 2");
    }
}
