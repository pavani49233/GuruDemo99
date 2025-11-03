package pages;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import helperclass.helpers;
import utilities.Listerner;

public class Sortpage {
	
	
	WebDriver dri;
	helperclass.helpers help;

	public Sortpage(WebDriver dri) {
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
	

	
	
public void LoginWithvalidcred(String user, String pwd,String title) throws IOException {
	
		ExtentTest test=Listerner.extentThreadLocal.get();
		
          help=new helpers(dri);
		this.enterUserName(user);
		test.log(Status.PASS, "enter username : " + user);
		this.enterPassword(pwd);
		test.log(Status.PASS, "enter passworrd : " + pwd);
		loginButtonClick();
		test.log(Status.PASS, "clicked on button " );
		
	   Select dropown= help.Sorting_AtoZ();
	   dropown.selectByVisibleText("Name (Z to A)");  
	   test.log(Status.PASS, "SELECTPERFORMED ZTOA" );
	   WebDriverWait wait = new WebDriverWait(dri, Duration.ofSeconds(10));
	   wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name")));
	   System.out.println("Product page loaded successfully");

	  List<String> names=help.productName();
	  System.out.println(names);
	  test.log(Status.PASS, "NAMES" +names);
	
	 
	  System.out.println("-------");
	  System.out.println("-------");
	  System.out.println("-------");
	
	  help.AddCart().click();
	  test.log(Status.PASS, "Clicked on Add to Cart");

	  help.RemoveCart();
	  test.log(Status.PASS, "Clicked on Remove from Cart");

	  WebDriverWait wait2 = new WebDriverWait(dri, Duration.ofSeconds(5));
	  wait2.until(driver -> !driver.getTitle().isEmpty());

	  String actual = help.getTitle();
	  System.out.println("DEBUG → Browser title is: [" + actual + "]");
	  System.out.println("Current URL: " + dri.getCurrentUrl());

	
	  Assert.assertTrue(actual.contains("Swag Labs"), 
	      "Unexpected title! Actual: " + actual);

	  System.out.println("Title : " + actual);
	  test.log(Status.PASS, "TITLE VERIFIED: " + actual);
}}