package flipcart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import dev.failsafe.internal.util.Assert;

import java.time.Duration;
import java.util.Set;

public class AddToCart {
	
	public static void main(String[] args) throws InterruptedException {

	    WebDriver driver = new ChromeDriver();
	    
	    driver.manage().window().maximize();
	    
	    driver.get("https://www.flipkart.com");
	  
	        // Search for product
	        WebElement searchBox = driver.findElement(By.name("q"));
	        	           	           	            
	        searchBox.sendKeys("t shirt");
	      
	        searchBox.submit();
	        Thread.sleep(5000);

	        // Click first product
	        WebElement firstProduct = driver.findElement(By.xpath("//span[text()='Men Graphic Print Round Neck Pure Cotton Black T-Shirt'])"));
	        firstProduct.click();
	        Thread.sleep(5000);

	        // Switch to product tab
	        String parent = driver.getWindowHandle();
	        Set<String> windows = driver.getWindowHandles();
	        for (String win : windows) {
	            if (!win.equals(parent)) {
	                driver.switchTo().window(win);
	                break;
	            }
	        }

	        // Click Add to Cart
	        WebElement addToCartBtn = driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]"));
	        addToCartBtn.click();

	        // Verify cart page loaded
	        WebElement cartTitle = driver.findElement(By.xpath("//span[contains(text(),'My Cart')]"));

	}
}
	



