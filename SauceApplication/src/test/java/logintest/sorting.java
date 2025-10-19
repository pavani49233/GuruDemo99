package logintest;


import java.io.IOException;
import java.net.http.WebSocket.Listener;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import loginpages.sortingpages;
import utilities.Listerner;
import utilities.ReadExcel;

@Listeners(Listerner.class)
public class sorting extends BaseTest{
	sortingpages sort;
	
	@Test(dataProviderClass = ReadExcel.class,dataProvider =  "ReadData3",groups = {"sanity","smmoke"})
	public void saucevalid(String username,String password,String title) throws InterruptedException, IOException {
		sort=new sortingpages(dri);
		sort.LoginWithvalidred(username,password,title);
		
	}

}

