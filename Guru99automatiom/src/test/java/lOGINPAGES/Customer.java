package lOGINPAGES;

import org.testng.annotations.Test;

import PAGES.Loginpages;
import PAGES.customerpage;
import items.ReadExcel;

public class Customer extends BaseSetup {
	
	Loginpages log;
	customerpage customer;
	
	 @Test(dataProvider = "customerData")
	    public void TC001(String user, String password, String title,
	                      String name, String dob, String city, String district,
	                      String state, String pincode, String mobile,
	                      String email, String password2) {
	       
	    }
	
   	}
	


