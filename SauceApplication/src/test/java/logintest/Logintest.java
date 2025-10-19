package logintest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


import loginpages.LoginPage;
import utilities.Listerner;
import utilities.ReadExcel;

@Listeners(Listerner.class)   

public class Logintest extends BaseTest{
	LoginPage login;
	 
	
	@Test(dataProviderClass = ReadExcel.class,dataProvider =  "ReadData1",groups = {"smoke","sanity"})
	
	public void saucevalid_1(String username,String password,String title) throws InterruptedException {
		login=new LoginPage(dri);
		login.LoginWithInValidPassword(username, password, title);
		
	}

	@Test(dataProviderClass = ReadExcel.class,dataProvider =  "ReadData2",groups = {"regression"})
	public void saucevalid_2(String username,String password,String title) throws InterruptedException {
		login=new LoginPage(dri);
		login.LoginWithInValidUsername(username, password, title);
		}

	@Test(dataProviderClass = ReadExcel.class,dataProvider =  "ReadData2",groups = {"regression"})
	public void saucevalid_3(String username,String password,String title) throws InterruptedException {
		login=new LoginPage(dri);
		login.LoginWithInValidUP(username, password, title);
		
	}
     
	@Test(dataProviderClass = ReadExcel.class,dataProvider =  "ReadData2",groups = {"regression"})
	public void saucevalid_4(String username,String password,String title) throws InterruptedException {
		login=new LoginPage(dri);
		login.LoginWithInValidPassword(username, password, title);
	}

	
}
