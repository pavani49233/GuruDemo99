package LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page_Login {
	
	WebDriver dri;
	public Page_Login(WebDriver dri) {
		this.dri=dri;
		PageFactory.initElements(dri, this);
	}
     
	@FindBy (name = "user-name")
	public WebElement username;
	
	@FindBy(name = "password")
	 public WebElement password;
	
	@FindBy(id = "login-button")
	public WebElement click;
	 
	
	
	public void LoginwithValid(String name,String pass) {
		username.sendKeys(name);
		password.sendKeys(pass);
		click.click();
	}
}
