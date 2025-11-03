package LoginTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Basesetup {
	WebDriver dri;
	  @BeforeMethod
 	 public void setup(){
		dri=new ChromeDriver();
		  dri.get("https://www.saucedemo.com/");
		  dri.manage().window().maximize();
	}
	  
	  
	  @AfterMethod
 	 public void teardown() {
 		System.out.println("closed");
 		dri.quit();
 	 }
}
