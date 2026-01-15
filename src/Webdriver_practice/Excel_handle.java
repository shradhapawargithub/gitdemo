package Webdriver_practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excel_handle {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		
		//driver.get("https://www.amazon.in/");
		
	//	Thread.sleep(5000);
		
		//How to fetch/get data from excel/json sheet
		//What is parameterization
		
		//External library - apache poi(to work with external data files like - excel,json, pdf,text,word
		
		String filepath = "C:\\Users\\ASUS\\Desktop\\Software_testing\\Automation_testing\\Book1.xlsx" ;
		FileInputStream file = new FileInputStream(filepath);
		
		//open
		Workbook book = WorkbookFactory.create(file);
		
		//select sheet
		Sheet sheet  = book.getSheet("sheet1");
		
		//select row
		Row row = sheet.getRow(9); // Argument - index for Row Number 0,1,2,3,4,..
		int lastRowNumber = sheet.getLastRowNum();
		
		//select cell
		Cell cell = row.getCell(1); //Argument - index for cell Number 0,1,2,3,4,..
        short lastcellNumber = row.getLastCellNum();
        
        //Copy data
        double data = cell.getNumericCellValue() ; //Return type - String
        
        System.out.println(data);
        //cell.getRichStringCellValue(); // Return type - RichTextString
        // double value = cell.getNumericCellValue(); // Return type - double
        //Date date = cell.getDateCellValue(); // Return Type - Date
       }
	
	}

// or 
// Method Chaining
//double data - WorkbookFactory.create(file).getSheet("").getRow(0).getCell(0).getNumericCellValue();












