package Guru.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Guru.helpers.helpers;

public class pageDeleteCustomer  {
	WebDriver dri;
	helpers help;
	public pageDeleteCustomer(WebDriver dri) {
		this.dri=dri;
		PageFactory.initElements(dri, this);
	}

	@FindBy(name = "uid")
	private WebElement username;
	
	
	@FindBy(name = "password")
	private WebElement password;
	
	@FindBy(name="btnLogin")
	private WebElement submitclick;
	
	 @FindBy(xpath = "//a[text()='Delete Customer']")
	 private WebElement DelCustomer;
	 
	 @FindBy(name = "cusid")
		private WebElement custid;
		
	 @FindBy(name = "AccSubmit")
		private WebElement Delsubmit;
		
	
	
	 public void enterUserName(String uname) {
			username.sendKeys(uname);
		}
		
		public void enterPassword(String pwd) {
			password.sendKeys(pwd);
		}
		
		public void loginButtonClick() {
			submitclick.click();
		}
		
		public void DeleteCustomer() {
			DelCustomer.click();
		}
		 public void enterCustomerId(String id) {
				custid.sendKeys(id);
			}
		 public void delsubmit() {
				Delsubmit.click();
			}
}
