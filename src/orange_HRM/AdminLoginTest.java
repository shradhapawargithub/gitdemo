package orange_HRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdminLoginTest {
	
	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(5000);
       
        WebElement username = driver.findElement(By.name("username"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement loginbtn = driver.findElement(By.xpath("//button[@type='submit']"));
        
        username.sendKeys("Admin");
        password.sendKeys("admin123");
        loginbtn .click();
        Thread.sleep(3000);

        String title = driver.getTitle();
        System.out.println("Page Title : " + title);

        driver.quit();
    }
}


