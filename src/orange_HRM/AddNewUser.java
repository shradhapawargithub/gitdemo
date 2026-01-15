package orange_HRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddNewUser {
	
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

        // Add User
        driver.findElement(By.xpath("//button[text()=' Add ']")).click();
        Thread.sleep(5000);
        
        //User role dropdown
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement userRoleDropdown = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]")
            )
        );

        userRoleDropdown.click();
        
        // for select value from dropdown
        WebElement adminOption = wait.until(
        	    ExpectedConditions.elementToBeClickable(
        	        By.xpath("//span[text()='Admin']")
        	    )
        	);
        	adminOption.click();

        //driver.findElement(By.xpath("(//div[@class='oxd-select-text'])[1]")).click();
       // driver.findElement(By.xpath("//span[text()='Admin']")).click();
      //  Thread.sleep(5000);
        
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //	WebElement empName = wait.until(
        		 //   ExpectedConditions.elementToBeClickable(
        		      //  By.xpath("//input[contains(@class,'oxd-autocomplete-text-input')]")
        		//    )
        	//	);
        //		empName.sendKeys("Paul");
        

        
      //  driver.findElement(By.xpath("//div[@class='oxd-autocomplete-text-input--before']")).sendKeys("John johnson");

        driver.findElement(By.xpath("//div[text()='-- Select --']")).click();
        driver.findElement(By.xpath("//span[text()='Enabled']")).click();

        driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"))
                .sendKeys("TestUser01");

        driver.findElement(By.xpath("(//input[@type='password'])[1]"))
                .sendKeys("Admin@123");

        driver.findElement(By.xpath("(//input[@type='password'])[2]"))
                .sendKeys("Admin@123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(3000);
        driver.quit();
    }
}


