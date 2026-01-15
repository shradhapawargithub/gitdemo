package Webdriver_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDom {
	
		    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://books-pwakit.appspot.com/");

	        Thread.sleep(3000);

	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        // Step 1 → Get the shadowHost element (book-app)
	        WebElement shadowHost = driver.findElement(By.tagName("book-app"));

	        // Step 2 → Get shadowRoot using JS executor
	        WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot;", shadowHost);

	        // Step 3 → Now find the input inside shadowRoot using JS again
	        WebElement searchInput = (WebElement) js.executeScript("return arguments[0].querySelector('app-header app-toolbar.toolbar-bottom paper-input#input input');",
	                shadowRoot);

	        searchInput.sendKeys("Knowledge Share");
	        System.out.println("Successfully entered text using JS Executor!!");

	        Thread.sleep(3000);
	        driver.quit();
	    }
	}


