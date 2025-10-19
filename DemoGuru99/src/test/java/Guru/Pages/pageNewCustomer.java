package Guru.Pages;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.util.Assert;

import Guru.helpers.helpers;
import Guru.utilities.extentReports;

public class pageNewCustomer {

	WebDriver dri;
	helpers help;

	pageDeleteCustomer del;
	
	public pageNewCustomer(WebDriver dri) {
		this.dri=dri;
		PageFactory.initElements(dri, this);
	}
	

	@FindBy(name = "uid")
	private WebElement username;
	
	
	@FindBy(name = "password")
	private WebElement password;
	
	@FindBy(name="btnLogin")
	private WebElement submitclick;
	
	@FindBy(xpath = "//a[text()='New Customer']")
	private WebElement newcustomerclick;
     
	
	
	@FindBy(name = "name")
	private WebElement NCname;
	
	@FindBy(xpath = "//input[@value='f']")
	private WebElement NCgenderclick;
	
	@FindBy(name = "dob")
	private WebElement NCdob;
	
	@FindBy(name = "addr")
	private WebElement NCaddress;
	
	@FindBy(name = "city")
	private WebElement NCcity;
	
	@FindBy(name="state")
	private WebElement NCstate;
	
	@FindBy(name = "pinno")
	private WebElement NCpin;	
	
	@FindBy(name = "telephoneno")
	private WebElement NCtelephone;

	
	@FindBy(name="emailid")
	private WebElement NCemail;
	
	@FindBy(name = "password")
	private WebElement NCpassword;
	
	@FindBy(name = "sub")
	private WebElement submitNC;
	
	@FindBy(xpath = "//p[text()='Customer Registered Successfully!!!']")
	private WebElement CustomerRegSuccess;

	
	
	public void enterUserName(String uname) {
		username.sendKeys(uname);
	}
	
	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void loginButtonClick() {
		submitclick.click();
	}

	
	public void click() {
		newcustomerclick.click();
	}

	public void enterName(String nameNC) {
		NCname.sendKeys(nameNC);
		
	}
	public void clickgender() {
	NCgenderclick.click();
	}
	public void enterdob(String dob) {
		NCdob.sendKeys(dob);
	}public void enteraddress(String add) {
		NCaddress.sendKeys(add);
	}public void entercity(String city) {
		NCcity.sendKeys(city);
	}public void enterState(String state) {
		NCstate.sendKeys(state);
	}public void enterpin(String pin) {
		NCpin.sendKeys(pin);
		
	}public void entertelephone(String tpno) {
		NCtelephone.sendKeys(tpno);
		
	}public void enteremail(String mail) {
		String CurrentDateAndTime=helpers.GenerateCurrentDateAndTime();
		NCemail.sendKeys((mail+CurrentDateAndTime+"@gmail.com"));
	}public void enterpass(String passwordnc) {
		NCpassword.sendKeys(passwordnc);
	}public void subclickNC() {
		submitNC.click();
		
	}	
	

	 public void NewCustomerLogin(String name, String pass,String title,String namenc,String dob,String add,String city,String state,String pin,String tpno,String mail,String passwordnv) throws InterruptedException {
		// TODO Auto-generated method stub
		help=new helpers(dri);
		ExtentTest test=extentReports.extentThreadLocal.get();
		enterUserName(name);
		test.log(Status.PASS, "entered name"+name);
		enterPassword(pass);
		test.log(Status.PASS, "entered pass"+pass);
		loginButtonClick();
		test.log(Status.PASS, "clicked the submitbutton");
		Thread.sleep(3000);
		click();
		test.log(Status.PASS, "clicked the page");
		String actual=help.getTitle();
		test.log(Status.PASS, "title"+actual);
		System.out.println("Actual Title: "+actual);
	    assertEquals(actual, title);
	    enterName(namenc);
	    test.log(Status.PASS, "entered namenc"+namenc);
	    clickgender();
	    test.log(Status.PASS, "clicked gender");
	    Thread.sleep(3000);
	   enterdob(dob);
	   test.log(Status.PASS, "entered dob"+dob);
	    enteraddress(add);
	    test.log(Status.PASS, "entered address"+add);
	    entercity(city);
	    test.log(Status.PASS, "entered city"+city);
	    Thread.sleep(3000);
	    enterState(state);
	    test.log(Status.PASS, "entered state"+state);
	    enterpin(pin);
	    test.log(Status.PASS, "entered pin"+pin);
	    Thread.sleep(3000);
	    entertelephone(tpno);
	    test.log(Status.PASS, "entered telephone"+tpno);
	    enteremail(mail);
	    test.log(Status.PASS, "entered mail"+mail);
	    Thread.sleep(3000);
	    enterpass(passwordnv);
	    test.log(Status.PASS, "entered password"+passwordnv);
	    subclickNC();
	    test.log(Status.PASS, "clicked submit button");
	    Thread.sleep(3000);	
	    boolean isVisible= CustomerRegSuccess.isDisplayed();
		System.out.println("Success Message Visibility: "+isVisible);
		test.log(Status.PASS, "displayes"+isVisible);
		
		assertEquals(true, isVisible);
		System.out.println("Successfully Created the New Customer");
		

	 }

	
	


	 public void Deletecustomer(String name, String pass, String id) throws InterruptedException {
		// TODO Auto-generated method stub
		 
		 ExtentTest test=extentReports.extentThreadLocal.get();
		 del=new pageDeleteCustomer(dri);
		 Thread.sleep(3000);
		 del.enterUserName(name);
		 test.log(Status.PASS, "entered username"+name);
		 del.enterPassword(pass);
		 Thread.sleep(3000);
		 test.log(Status.PASS, "entered password"+pass);
		 del.loginButtonClick();
		  test.log(Status.PASS, "clicked submit");
		 del.DeleteCustomer();
		 Thread.sleep(3000);
		 test.log(Status.PASS, "delete coustomer");
		 del.enterCustomerId(id);
		 test.log(Status.PASS, "entered id"+id);
		 del.delsubmit();
		
		 test.log(Status.PASS, "clicked submit");
	 }

}
