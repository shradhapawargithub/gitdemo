package Webdriver_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipcart {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		Thread.sleep(3000);
		
		driver.get("https://www.flipkart.com/");
		
		driver.findElement(By.xpath("//span[text()='Fashion']")).click();
		

		
		
		
	}
	
}

