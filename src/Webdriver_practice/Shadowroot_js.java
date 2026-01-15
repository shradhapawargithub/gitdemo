package Webdriver_practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shadowroot_js {
	
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://shop.polymer-project.org"); // Website having Shadow DOM

        Thread.sleep(3000);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1️⃣ Get shadow root element (shop-app)
        WebElement shadowHost = driver.findElement(By.cssSelector("shop-app"));

        WebElement shadowRoot1 = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);

        // 2️⃣ Navigate inside shadow root (app-header)
        WebElement shadowHost2 = shadowRoot1.findElement(By.cssSelector("app-header"));

        WebElement shadowRoot2 = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost2);

        // 3️⃣ Locate button inside shadow and click
        WebElement button = shadowRoot2.findElement(By.cssSelector("a[href='/list/mens_outerwear']"));

        button.click();

        Thread.sleep(4000);
        driver.quit();
    }
}

