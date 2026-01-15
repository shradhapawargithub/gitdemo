package Webdriver_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Test {
	
	public static void main(String[] args) {
		
		//until selenium 4.8.0
		// System.setProperty("browserKey", "browser exe path");
		
		//To set browser specific configuration
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ASUS\\Desktop\\Software_testing\\Automation_testing\\Selenium\\chromedriver-win64\\chromedriver.exe");
		
		// To launch the browser
		WebDriver driver = new ChromeDriver();
		
		//To launch /open the url/application in the browser
		driver.get("https://in.bookmyshow.com/");
	}

}
