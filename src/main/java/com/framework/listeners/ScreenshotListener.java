package com.framework.listeners;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.framework.base.BaseClass;
import com.framework.utils.ReportManager;

public class ScreenshotListener implements ITestListener {

    private static ExtentReports extent = ReportManager.getReportInstance();
    private static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        // Create a new entry in the report for this specific test
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test passed: " + result.getMethod().getMethodName());
        String screenshotPath = takeScreenshot(result);

        test.pass("Test passed");
        if (screenshotPath != null) {
            test.addScreenCaptureFromPath(screenshotPath);
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test failed: " + result.getMethod().getMethodName());
        String screenshotPath = takeScreenshot(result);

        test.fail("Test failed: " + result.getThrowable());
        if (screenshotPath != null) {
            test.addScreenCaptureFromPath(screenshotPath);
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        System.out.println("Report has been written to test-report.html");
    }

    // Shared helper - takes the screenshot, saves it, and returns its file path
    private String takeScreenshot(ITestResult result) {

        Object currentTestClass = result.getInstance();
        WebDriver driver = ((BaseClass) currentTestClass).driver;

        if (driver == null) {
            System.out.println("Driver was null, could not take screenshot.");
            return null;
        }

        try {
            String testName = result.getMethod().getMethodName();

            File screenshotFolder = new File("screenshots");
            if (!screenshotFolder.exists()) {
                screenshotFolder.mkdirs();
            }

            File tempFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File savedFile = new File(screenshotFolder, testName + ".png");
            FileUtils.copyFile(tempFile, savedFile);

            System.out.println("Screenshot saved at: " + savedFile.getAbsolutePath());
            return savedFile.getAbsolutePath();

        } catch (Exception e) {
            System.out.println("Could not save screenshot: " + e.getMessage());
            return null;
        }
    }
}