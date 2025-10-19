package loginpages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import helpersclass.helpers;
import utilities.Listerner;


public class LoginPage {
     
	
	WebDriver dri;
	helpers help;

	public LoginPage(WebDriver dri) {
		this.dri=dri;
		PageFactory.initElements(dri, this);
		
	}
	
	
	@FindBy(name = "user-name")            	
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(id = "login-button")
	private WebElement loginButton;
	
	public void enterUserName(String uname) {
		username.sendKeys(uname);
	}
	
	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void loginButtonClick() {
		loginButton.click();
	}
	


	public void LoginWithValidCredentiaals(String user, String pwd) {
		// TODO Auto-generated method 
		ExtentTest test=Listerner.extentThreadLocal.get();
		
help=new helpers(dri);
		this.enterUserName(user);
		test.log(Status.PASS, "eneterd username: "+user);
		this.enterPassword(pwd);
		test.log(Status.PASS, "eneterd username: "+user);
		loginButtonClick();
		test.log(Status.PASS, "clicked on submit button ");
		int product= help.getProductCount();
		test.log(Status.PASS, "get product "+product);
        int count = product;
        test.log(Status.PASS, "count:"+count);
        System.out.println("Total products displayed: " + count);
       
	}
	
	public void LoginWithInValidUsername(String user, String pwd,String msg) {
	
		ExtentTest test=Listerner.extentThreadLocal.get();
		helpers help=new helpers(dri);
		this.enterUserName(user);
		test.log(Status.PASS, "eneterd username: "+user);
		this.enterPassword(pwd);
		test.log(Status.PASS, "eneterd password: "+pwd);
		loginButtonClick();
		test.log(Status.PASS, "clicked on submit button ");
		
		 String errorText = help.getErrorText();
		 test.log(Status.PASS, "eneterd  errortext: "+errorText);
	        System.out.println("Error Message: " + errorText);		
	}
	
	public void LoginWithInValidPassword(String user, String pwd,String msg) {
		// TODO Auto-generated method stub
		ExtentTest test=Listerner.extentThreadLocal.get();
		help=new helpers(dri);
		this.enterUserName(user);
		test.log(Status.PASS, "eneterd username: "+user);
		this.enterPassword(pwd);
		test.log(Status.PASS, "eneterd password: "+pwd);
		loginButtonClick();
		test.log(Status.PASS, "clicked on submit button ");
		 String errorText = help.getErrorText();
		 test.log(Status.PASS, "eneterd  errortext: "+errorText);
	        System.out.println("Error Message: " + errorText);		
	}

	
	public void LoginWithInValidUP(String user, String pwd,String msg) {
		// TODO Auto-generated method stub
		ExtentTest test=Listerner.extentThreadLocal.get();
		help=new helpers(dri);
		this.enterUserName(user);
		test.log(Status.PASS, "eneterd username: "+user);
		this.enterPassword(pwd);
		test.log(Status.PASS, "eneterd password: "+pwd);
		loginButtonClick();
		test.log(Status.PASS, "clicked on submit button ");
		 String errorText = help.getErrorText();
		 test.log(Status.PASS, "eneterd  errortext: "+errorText);
	        System.out.println("Error Message: " + errorText);		
	

		
	}




	
	
}


