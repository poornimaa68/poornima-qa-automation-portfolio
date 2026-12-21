package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** OrangeHRM dashboard after login. */
public class OrangeHrmDashboardPage extends AbstractComponent {
    private final By header = By.cssSelector(".oxd-topbar-header-breadcrumb h6");
    public OrangeHrmDashboardPage(WebDriver driver) { super(driver); }
    public String getHeader() { return textOf(header); }
}
