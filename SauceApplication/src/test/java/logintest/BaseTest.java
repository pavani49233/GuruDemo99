package logintest;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;


public class BaseTest {
	
	
	WebDriver dri;
	
	@BeforeMethod(alwaysRun = true)
	public void setup(ITestContext context) throws InterruptedException {
		System.out.println("started");
		dri=new ChromeDriver();
	    dri.get("https://www.saucedemo.com/v1/index.html");	
	    dri.manage().window().maximize();
	    Thread.sleep(3000);
	    context.setAttribute("dri", dri);
	   
	
	}

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
    	
    	System.out.println("closed");
    	dri.quit();
    
    }
    
}



