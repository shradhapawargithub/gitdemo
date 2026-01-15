package Webdriver_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {
	
	public static void main(String[] args) throws InterruptedException {
		
		//Methods of WebDriver
		
	WebDriver driver = new ChromeDriver();
	
	//Purpose - To launch the URL / web application in the browser
	// argument - String
	//Return type - Void
	// Source/declaration - WebDriver
	// Implementation - ChromeDriver
	
	driver.get("https://www.amazon.in/");
	Thread.sleep(5000); // 5 sec delay
	
	//navigate method
	//Purpose - To launch the URL /Web applications in the browser
	driver.navigate().to("https://www.flipkart.com/");
	Thread.sleep(5000); // 5 sec delay
	
	// To click <-- back button, ie. to go to previous page
	driver.navigate().back();
	Thread.sleep(5000); // 5 sec delay
	
	//To click --> forward button, ie. to go to next page
	driver.navigate().forward();
	Thread.sleep(5000); // 5 sec delay
	
	//To click <-- refresh button, ie. to refresh or reload the page
	driver.navigate().refresh();
	
	
	
	}

}
