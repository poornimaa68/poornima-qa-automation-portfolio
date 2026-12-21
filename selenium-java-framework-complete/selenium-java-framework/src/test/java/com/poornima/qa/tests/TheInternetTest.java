package com.poornima.qa.tests;
import com.poornima.qa.TestComponents.BaseTest;
import com.poornima.qa.pageobjects.DynamicLoadingPage;
import com.poornima.qa.pageobjects.TheInternetPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class TheInternetTest extends BaseTest {
    @Test(groups = {"regression"})
    public void dynamicLoadingShowsHelloWorld() {
        openUrl("theInternetUrl");
        Assert.assertEquals(new TheInternetPage(driver).getHeading(), "Welcome to the-internet");
        driver.get(prop.getProperty("theInternetUrl") + "dynamic_loading/1");
        Assert.assertEquals(new DynamicLoadingPage(driver).startAndGetText(), "Hello World!");
    }
}
