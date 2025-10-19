package elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Annotations {
	
	@BeforeMethod
	public void setup() {
		System.out.println("started");
	}
	
	@Test
	public void TC001() {
		WebDriver dri=new ChromeDriver();
		dri.get("https://demo.guru99.com/V4/index.php");
		dri.manage().window().maximize();
		dri.findElement(By.name("uid")).sendKeys("mngr636110");
		dri.findElement(By.name("password")).sendKeys("mUpUzud");
		dri.findElement(By.name("btnLogin")).click();
		
	}
	
	public void TC002() {
		WebDriver dri=new ChromeDriver();
		dri.get("https://demo.guru99.com/V4/index.php");
		dri.manage().window().maximize();
		dri.findElement(By.name("uid")).sendKeys("mngr636110");
		dri.findElement(By.name("password")).sendKeys("mUpUzud");
		dri.findElement(By.name("btnLogin")).click();
		
	}
	
	
	@AfterMethod
	public void teardown() {
		
		System.out.println("closed");
	}

}
