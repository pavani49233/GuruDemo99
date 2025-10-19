package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Readexceldata {
	
	public  void addition() {
		System.out.println(2+3);
	}

	public static String[][] getData(String sheetname) throws IOException {
		
		File filepath=new File("./TestData/Guru.xlsx");
		FileInputStream fi=new FileInputStream(filepath);
		
		XSSFWorkbook workbook=new XSSFWorkbook(fi);
		XSSFSheet sheet=workbook.getSheet(sheetname);
		
		 int numberofrows=sheet.getPhysicalNumberOfRows();
		int numberofcolumns= sheet.getRow(0).getLastCellNum();
		
		System.out.println("Rows Count: "+numberofrows+" "+"Columns Count: "+numberofcolumns);
		
		String[][] data = new String[numberofrows-1][numberofcolumns];
		
		for(int i=0;i<numberofrows-1;i++)
		{
			
			for(int j=0;j<numberofcolumns;j++) 
			{
				
				DataFormatter dt = new DataFormatter();
				data[i][j] =dt.formatCellValue(sheet.getRow(i+1).getCell(j));
			}

		}
		
		
		return data;
	}
}
