package Webdriver_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Maximize_Minimize {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		
		//How to maximize the browser
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//How to minimize the browser
		driver.manage().window().minimize();
		Thread.sleep(5000);
		
		//Interview question
		// If we minimize the browser then how th open/maximize it again
		// ans ---> by using maximize code
		
		driver.manage().window().maximize();
		
		// How to close the browser - close()/quite()
		
		// Diff bet close() and quite()
		
		//using close() we can close the current tab only on which selenium is focused
		driver.close();
		Thread.sleep(5000);
		
		//using quite() we can close the entire browser(ie. all tabs at the same time)
		driver.quit();
		
	}

}
