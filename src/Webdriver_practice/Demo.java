package Webdriver_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	
	public static void main(String[] args) {
		
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	
	driver.get("https://www.google.com/");
	
	// How to handle the shadowroot.
	
	// Find the webelement of shadow host. ie. webelement contains shadow root
	WebElement shadowHost = driver.findElement(By.cssSelector("#searchbox"));
	
	//getShadowRoot() - Present in selenium 4.0.0 and above
	//Upto selenium 3.151.59 - Using Javascript executor
	//Get the Shadow root using getShadowRoot()method
	SearchContext shadowRoot = shadowHost.getShadowRoot();
	
	// Find the webelement which is inside shadowroot
	WebElement search = shadowRoot.findElement(By.xpath("//div[@id='input']"));
	
	search.sendKeys("Amazon");

}
}
