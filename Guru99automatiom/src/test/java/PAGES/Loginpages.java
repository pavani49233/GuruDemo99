package PAGES;

import java.util.jar.Attributes.Name;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Helperscls.Helpers;

public class Loginpages {
	Helpers helper;
	WebDriver dri;
	public  Loginpages(WebDriver dri) {
		 this.dri=dri;
		 PageFactory.initElements(dri, this);
		
	}
	
	@FindBy(name = "uid")
	private WebElement username;
	
	@FindBy(name = "password")
	private WebElement password;
	
	@FindBy(name = "btnLogin")
	private WebElement click;
	
	
	public void user() {
		
	}
	
	public void TestCase001(String user,String pass,String expected) {
		
		helper=new Helpers();
		username.sendKeys(user);
		password.sendKeys(pass);
		click.click();
	dri.getTitle();
		String actual=helper.title(dri);
		Assert.assertEquals(actual, expected);
  
		
		
	}
	
}
