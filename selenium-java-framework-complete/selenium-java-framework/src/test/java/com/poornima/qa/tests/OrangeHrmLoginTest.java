package com.poornima.qa.tests;
import com.poornima.qa.TestComponents.BaseTest;
import com.poornima.qa.pageobjects.OrangeHrmDashboardPage;
import com.poornima.qa.pageobjects.OrangeHrmLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class OrangeHrmLoginTest extends BaseTest {
    @Test(groups = {"regression"})
    public void adminCanLoginToOrangeHrm() {
        openUrl("orangeHrmUrl");
        OrangeHrmDashboardPage dashboard =
                new OrangeHrmLoginPage(driver).loginAs("Admin", "admin123");
        Assert.assertEquals(dashboard.getHeader(), "Dashboard");
    }
}
