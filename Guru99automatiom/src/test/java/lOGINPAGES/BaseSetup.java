package lOGINPAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseSetup {
	
	WebDriver dri;
	@BeforeMethod
	void setup() throws InterruptedException {
		System.out.println("started");
		dri=new ChromeDriver();
		Thread.sleep(3000);
	    dri.get( "https://demo.guru99.com/V4/index.php");
		dri.manage().window().maximize();
		
	}
	
	
	@AfterMethod
	public void teardown() {
		System.out.println("closed");
		dri.close();
	}


}
