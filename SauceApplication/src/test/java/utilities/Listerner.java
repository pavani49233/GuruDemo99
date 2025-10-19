package utilities;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public  class Listerner implements ITestListener{
	ExtentSparkReporter htmlreporter;
		ExtentTest test;
	private static ExtentReports reports;

	
	public static ThreadLocal<ExtentTest> extentThreadLocal=new ThreadLocal<ExtentTest>();

	public void ConfigureRepor() {
		htmlreporter=new ExtentSparkReporter("./Reports/SummaryReport.html");
		htmlreporter.config().setTheme(Theme.DARK);
		htmlreporter.config().setDocumentTitle("Summary Report");
		
		
		reports=new ExtentReports();
		reports.attachReporter(htmlreporter);
		reports.setSystemInfo("QA", "SELENIUM");
		

        System.out.println("Extent report passed successfully");
}
	@Override
	public void onTestStart(ITestResult result) {
	System.out.println("TestStarted");
	
	 test = reports.createTest(result.getName());

	extentThreadLocal.set(test);

}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("TestSuccess");
	    test=extentThreadLocal.get();
	    test.log(Status.PASS,result.getName()+": passed");
	    test.pass(result.getName()+"passed");
	    WebDriver dri=(WebDriver)result.getTestContext().getAttribute("dri");
	    String base64img=((TakesScreenshot)dri).getScreenshotAs(OutputType.BASE64);
	    test.addScreenCaptureFromBase64String(base64img);
	}
	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("TestFailed");}
	
	
	@Override
	public void onStart(ITestContext context) {
		System.out.println("OnStart");
		ConfigureRepor();
	}
	
	

public void onFinish(ITestContext context) {
	System.out.println("OnFinish");
	reports.flush();
	
	
}
}


