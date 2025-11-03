package CLICKS;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links {
	
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver dri=new ChromeDriver();
		dri.get("https://demoqa.com/elements");
		dri.manage().window().maximize();
		dri.findElement(By.className("header-wrapper")).click();
		
		dri.quit();
	}


}
