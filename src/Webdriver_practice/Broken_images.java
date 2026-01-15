package Webdriver_practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_images {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(5000);
		
		List<WebElement> images = driver.findElements(By.xpath("//img"));
		System.out.println("Total images: " + images.size());
		
		for(WebElement img : images)
		{
			String image = img.getAttribute("src");
			System.out.println(image);
			if(image == null || image.isEmpty())
			{
		    System.out.println("link is broken");
			continue;
	     	}
		}
	}
}
