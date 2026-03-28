package org.example.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>(); //ThreadLocal for parallel

    //initialize ExtentReports
    public static ExtentReports getExtentReports(){
        if (extent == null) {
            String reportPath = System.getProperty("user.dir")+ "/report/testReport.html";
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setReportName("Automation test report");
            sparkReporter.config().setDocumentTitle("Test Execution report");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Environment",ConfigReader.get("environment"));
            extent.setSystemInfo("Tester", ConfigReader.get("tester"));

        }
        return extent;
    }

    //create a test
    public static ExtentTest createTest (String testName) {
        ExtentTest extentTest = getExtentReports().createTest(testName);
        test.set(extentTest);
        return  extentTest;
    }


    //Get the current test
    public static ExtentTest getTest(){
        return  test.get();
    }

    //Flush report
    public static void flushReports(){
        if (extent !=null){
            extent.flush();
        }
    }
}
