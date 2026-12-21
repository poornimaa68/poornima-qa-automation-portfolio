package com.poornima.qa.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

/** Creates the ExtentReports HTML report under reports/. */
public class ExtentReporterNG {
    private ExtentReporterNG() {}

    public static ExtentReports getReportObject() {
        String path = System.getProperty("user.dir") + File.separator + "reports" + File.separator + "index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("Selenium Java Framework Results");
        reporter.config().setDocumentTitle("Test Results");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Poornima");
        return extent;
    }
}
