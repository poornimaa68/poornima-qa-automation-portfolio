package com.poornima.qa.tests;

import com.poornima.qa.base.BaseTest;
import com.poornima.qa.pages.DynamicLoadingPage;
import com.poornima.qa.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicLoadingTests extends BaseTest {

    @Test(groups = "regression")
    public void hiddenElementAppearsAfterLoading() {
        driver.get(Config.INTERNET_URL);

        DynamicLoadingPage page = new DynamicLoadingPage(driver);
        page.openExample(1);
        page.clickStart();

        Assert.assertEquals(page.waitForHelloText(), "Hello World!");
    }

    @Test(groups = "regression")
    public void elementRendersAfterLoading() {
        driver.get(Config.INTERNET_URL);

        DynamicLoadingPage page = new DynamicLoadingPage(driver);
        page.openExample(2);
        page.clickStart();

        Assert.assertEquals(page.waitForHelloText(), "Hello World!");
    }
}
