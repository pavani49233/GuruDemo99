package elements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class Textbox {
     
	public static void main(String[] args) {
		 WebDriver dri=new ChromeDriver();
		 dri.get("https://demoqa.com/text-box");
		 dri.manage().window().maximize();
		 dri.findElement(By.id("userName")).sendKeys("pavani");
		 dri.findElement(By.id("userEmail")).sendKeys("pav@gmail.com");
		 JavascriptExecutor js=(JavascriptExecutor)dri;
		 js.executeScript("window.scrollBy(0,500)");
		 dri.findElement(By.id("currentAddress")).sendKeys("araku");
		 dri.findElement(By.id("permanentAddress")).sendKeys("vizag");
		 dri.findElement(By.id("submit")).click();
	}
}
