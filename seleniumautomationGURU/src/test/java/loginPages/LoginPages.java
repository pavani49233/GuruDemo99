package loginPages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import helpersClass.Helpers;



public class LoginPages {
	
	
	WebDriver dri;
	Helpers helper;
	public  LoginPages(WebDriver dri) {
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
	
	public void TestCase001(String user,String pass,String expected) throws InterruptedException {
		
	helper=new Helpers(dri);
		username.sendKeys(user);
		password.sendKeys(pass);
		click.click();
		Thread.sleep(3000);
	    dri.getTitle();
		String actual=helper.title(dri);
		Assert.assertEquals(actual, expected);
  
		
		
	}
	
	public void TestCase002(String wrong,String wrongpass,String msg) throws InterruptedException {
		
		helper=new Helpers(dri);
			username.sendKeys(wrong);
			password.sendKeys(wrongpass);
			click.click();
			Thread.sleep(3000);
		    Alert alert=helper.alert(dri);
		    String error=alert.getText();
		    Assert.assertEquals(error, msg);
		    alert.accept();
			
		     
		    
			
		}

}
