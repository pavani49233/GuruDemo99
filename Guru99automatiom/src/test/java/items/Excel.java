package items;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel {
	public static String[][] getdata(String sheetname)throws IOException {
	   
		File excel=new File("./Excelfile/Guru.xlsx");
		System.out.println(excel.exists());
		FileInputStream rawdata=new FileInputStream(excel);
		XSSFWorkbook wb=new XSSFWorkbook(rawdata);
		XSSFSheet sheet=wb.getSheet("Sheet1");
		int rows=sheet.getPhysicalNumberOfRows();
		System.out.println(rows);
		int cols=sheet.getRow(0).getLastCellNum();
		
		String[][] data=new String[rows-1][cols];
		
		for (int i = 0; i < rows-1; i++) {
			
			for (int j = 0; j < cols; j++) {
				DataFormatter df=new DataFormatter();
				data[i][j]=df.formatCellValue(sheet.getRow(i+1).getCell(j));
				
				
			}
			
		}
		return data;
		
	}

}
