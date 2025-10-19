package Guru.Test;



import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Guru.Pages.pageTest;
import Guru.helpers.helpers;
import Guru.utilities.ReadExcelData;
import Guru.utilities.extentReports;
@Listeners(extentReports.class)

public class logintest extends Basetest {
	
       pageTest page;
     
 
     @Test( priority = 1 , dataProviderClass = ReadExcelData.class,dataProvider = "Tc001data",groups = {"regression","smoke"})
	public void logintest1(String name,String pass,String title) {
		page=new pageTest(threadlocaldri.get());
		page.loginwithValidDetails(name, pass,title);
		
				
	}
     @Test(priority = 2 , dataProviderClass = ReadExcelData.class,dataProvider = "Tc002data",groups = {"regression","smoke","suite"})
    public void logintest2(String user,String pass,String msg) {
    	page=new pageTest(threadlocaldri.get());
    	page.loginwithInValidUser(user, pass,msg);
    	
    }
     
     @Test(priority = 3, dataProviderClass = ReadExcelData.class,dataProvider = "Tc003data",groups = {"regression","suite"})
     public void logintest3(String user,String pass,String msg) {
     	page=new pageTest(threadlocaldri.get());
     	page.loginwithInValidPass(user, pass,msg);
     	
     }
      
     @Test(priority = 4 , dataProviderClass = ReadExcelData.class,dataProvider = "Tc004data",groups = {"suite","smoke"})
     public void logintest4(String user,String pass,String msg) {
     	page=new pageTest(threadlocaldri.get());
     	page.loginwithInValidDetails(user, pass,msg);
     	
     }
      
   

}
