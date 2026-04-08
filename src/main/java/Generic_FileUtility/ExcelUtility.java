package Generic_FileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
//C:\Users\Win10\eclipse-workspace\DemoBlaze\testscriptData\DemoBlaze.xlsx
public class ExcelUtility {
	public String getDataFromExcel(String sheetname, int rowNum, int celNum) throws Throwable {
		FileInputStream fis = new FileInputStream("./testscriptData/DemoBlaze.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		Row row = sh.getRow(rowNum);
		Cell cel = row.getCell(celNum);
		String data = cel.getStringCellValue();

		return data ;
	}
	
	public int getRowcount(String sheetname) throws Throwable, Throwable {
		FileInputStream fis = new FileInputStream("./testscriptData/DemoBlaze.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetname).getLastRowNum();
		return rowCount;
	}
	
	public void setDataIntoExcel(String sheetname, int rowNum, int celNum,String data) throws Throwable {
		FileInputStream fis = new FileInputStream("./testscriptData/DemoBlaze.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheetname).getRow(rowNum).createCell(celNum).setCellValue(data);
		
		FileOutputStream fos = new FileOutputStream("./testscriptData/DemoBlaze.xlsx");
		wb.write(fos);
		wb.close();
	}

}
