package Webdriver_practice;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		DateFormat dateFormat = new SimpleDateFormat("MM.dd.yyyy HH.mm.ss");
		Date date = new Date();
		String currentDateTime = dateFormat.format(date);
		System.out.println("Current date and time is "+ currentDateTime);
		
		driver.get("https://www.meesho.com/");
		Thread.sleep(5000);
				
	    TakesScreenshot t = (TakesScreenshot) driver;
	    
	    File source = t.getScreenshotAs(OutputType.FILE);
	    
	    File dest = new File("C:\\Users\\ASUS\\Desktop\\Software_testing\\Automation_testing\\Screenshot\\" + currentDateTime+ ".jpeg");
		
	    FileHandler.copy(source, dest);
	    
	    Thread.sleep(1000);

	}

}
