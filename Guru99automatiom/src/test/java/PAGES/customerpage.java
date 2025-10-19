package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Helperscls.Helpers;

public class customerpage {
	WebDriver dri;
	Helpers help;
	public customerpage(WebDriver dri) {
		this.dri=dri;
		PageFactory.initElements(dri, this);
	}
		@FindBy(xpath = "//a[text()='New Customer']")
		private WebElement touch;
	    
	    @FindBy(name = "name")
	    private WebElement name;
	    
	    @FindBy(xpath = "//input[@value='f']")
	    private WebElement gender;
	    
	    @FindBy(name = "dob")
	    private WebElement dob;
	    
	    @FindBy(name = "addr")
	    private WebElement address;
	    
	    @FindBy(name = "city")
	    private WebElement city;
	    
	    @FindBy(name = "state")
	    private WebElement state;
	    
	    @FindBy(name = "pinno")
	    private WebElement pin;
	    
	    @FindBy(name = "telephoneno")
	    private WebElement mobile;
	    
	    @FindBy(name = "emailid")
	    private WebElement email;
	    
	    @FindBy(name = "password") 
	    private WebElement pwd;
	    
	    @FindBy(name = "sub")
	    private WebElement submit;
	    
	    
	    @FindBy(xpath = "//p[text()='Customer Registered Successfully!!!']")
	    private WebElement RegSuccess;
	    
	    
	    public void AddNewCustomer(String name,String dob,String address,String city,String state,String pin,String mobile,String mail,String pass) throws InterruptedException {
	    this.touch.click();
	    	this.name.sendKeys(name);
	    this.gender.click();
	    this.dob.sendKeys(dob);
	    this.address.sendKeys(address);
	    this.city.sendKeys(city);
	    this.state.sendKeys(state);
	    this.pin.sendKeys(pin);
	    this.mobile.sendKeys(mobile);
	    this.email.sendKeys(mail);
	    this.pwd.sendKeys(pass);
	    boolean isvisible=RegSuccess.isDisplayed();
	    Thread.sleep(3000);
	    System.out.println("Success message visible");
	    Assert.assertEquals(true, isvisible);
	    
	    	
	    }
	    
	    
	}

