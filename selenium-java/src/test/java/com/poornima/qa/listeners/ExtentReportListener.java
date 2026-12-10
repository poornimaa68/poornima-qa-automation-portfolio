package com.poornima.qa.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

// One listener, one HTML file. TestNG calls these methods as each test
// finishes, so the report always matches the run that just happened.
public class ExtentReportListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(ExtentReportListener.class);
    private static final String REPORT_PATH = "test-output/ExtentReport.html";

    private ExtentReports extent;
    private final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
        spark.config().setDocumentTitle("Selenium Java Practice Suite");
        spark.config().setReportName("SauceDemo / the-internet / DemoQA");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Browser", "Chrome (headless)");
        extent.setSystemInfo("Suite", context.getSuite().getName());
        log.info("Extent report started — writing to {}", REPORT_PATH);
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        currentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        currentTest.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // The throwable carries the real reason — log it here too so the
        // failure shows up in logs/automation.log, not just in the HTML.
        log.error("Test failed: {}", result.getMethod().getMethodName(), result.getThrowable());
        currentTest.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        currentTest.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        currentTest.remove();
        log.info("Extent report written to {}", REPORT_PATH);
    }
}
