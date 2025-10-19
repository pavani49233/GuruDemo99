package utilities;


import java.io.IOException;

import org.testng.annotations.DataProvider;



public class ReadExcel {

	@DataProvider
	public String[][] ReadData1() throws IOException  {
		String[][] data= Exceldata.getData("Tc001");
		
		return data;
	}
	
	@DataProvider
	public String[][] ReadData2() throws IOException  {
		String[][] data= Exceldata.getData("Tc002");
		
		return data;
	}
	
	@DataProvider
	public String[][] ReadData3() throws IOException  {
		String[][] data= Exceldata.getData("Tc003");
		
		return data;
	}
}
