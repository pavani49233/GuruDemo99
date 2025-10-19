package Guru.helpers;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class helpers {
	WebDriver dri;
	
	public  helpers(WebDriver dri) {
	    this.dri=dri;
	    PageFactory.initElements(dri, this);
	   
	}
	
	public String getTitle() {
		String currentTitle= dri.getTitle();
		return currentTitle;
	}
    
	public Alert alertmsg() {
		Alert alert=dri.switchTo().alert();
		return alert;
		
		
	}
	public void ExplicitWaitAlert() {
		WebDriverWait wait = new WebDriverWait(dri, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.alertIsPresent());
	}
	public void ExplicitWait(WebElement element) {
		WebDriverWait wait = new WebDriverWait(dri, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void AssertionsStrings(String actual, String expected) {
		Assert.assertEquals(actual, expected);
	}
	
	public void AssertionsBoolean(boolean actual, boolean expected) {
		Assert.assertEquals(actual, expected);
	}

	public static String GenerateCurrentDateAndTime() {
		// TODO Auto-generated method stub
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
        String currentDateTime = sdf.format(new Date());
    return currentDateTime;
    
	}
	
	public Select select() {
		WebElement newaccount=dri.findElement(By.name("selaccount"));
		Select dropdown=new Select(newaccount);
		return dropdown;
	}
	public Navigation navigate() {
		Navigation navigate=dri.navigate();
		return navigate;
	}
	public Alert Alerts() {
		Alert alert=dri.switchTo().alert();
		return alert;
	}
	public String GetText(WebElement ele) {
		String ActualText= ele.getText();
		return ActualText;
	}
	
}
