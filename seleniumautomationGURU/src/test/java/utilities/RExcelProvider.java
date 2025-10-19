package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;



public class RExcelProvider {
	
	@DataProvider
	String[][] tc_readtest() throws IOException {
		String[][] data=Readexceldata.getData("tc001");
		return data;
	}
	

	@DataProvider
	String[][] tc_readtest2() throws IOException {
		String[][] data=Readexceldata.getData("tc001");
		return data;
	}
	
	
}