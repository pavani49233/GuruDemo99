package Guru.utilities;



import java.io.IOException;

import org.testng.annotations.DataProvider;

import io.opentelemetry.sdk.metrics.data.Data;

public class ReadExcelData {
	@DataProvider
	public String[][] Tc001data() throws IOException{
		String[][] data= Exceldata.getdata("TC001");
		return data;
	}
	@DataProvider
	public String[][] Tc002data() throws IOException{
		String[][] data= Exceldata.getdata("TC002");
		return data;
	}
	
	@DataProvider
	public String[][] Tc003data() throws IOException{
		String[][] data= Exceldata.getdata("TC003");
		return data;
	}
	
@DataProvider
    public String[][] Tc004data() throws IOException{
	String[][] data= Exceldata.getdata("TC004");
	
	return data;
	
}
   @DataProvider
    public String[][] Tc005data() throws IOException{
    String[][] data= Exceldata.getdata("TC005");

    return data;
}
   @DataProvider
   public String[][] Tc006data() throws IOException{
	   String[][]data=Exceldata.getdata("TC006");
	   return data;
   }
   @DataProvider
   public String[][] Tc007data() throws IOException{
	   String[][]data=Exceldata.getdata("TC007");
	   return data;
   }
   @DataProvider
   public String[][] Tc008data() throws IOException{
	   String[][]data=Exceldata.getdata("TC008");
	   return data;
   }
}