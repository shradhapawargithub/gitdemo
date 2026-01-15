package Webdriver_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Title_Url {
	
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
	    driver.get("https://www.flipkart.com/");
	    Thread.sleep(3000);
	    
	    String url = driver.getCurrentUrl();
	    System.out.println(url);
	    
	    String title = driver.getTitle();
	    System.out.println(title);

}
}