package items;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class ReadExcel {
	
	
	@DataProvider
	public String[][] readexceldata() throws IOException {
		String[][] data=Excel.getdata("TC001");
		return data;
	}
	
}
