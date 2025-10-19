package loginpages;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.net.http.WebSocket.Listener;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import helpersclass.helpers;
import utilities.Listerner;

public class sortingpages {
	

	
	WebDriver dri;
	helpers help;

	public sortingpages(WebDriver dri) {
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
	

	
	
public void LoginWithvalidred(String user, String pwd,String title) throws IOException {
	
		ExtentTest test=Listerner.extentThreadLocal.get();
		
		helpers help=new helpers(dri);
		this.enterUserName(user);
		test.log(Status.PASS, "enter username : " + user);
		this.enterPassword(pwd);
		test.log(Status.PASS, "enter passworrd : " + pwd);
		loginButtonClick();
		test.log(Status.PASS, "clicked on button " );
		
	   Select dropown= help.Sorting_AtoZ();
	   dropown.selectByVisibleText("Name (Z to A)");  
	   test.log(Status.PASS, "SELECTPERFORMED ZTOA" );
	  List<String> names=help.productName();
	  System.out.println(names);
	  test.log(Status.PASS, "NAMES" +names);
	
	 
	  help.AddCart().click();
	  help.AddCartremove();
	  System.out.println("-------");
	  System.out.println("-------");
	  System.out.println("-------");
	  dropown.selectByVisibleText("Name (A to Z)");  
	  List<String> names1=help.productName();
	  test.log(Status.PASS, "SELECTPERFORMED ATOZ" );
	  System.out.println("-------");
	  System.out.println("-------");
	  System.out.println("-------");	
	  String actual=help.getTitle();
		Assert.assertEquals(actual, title);
		System.out.println("title"+actual);
		  test.log(Status.PASS, "TITLE" );
		
	 
}

	}


