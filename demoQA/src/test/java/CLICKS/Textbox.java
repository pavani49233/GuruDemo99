package CLICKS;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Textbox {
 public static void main(String[] args) {
	WebDriver dri=new ChromeDriver();
	dri.get("https://demoqa.com/text-box");
	dri.manage().window().maximize();
	dri.findElement(By.id("userName-label")).sendKeys("pavani");
	
}
}
