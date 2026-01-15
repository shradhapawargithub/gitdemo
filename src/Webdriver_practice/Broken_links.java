package Webdriver_practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_links {
	
	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();

	driver.get("https://www.amazon.in/");
	
	Thread.sleep(5000);
	
	List<WebElement> links = driver.findElements(By.tagName("a"));
	
	for(WebElement link : links)
	{
		String url = link.getAttribute("href");
		System.out.println(url);
		if(url == null)
		{
		System.out.println("link is broken");
		continue;
     	}
		
	//	if(url.equals(null))
	//	{
	//		System.out.println("link is broken");
	//		continue;
	//	}
		
	//	if(url.equals(""))
		//{
			//System.out.println("link is broken");
		//	continue;
	//	}
		
	}
	
    }
}


