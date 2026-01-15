package Webdriver_practice;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Screenshot_capture {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(3000);    //delay 3 sec
		
		String Random_str = RandomString.make(3);    // To add random character in name.
		
        TakesScreenshot t = (TakesScreenshot) driver;
	    
	    File source = t.getScreenshotAs(OutputType.FILE);
	    
	    File dest = new File("C:\\Users\\ASUS\\Desktop\\Software_testing\\Automation_testing\\Screenshot\\" + Random_str + ".jpeg");
		
	    FileHandler.copy(source, dest);
	    
	    Thread.sleep(1000);
	    
	 //   driver.get("https://demoqa.com/droppable");
	   // WebElement source = driver.findElement(By.id("draggable"));
	    //WebElement destination = driver.findElement(By.id("droppable"))
	    //Actions act4 = new Actions(driver);
	    //act4.dragAndDrop(source, destination).perform();
	   // Thread.sleep(3000);

		
	}

}
