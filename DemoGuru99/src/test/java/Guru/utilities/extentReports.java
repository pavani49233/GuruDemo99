package Guru.utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class extentReports implements ITestListener{


	ExtentSparkReporter htmlreporter;
	
	ExtentTest test;
    public static ExtentReports report;
    public static ThreadLocal<ExtentTest> extentThreadLocal = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter spark = new ExtentSparkReporter("./Reports/ExtentReport.html");
        report = new ExtentReports();
        report.attachReporter(spark);
        report.setSystemInfo("Tester", "Pavani");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("onTestStart: " + result.getName());
        ExtentTest test = report.createTest(result.getName());
        extentThreadLocal.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentThreadLocal.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
    	 ExtentTest test = extentThreadLocal.get();
    	    if (test != null) {
    	        test.fail(result.getThrowable());
    	    } else {
    	        System.err.println("ExtentTest not initialized for test: " + result.getName());
    	    }    }

    @Override
    public void onFinish(ITestContext context) {
        report.flush();
    }
}
