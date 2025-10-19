package loginTests;

import org.testng.annotations.Test;

import loginPages.LoginPages;
import utilities.RExcelProvider;

public class Logintest extends Basesetup{

	
	LoginPages log;
	
    @Test(dataProvider = "tc_readtest", dataProviderClass = RExcelProvider.class)
	public void TC001(String username,String pass,String title) throws InterruptedException {
		
		log=new LoginPages(dri);
		log.TestCase001(username,pass,title);
		
		
	}
    
    @Test(dataProvider = "tc_readtest2", dataProviderClass = RExcelProvider.class)
   	public void TC002(String username,String pass,String msg) throws InterruptedException {
   		
   		log=new LoginPages(dri);
   		log.TestCase001(username,pass,msg);
   		
   		
   	}
    

}
