package test;



import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.Sortpage;
import utilities.Listerner;
import utilities.ReadExcel;


public class Sorttest extends Basesetup{
		Sortpage sort;
		
		@Test(dataProviderClass = ReadExcel.class,dataProvider =  "ReadData1",groups = {"sanity","smoke"})
		public void saucevalid(String username,String password,String title) throws IOException {
			sort=new Sortpage(threadlocaldri.get());
			sort.LoginWithvalidcred(username, password, title);

		}
}

		
