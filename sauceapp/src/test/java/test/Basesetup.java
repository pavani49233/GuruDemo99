package test;



import java.io.IOException;
import java.io.ObjectInputFilter.Config;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import io.opentelemetry.sdk.autoconfigure.spi.ConfigProperties;
import utilities.ReadConfigData;
import utilities.ReadExcel;

public class Basesetup {
	


	ThreadLocal<WebDriver> threadlocaldri=new ThreadLocal<WebDriver>();
	
	@BeforeMethod(alwaysRun = true)
	public void SetUp(ITestContext context) throws InterruptedException, IOException {
		
		ReadConfigData configdata=new ReadConfigData();
		String browsername= configdata.getBrowserName();
		String url=configdata.getUrl();
		

		
		
		switch (browsername.toUpperCase()) {
			case "CHROME": 
				ChromeOptions options = new ChromeOptions();
				threadlocaldri.set(new ChromeDriver(options));

			context.setAttribute("driver", threadlocaldri.get());
							break;
			case "EDGE": threadlocaldri.set(new EdgeDriver());
			context.setAttribute("driver", threadlocaldri.get());
							break;

			default: throw new IllegalArgumentException("Please provide valid browser name");
			
		}
		
		threadlocaldri.get().manage().window().maximize();
		Thread.sleep(5000);
		threadlocaldri.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		threadlocaldri.get().get(url);
		Thread.sleep(5000);
	}
	
	@AfterMethod(alwaysRun = true)
	public void TearDown() {
		threadlocaldri.get().quit();
	
	}

	
	
}
