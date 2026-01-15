package Webdriver_practice;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.chrome.ChromeDriver;

public class JS_ShadowRoot {
	
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://books-pwakit.appspot.com/");

        // 1. Find shadow host
        WebElement host = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']"));

        //Use Javascript statement to get the shadow root
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement shadowRoot1 = (WebElement) js.executeScript("return arguments[0].shadowRoot",host);
      
        // 2.Inside that shadow root, find header
        WebElement header = shadowRoot1.findElement(By.tagName("app-header"));
        
        // 3. Inside that, find toolbar / input
        WebElement toolbar = header.findElement(By.cssSelector("app-toolbar.toolbar-bottom"));
        
        //4. Inside that get book input decorator
        WebElement input = toolbar.findElement(By.tagName("book-input-decorator"));

        //5. Get input search box
        WebElement searchbox = input.findElement(By.cssSelector("input[aria-label='Search Books']"));
        
        searchbox.sendKeys("Knowledge Share");
        
        System.out.println("Successfully typed in to searchbox");
    }
}
   

