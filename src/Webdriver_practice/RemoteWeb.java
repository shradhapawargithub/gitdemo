package Webdriver_practice;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class RemoteWeb {
	
	public static void main(String[] args) {
		
// Can we create the object of remote WebDriver?--> yes
// When we used object of RemoteWebdriver --> Selenium Gride --> for executing test on remote machines(Parallel execution)

// We can create the object of RemoteWenDriver but using argumented constructor which accept the 'capabilities' type argument
// So we need to create the object of DesiredCapabilities and add all the capabilities/configuration for required browser
// For executing scripts on remote machine(parallel) we can use RemoteWebDriver.		

	DesiredCapabilities cap = new DesiredCapabilities();
	cap.setBrowserName("chrome");
	
	RemoteWebDriver driver1 = new RemoteWebDriver(cap);
	
	driver1.get("https://www.amazon.in/");
		
		
		
		
		
		
		
		
		
		
		
	}

}
