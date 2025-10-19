package test;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.loginpage;
import utilities.Listerner;
import utilities.ReadExcel;



public class Logintest extends Basesetup{
	loginpage login;

	@Test(priority = 1, dataProviderClass =   ReadExcel.class,dataProvider =  "ReadData3",groups = {"sanity","smoke","loginfeature"})
	public void saucevalid_1(String username,String password) throws InterruptedException {
		login=new loginpage(threadlocaldri.get());
				
		login.LoginWithValidCredentiaals(username, password);
		
	}

	@Test(priority = 2,   dataProviderClass = ReadExcel.class,dataProvider =  "ReadData2",groups = {"regression"})
	public void saucevalid_2(String username,String password,String title) throws InterruptedException {
		login=new loginpage(threadlocaldri.get());
		login.LoginWithInValidUsername(username, password, title);
		}

	@Test(priority = 3,  dataProviderClass = ReadExcel.class,dataProvider =  "ReadData2",groups = {"regression"})
	public void saucevalid_3(String username,String password,String title) throws InterruptedException {
		login=new loginpage(threadlocaldri.get());
		login.LoginWithInValidUP(username, password, title);
		
	}
     
	@Test( priority = 4,  dataProviderClass = ReadExcel.class,dataProvider =  "ReadData2",groups = {"regression"})
	public void saucevalid_4(String username,String password,String title) throws InterruptedException {
		login=new loginpage(threadlocaldri.get());
		login.LoginWithInValidPassword(username, password, title);
	}


}
