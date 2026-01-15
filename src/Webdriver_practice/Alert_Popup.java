package Webdriver_practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Popup {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.guru99.com/test/delete_customer.php");
		
		//    //input[@type='submit']
		// //a[text()='Agile Project']
		
		WebElement submit = driver.findElement(By.xpath("//input[@type='submit']"));
		//WebElement agileproject = driver.findElement(By.xpath("//a[text()='Agile Project']"));
		
		//alert popup generate here
		submit.click();
		//agileproject.click();
		
		Thread.sleep(3000);
		
		//To handel alert popup
		Alert alt = driver.switchTo().alert();
		String text = alt.getText();
		System.out.println(text);
		
		// 2nd alert popup generated
		alt.accept();
		//alt.dismiss();
		
		Thread.sleep(5000);
		
		// back to back 2nd alert appear
		// Direct perform action on 2nd alert without switch only click ok/cancel button 
		text = alt.getText();
		System.out.println(text);
		alt.accept();
		
		
		
		
	}

}
