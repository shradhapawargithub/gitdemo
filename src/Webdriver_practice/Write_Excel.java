package Webdriver_practice;

import java.io.FileOutputStream;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Write_Excel {
	
	public static void main(String[] args) throws Exception {
		
		//create workbook and sheet
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("ExcelTestData");
		
		//Writing data into excel
		XSSFRow row1 = sheet.createRow(0);
		row1.createCell(0).setCellValue("Name");
		row1.createCell(1).setCellValue("Age");
		
		XSSFRow row2 = sheet.createRow(1);
		row2.createCell(0).setCellValue("John");
		row2.createCell(1).setCellValue("25");
		
		//Save excel file
		FileOutputStream fileoutput = new FileOutputStream("ExcelTestData.xlsx");
		workbook.write(fileoutput);
		fileoutput.close();
		workbook.close();
		
		System.out.println("Excel Written Successfully");
	}

}
