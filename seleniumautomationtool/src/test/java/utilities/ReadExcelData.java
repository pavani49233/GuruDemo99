package utilities;

import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.testng.annotations.DataProvider;


public class ReadExcelData {
	@DataProvider
	public String[][] ReadData1() throws InvalidFormatException, IOException  {
		String[][] data=new Exceldata().getData("Sheet1");
		
		return data;
	}
}
