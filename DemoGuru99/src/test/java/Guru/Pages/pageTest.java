package Guru.Pages;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.Assertion;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Guru.helpers.helpers;
import Guru.utilities.extentReports;

public class pageTest {
	
	
	WebDriver dri;
	helpers help;

	public pageTest(WebDriver dri) {
		// TODO Auto-generated constructor stub
		this.dri=dri;
		PageFactory.initElements(dri, this);
		
	}
	
	@FindBy(name = "uid")
	private WebElement username;
	
	
	@FindBy(name = "password")
	private WebElement password;
	
	@FindBy(name="btnLogin")
	private WebElement submitclick;
	
	
	public void enterUserName(String uname) {
		username.sendKeys(uname);
	}
	
	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void loginButtonClick() {
		submitclick.click();
	}



	public void loginwithValidDetails(String name, String pass,String title) {
		// TODO Auto-generated method stub
		help=new helpers(dri);
		ExtentTest test=extentReports.extentThreadLocal.get();
		enterUserName(name);
		test.log(Status.PASS, "entered name"+name);
		enterPassword(pass);
		test.log(Status.PASS, "entered password"+pass);
		loginButtonClick();
		test.log(Status.PASS, "clicked"+pass);
		String actual=help.getTitle();
		test.log(Status.PASS, "text printed"+title);
		System.out.println("  Title: "+actual);
		assertEquals(actual, title);
		
		
		
	}
	public void loginwithInValidUser(String name, String pass,String msg) {
		// TODO Auto-generate method stub
	    help=new helpers(dri);
	    ExtentTest test=extentReports.extentThreadLocal.get();
		enterUserName(name);
		test.log(Status.PASS, "entered name"+name);
		enterPassword(pass);
		test.log(Status.PASS, "entered password"+pass);
		loginButtonClick();
		test.log(Status.PASS, "clicked"+pass);
		help.ExplicitWaitAlert();
		Alert alert= help.alertmsg();
		String alertmsg= alert.getText();
		test.log(Status.PASS, "alert popup"+alertmsg);
		System.out.println("Error Msg: "+alertmsg);
		alert.accept();
		test.log(Status.PASS, "alertaccept");
		assertEquals(alertmsg, msg);
	}
	public void loginwithInValidPass(String name, String pass,String msg) {
		// TODO Auto-generated method stub
		help=new helpers(dri);
		ExtentTest test=extentReports.extentThreadLocal.get();
		enterUserName(name);
		test.log(Status.PASS, "entered name"+name);
		enterPassword(pass);
		test.log(Status.PASS, "entered password"+pass);
		loginButtonClick();
		test.log(Status.PASS, "clicked"+pass);
		help.ExplicitWaitAlert();
		Alert alert= help.alertmsg();
		String alertmessage= alert.getText();
		test.log(Status.PASS, "alert popup"+alertmessage);
		System.out.println("Error Msg: "+alertmessage);
		alert.accept();
		test.log(Status.PASS, "alertaccept");
		assertEquals(alertmessage, msg);
	}
	public void loginwithInValidDetails(String name, String pass,String msg) {
		// TODO Auto-generated method stub
		help=new helpers(dri);
		ExtentTest test=extentReports.extentThreadLocal.get();
		enterUserName(name);
		test.log(Status.PASS, "entered name"+name);
		enterPassword(pass);
		test.log(Status.PASS, "entered password"+pass);
		loginButtonClick();
		test.log(Status.PASS, "clicked"+pass);
		help.ExplicitWaitAlert();
		Alert alert=help.alertmsg();
		test.log(Status.PASS, "alert popup"+alert);
		String alertmsg=alert.getText();
		System.out.println("Error Msg: "+alertmsg);
		alert.accept();
		test.log(Status.PASS, "alertaccept");
		assertEquals(alertmsg, msg);
		
		
	}

}

