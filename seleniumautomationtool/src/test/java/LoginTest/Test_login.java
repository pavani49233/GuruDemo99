package LoginTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import LoginPage.Page_Login;
import utilities.Exceldata;
import utilities.ReadExcelData;


public class Test_login extends Basesetup {
        Page_Login page;
    	 
         @Test (dataProviderClass = ReadExcelData.class,dataProvider = "ReadData1")
        public void Logindetails(String name,String pass) {
        	 
			  page=new Page_Login(dri);
        	  page.LoginwithValid(name, pass);
          }
          
       
     }


