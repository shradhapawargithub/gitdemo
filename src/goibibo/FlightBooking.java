package goibibo;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class FlightBooking {
	
		    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	        // 1) Open application
	        driver.get("https://www.goibibo.com");

	        // 2) Login (optional — skip if not needed)
	        try {
	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Login']"))).click();
	            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginid"))).sendKeys("yourEmail");
	            driver.findElement(By.xpath("//button[text()='Next']")).click();
	        } catch (Exception e) {
	            System.out.println("Login skipped.");
	        }
	        //popup handling
	        
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(@class,'sc-koXPp bDtzaf')]"))).click();

	        // 3) Click Flights
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Flights']"))).click();

	        // 4) Select One Way
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(@data-cy,'oneWayTrip')]"))).click();

	        // 5) Enter From City
	        WebElement from = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='From']/following::input[1]")));
	        from.click();
	        from.sendKeys("Pune");
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PNQ']"))).click();

	        // 6) Enter To City
	        WebElement to = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='To']/following::input[1]")));
	        to.click();
	        to.sendKeys("Hyderabad");
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='HYD']"))).click();

	        // 7) Select Travel Date
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Departure']"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@aria-label,'Fri Feb 20 2026')]"))).click();

	        // 8) Select Travellers
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Travellers & Class']"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(@data-cy,'adults-2')]"))).click();

	        // 9) Select Class
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(text(),'Economy/Premium Economy')]"))).click();

	        // 10) Click Apply
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='APPLY']"))).click();

	        // 11) Click Search
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Search')]"))).click();

	        // 12) Click "Okay got it"
	        try {
	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='GOT IT']"))).click();
	        } catch (Exception ignored) {}

	        // 13) Filter airline
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//p[contains(text(),' Air India   ')])[2]"))).click();

	        // 14) Click View Fares
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[text()='VIEW FARES'])[1]"))).click();

	        // 15) Click Book Now
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='BOOK NOW'])[1]"))).click();

	        // 16) Verify review page (just print)
	        try {
	            WebElement review = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[@class='flightBody']")));
	            System.out.println("Review page displayed successfully.");
	        } catch (Exception e) {
	            System.out.println("Review page not found.");
	        }

	        // Close browser
	        driver.quit();
	    }
	}


