package com.poornima.qa.TestComponents;

import com.poornima.qa.pageobjects.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

/**
 * Common test configuration for every test class.
 * Reads GlobalData.properties, launches the chosen browser, opens the
 * application, and closes the browser after each test method.
 */
public class BaseTest {
    protected WebDriver driver;
    protected Properties prop;
    protected LoginPage loginPage;
    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    public WebDriver initializeDriver() throws IOException {
        prop = new Properties();
        String path = System.getProperty("user.dir")
                + "/src/main/java/com/poornima/qa/resources/GlobalData.properties";
        try (FileInputStream fis = new FileInputStream(path)) {
            prop.load(fis);
        }
        String browser = System.getProperty("browser", prop.getProperty("browser", "chrome")).toLowerCase();
        boolean headless = Boolean.parseBoolean(
                System.getProperty("headless", prop.getProperty("headless", "false")));
        log.info("Launching browser: {} headless={}", browser, headless);
        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) firefoxOptions.addArguments("-headless");
                driver = new FirefoxDriver(firefoxOptions);
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) edgeOptions.addArguments("--headless=new");
                driver = new EdgeDriver(edgeOptions);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) chromeOptions.addArguments("--headless=new");
                chromeOptions.addArguments("--window-size=1920,1080");
                driver = new ChromeDriver(chromeOptions);
                break;
        }
        long implicit = Long.parseLong(prop.getProperty("implicitWaitSeconds", "10"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicit));
        driver.manage().window().maximize();
        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public LoginPage launchSauceDemo() throws IOException {
        driver = initializeDriver();
        driver.get(prop.getProperty("sauceDemoUrl"));
        loginPage = new LoginPage(driver);
        return loginPage;
    }

    /** Navigate to another demo app within a test that needs it. */
    protected void openUrl(String propertyKey) {
        driver.get(prop.getProperty(propertyKey));
    }

    public String getScreenshot(String testName) throws IOException {
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String destination = System.getProperty("user.dir") + "/reports/" + testName + ".png";
        java.nio.file.Files.createDirectories(new File(destination).getParentFile().toPath());
        java.nio.file.Files.copy(source.toPath(), new File(destination).toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        return destination;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            log.info("Browser closed");
        }
    }
}
