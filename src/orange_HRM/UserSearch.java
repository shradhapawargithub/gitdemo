package orange_HRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserSearch {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(5000);
        
     // Login
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(3000);

        // Navigate to Admin
        driver.findElement(By.xpath("//span[text()='Admin']")).click();
        Thread.sleep(5000);

		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"))
		        .sendKeys("Admin");
		Thread.sleep(5000);

		driver.findElement(By.xpath("//button[text()=' Search ']")).click();

		driver.quit();
	}
	
	
}
