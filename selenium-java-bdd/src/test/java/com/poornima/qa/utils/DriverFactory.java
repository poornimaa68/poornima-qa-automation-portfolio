package com.poornima.qa.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DriverFactory {

    private static final Logger log = LogManager.getLogger(DriverFactory.class);

    // One driver per thread, so scenarios stay independent if TestNG ever
    // runs them in parallel. A shared static driver caused flaky failures
    // the first time I tried parallel runs, hence the ThreadLocal.
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            // headless by default — the suite runs in CI and on machines
            // without a display. Pass -Dheadless=false to watch it run.
            if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-notifications");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            // Behind a corporate proxy the browser needs it too — honour the
            // standard env var when it's set, browse directly otherwise.
            String proxy = System.getenv("HTTPS_PROXY");
            if (proxy == null) {
                proxy = System.getenv("https_proxy");
            }
            if (proxy != null && !proxy.isEmpty()) {
                options.addArguments("--proxy-server=" + proxy);
            }

            driver.set(new ChromeDriver(options));
            log.info("Chrome started (headless={})",
                    Boolean.parseBoolean(System.getProperty("headless", "true")));
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
            log.info("Browser closed");
        }
    }

    // No implicit waits anywhere in this project — they mix badly with
    // explicit waits and make timeouts unpredictable. Every wait goes
    // through here, so a slow page fails loudly instead of silently.
    public static WebElement waitForVisible(By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
