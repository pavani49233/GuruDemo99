package elements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Validation {
	public static void main(String[] args) throws InterruptedException {
		WebDriver dri=new ChromeDriver();
		 dri.get("https://demoqa.com/text-box");
		 dri.manage().window().maximize();
		 
		 String username="pavani";
		 String email="pav@gmail.com";
		 String curradd="araku";
		 String peradd="Vizag";
		 
		 dri.findElement(By.id("userName")).sendKeys(username);
		 dri.findElement(By.id("userEmail")).sendKeys(email);
		 JavascriptExecutor js=(JavascriptExecutor)dri;
		 js.executeScript("window.scrollBy(0,500)");
		 dri.findElement(By.id("currentAddress")).sendKeys(curradd);
		 dri.findElement(By.id("permanentAddress")).sendKeys(peradd);
		 Thread.sleep(3000);
		 dri.findElement(By.id("submit")).click();
		 
		 String str=dri.findElement(By.xpath("//p[@id='email']")).getText();
	      int index=str.indexOf(":");
	      String str2=str.substring(index+1);
	      
	      validationinput(str2,email);
		}

	private static void validationinput(String str2, String email) {
		// TODO Auto-generated method stub
		
		if(str2.equals(email)) {
			System.out.println("passed");
		}
		else {
			System.out.println(" not passed");
	
}
		 
		 
		 
	}

}
