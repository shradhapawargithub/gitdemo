package Webdriver_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested_ShadowRoot {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("https://www.google.com/");
		
		// How to handle the shadowroot.
		//Nested Shadow root
        WebElement shadowHost_1 = driver.findElement(By.cssSelector("////ntp-app"));
		SearchContext shadowRoot_1 = shadowHost_1.getShadowRoot();
		
		WebElement shadowHost_2 = shadowRoot_1.findElement(By.cssSelector("#searchbox"));
		SearchContext shadowRoot_2 = shadowHost_2.getShadowRoot();
		
		// Find the webelement which is inside shadowroot
		WebElement search = shadowRoot_2.findElement(By.xpath("//div[@id='input']"));
		
		search.sendKeys("Amazon");
	}

}
