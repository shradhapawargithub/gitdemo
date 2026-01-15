package Webdriver_practice;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetSize {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
	    driver.get("https://www.flipkart.com/");
	    
	    // To change the size of the browser
	    Dimension d = new Dimension(300, 500);
	    
	    driver.manage().window().setSize(d);
	    
	    //To change the Position of the browser
	    
	    Point p = new Point(300,600);
	    driver.manage().window().setPosition(p);
		
	}

}
