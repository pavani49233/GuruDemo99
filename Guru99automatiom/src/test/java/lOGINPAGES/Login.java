package lOGINPAGES;

import org.testng.annotations.Test;

import PAGES.Loginpages;
import items.ReadExcel;

public class Login extends BaseSetup {

	Loginpages log;
	@Test(dataProviderClass = ReadExcel.class,dataProvider = "readexceldata")
	public void TC001(String username,String password,String title) {
   log=new Loginpages(dri);
   log.TestCase001(username,password,title);
	 
	
	}
	
	
	
	}

		
	
	
	

