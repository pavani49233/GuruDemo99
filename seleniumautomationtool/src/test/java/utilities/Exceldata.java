package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Exceldata {
      
	public  String[][] getData(String sheetname)throws InvalidFormatException, IOException {
		
	File file=new File("./Testdata/Book2.xlsx");
	System.out.println(file.exists());
	FileInputStream rawdata=new FileInputStream(file);
    XSSFWorkbook wb=new XSSFWorkbook(rawdata);
    XSSFSheet sheet=wb.getSheet(sheetname);
     int rows=sheet.getPhysicalNumberOfRows();
     System.out.println(rows);
     
     int cols=sheet.getRow(0).getLastCellNum();
     
      String[][] data=new String[rows-1][cols];
      for (int i = 1; i < rows; i++) {
    	  for (int j = 0; j < cols; j++) {
			DataFormatter df=new DataFormatter();
			data[i-1][j]=df.formatCellValue(sheet.getRow(i).getCell(j));
		}
    	  
		
	}
      wb.close();
      rawdata.close();
      return data;
	
}
}
