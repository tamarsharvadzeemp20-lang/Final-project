package org.example.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.File;
import java.io.IOException;

public class Listener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result){
        System.out.println("Test Started: " + result.getName());
        String testName = result.getMethod().getMethodName();
        ExtentReportManager.createTest(testName);
    }
    @Override
    public void onTestSuccess (ITestResult result) {
        ExtentReportManager.getTest().pass("Test passed");
        System.out.println("Test Passed: " +result.getName());
    }
    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.getTest().fail("Test case failed");
        System.out.println("Test Failed: " + result.getName());
        WebDriver driver = DriverManager.getDriver();
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(screenshot, new File("screenshots/" + result.getName() + ".png"));
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest().skip("Test was skipped");
        System.out.println("Test Skipped: " + result.getName());
    }

    @Override
    public void onStart (ITestContext context) {

        System.out.println("Test Suit Started: " + context.getName());
    }


    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test suit finished: " + context.getName());
        ExtentReportManager.flushReports();
    }
}
