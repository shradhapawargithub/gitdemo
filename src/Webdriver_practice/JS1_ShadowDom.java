package Webdriver_practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JS1_ShadowDom {
	 public static void main(String[] args) {
	        // set your chromedriver path if needed
	        // System.setProperty("webdriver.chrome.driver", "C:\\Drivers\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        try {
	            driver.get("https://books-pwakit.appspot.com/");

	            // 1. Wait for the shadow host to be present
	            WebElement bookApp = wait.until(
	                ExpectedConditions.presenceOfElementLocated(By.cssSelector("book-app[apptitle='BOOKS']"))
	            );

	            // 2. Get the first shadow root
	            SearchContext shadowRoot1 = bookApp.getShadowRoot();

	            // 3. Inside first shadow: wait for inner shadow host
	            WebElement appHeader = wait.until(driver1 ->
	                shadowRoot1.findElement(By.tagName("app-header")));
	            SearchContext shadowRoot2 = appHeader.getShadowRoot();

	            // 4. Inside second shadow: wait for toolbar container
	            WebElement toolbar = wait.until(driver1 ->
	                shadowRoot2.findElement(By.cssSelector("app-toolbar.toolbar-bottom")));

	            // 5. Now find the input box inside toolbar
	            WebElement inputBox = wait.until(driver1 ->
	                toolbar.findElement(By.tagName("book-input-decorator")));
	            
	            WebElement searchBox = wait.until(driver1 -> 
	            inputBox.findElement(By.cssSelector("input[aria-label='Search Books'])")));

	            // 6. Perform interaction: type into the search field
	            searchBox.sendKeys("Selenium Shadow DOM Test");

	            // Optionally: wait a few seconds or for some condition if needed
	            Thread.sleep(3000);

	            System.out.println("✅ Shadow DOM interaction succeeded");

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            driver.quit();
	        }
	    }
	}

