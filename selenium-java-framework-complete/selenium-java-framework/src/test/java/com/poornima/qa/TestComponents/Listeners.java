package com.poornima.qa.TestComponents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.poornima.qa.resources.ExtentReporterNG;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

/** TestNG listener: Extent report entry per test, screenshot on failure. */
public class Listeners extends BaseTest implements ITestListener {
    private final ExtentReports extent = ExtentReporterNG.getReportObject();
    private final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override public void onTestStart(ITestResult result) {
        test.set(extent.createTest(result.getMethod().getMethodName()));
    }
    @Override public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test passed");
    }
    @Override public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
        try {
            // Driver belongs to the test instance, not this listener instance.
            Object instance = result.getInstance();
            if (instance instanceof BaseTest) {
                String path = ((BaseTest) instance).getScreenshot(result.getMethod().getMethodName());
                test.get().addScreenCaptureFromPath(path);
            }
        } catch (IOException e) {
            test.get().log(Status.WARNING, "Screenshot failed: " + e.getMessage());
        }
    }
    @Override public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test skipped");
    }
    @Override public void onFinish(ITestContext context) { extent.flush(); }
}
