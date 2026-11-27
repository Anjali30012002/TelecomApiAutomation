
package com.telecom.api.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;

public class ExtentReportListener implements ITestListener {

    public static ExtentReports extent;
    public static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {

        new File("test-output").mkdirs();

        ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter(
                        "test-output/ExtentReport.html"
                );

        sparkReporter.config().setDocumentTitle(
                "Telecom API Automation Report"
        );

        sparkReporter.config().setReportName(
                "Contact List API Test Execution"
        );

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Project", "Telecom API Testing");
        extent.setSystemInfo("Framework", "Rest Assured + TestNG");
        extent.setSystemInfo("Language", "Java");
        extent.setSystemInfo("Build Tool", "Maven");
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail("Test failed");
        test.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

    public static void log(String message) {
        if (test.get() != null) {
            test.get().info(message);
        }
    }
}
