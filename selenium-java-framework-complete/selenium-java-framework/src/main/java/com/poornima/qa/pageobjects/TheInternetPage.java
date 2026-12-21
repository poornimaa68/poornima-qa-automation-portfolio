package com.poornima.qa.pageobjects;
import com.poornima.qa.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** The Internet practice site home / examples list. */
public class TheInternetPage extends AbstractComponent {
    private final By heading = By.cssSelector("h1.heading");
    public TheInternetPage(WebDriver driver) { super(driver); }
    public String getHeading() { return textOf(heading); }
    public void openExample(String linkText) { click(By.linkText(linkText)); }
}
