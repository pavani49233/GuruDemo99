package loginTests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Basesetup {
	
	WebDriver dri;
	@BeforeMethod
	void setup() throws InterruptedException {
		System.out.println("started");
		dri=new ChromeDriver();
		dri.get("https://demo.guru99.com/V4/index.php");
		dri.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	
	@AfterMethod
	public void teardown() {
		System.out.println("closed");
	}


}
