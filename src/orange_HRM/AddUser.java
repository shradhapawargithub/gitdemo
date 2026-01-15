package orange_HRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddUser {

	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        // ======================
	        // 1. Launch Application
	        // ======================
	        driver.get("https://opensource-demo.orangehrmlive.com/");

	        // ======================
	        // 2. Login as Admin
	        // ======================
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
	                .sendKeys("Admin");

	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        // ======================
	        // 3. Navigate to Admin
	        // ======================
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//span[text()='Admin']"))).click();

	        // ======================
	        // 4. Click Add Button
	        // ======================
	        WebElement addBtn = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//button[normalize-space()='Add']")
	                )
	        );
	        addBtn.click();

	        // ======================
	        // 5. Confirm Add User Page Loaded
	        // ======================
	        wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//h6[text()='Add User']")
	                )
	        );

	        // ======================
	        // 6. Select User Role
	        // ======================
	      //  selectDropdown(wait, "User Role", "Admin");

	        // ======================
	        // 7. Select Employee Name (Auto-suggest)
	        // ======================
	        WebElement empName = wait.until(
	        	    ExpectedConditions.presenceOfElementLocated(
	        	        By.xpath("//h6[text()='Add User']/following::input[contains(@class,'oxd-autocomplete-text-input')][1]")
	        	    )
	        	);

	        	empName.click();
	        	empName.sendKeys("Paul");

	        	wait.until(
	        		    ExpectedConditions.visibilityOfElementLocated(
	        		        By.xpath("//span[text()='Paul Collings']")
	        		    )
	        		).click();

	        // ======================
	        // 8. Select Status
	        // ======================
	        selectDropdown(wait, "Status", "Enabled");

	        // ======================
	        // 9. Enter Username
	        // ======================
	        String userName = "AutoUser" + System.currentTimeMillis();
	        driver.findElement(
	                By.xpath("//label[text()='Username']/following::input[1]")
	        ).sendKeys(userName);

	        // ======================
	        // 10. Enter Password
	        // ======================
	        driver.findElement(
	                By.xpath("//label[text()='Password']/following::input[1]")
	        ).sendKeys("Admin@123");

	        driver.findElement(
	                By.xpath("//label[text()='Confirm Password']/following::input[1]")
	        ).sendKeys("Admin@123");

	        // ======================
	        // 11. Click Save
	        // ======================
	        driver.findElement(
	                By.xpath("//button[normalize-space()='Save']")
	        ).click();

	        // ======================
	        // 12. Verify User Created
	        // ======================
	        wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//div[contains(text(),'Successfully Saved')]")
	                )
	        );

	        System.out.println("✅ User created successfully");

	        driver.quit();
	    }

	    // ==================================================
	    // Reusable Method for OrangeHRM Dropdowns
	    // ==================================================
	    public static void selectDropdown(WebDriverWait wait, String label, String value) {

	        WebElement dropdown = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//h6[text()='Add User']/following::label[text()='"
	                                + label + "']/following::div[contains(@class,'oxd-select-text')][1]")
	                )
	        );
	        dropdown.click();

	        wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//span[text()='" + value + "']")
	                )
	        ).click();
	    }
	}



