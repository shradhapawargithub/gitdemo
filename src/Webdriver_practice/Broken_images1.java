package Webdriver_practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_images1 {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.jiomart.com/");
		
		List<WebElement> images = driver.findElements(By.tagName("img"));
		
		System.out.println("Total images: " + images.size());
		
		for(WebElement img : images)
		{
		   String image = img.getAttribute("src");
		   
		   System.out.println(image);
		}
		
	}

}
