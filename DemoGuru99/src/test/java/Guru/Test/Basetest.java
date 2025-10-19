package Guru.Test;

import java.io.IOException;
import java.net.http.WebSocketHandshakeException;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import javax.naming.Context;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentTest;

import Guru.utilities.Configdata;
import io.opentelemetry.sdk.autoconfigure.spi.ConfigProperties;

public class Basetest {
	
	
	ThreadLocal<WebDriver> threadlocaldri=new ThreadLocal<WebDriver>();
	
	@BeforeMethod(alwaysRun = true)
	public void Setup(ITestContext context) throws IOException, InterruptedException {

		Configdata data=new Configdata();
      String browsername=data.browsername();
      String url=data.geturl();
       
      switch (browsername.toUpperCase()) {
		case "CHROME": 
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless");
			threadlocaldri.set(new ChromeDriver(options));

			context.setAttribute("dri", threadlocaldri.get());
						break;
		case "EDGE": threadlocaldri.set(new EdgeDriver());
		context.setAttribute("dri", threadlocaldri.get());
						break;

		default: throw new IllegalArgumentException("Please provide valid browser name");
		
      }
			threadlocaldri.get().manage().window().maximize();
			Thread.sleep(3000);
			threadlocaldri.get().get(url);
			threadlocaldri.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			Thread.sleep(3000);
      
	}
	
	@AfterMethod
	public void teardown() {
		System.out.println("closed");
		threadlocaldri.get().quit();
	}

}


