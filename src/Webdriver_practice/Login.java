package Webdriver_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	
	public static void main(String args[]) throws InterruptedException{
		WebDriver driver = new ChromeDriver();   //launch the browser
		driver.manage().window().maximize();     // maximize the browser
		
		driver.get("https://www.facebook.com/");   //launch the url
		Thread.sleep(3000);
		
        WebElement email = driver.findElement(By.xpath("//input[@aria-label='Email address or phone number']"));
		
		WebElement passward = driver.findElement(By.xpath("//input[@name='pass']"));
		
		WebElement loginbutton = driver.findElement(By.xpath("//button[text()='Log in']"));
		
		email.sendKeys("shradhapawar1993@gmail.com");
		
		passward.sendKeys("vhjkjkjk");
		
		loginbutton.click();
		
		Thread.sleep(3000);

    }
}
