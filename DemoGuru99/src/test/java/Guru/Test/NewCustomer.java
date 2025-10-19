package Guru.Test;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


import Guru.Pages.pageNewCustomer;
import Guru.Pages.pageTest;
import Guru.utilities.ReadExcelData;
import Guru.utilities.extentReports;
@Listeners(extentReports.class)
public class NewCustomer extends Basetest{
	pageNewCustomer page;
	
    
	
	@Test(priority = 1,  dataProviderClass = ReadExcelData.class,dataProvider = "Tc005data",groups = {"regression","smoke"})
	public void NEWCustomer(String name,String pass, String title,String namenc,String dob,String add,String city,String state,String pin,String tpno,String mail,String passwordnv) throws InterruptedException {
		page=new pageNewCustomer(threadlocaldri.get());
		page.NewCustomerLogin(name, pass, title, namenc, dob, add, city, state, pin, tpno, mail, passwordnv);
		
	}
	
  
		 
	
	@Test(priority = 2,   dataProviderClass = ReadExcelData.class,dataProvider = "Tc007data",groups = {"regression","smoke","suite"})
	public void DeleteCustomer(String name,String pass,String id) throws InterruptedException {
		page=new pageNewCustomer(threadlocaldri.get());
		page.Deletecustomer(name, pass, id);
		

	}

}
