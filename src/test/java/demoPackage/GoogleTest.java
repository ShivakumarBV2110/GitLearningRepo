package demoPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class GoogleTest {

    @Test
    public void launchGoogle() throws InterruptedException {

    	String browser = System.getProperty("BROWSER");

    	WebDriver driver;

    	switch (browser.toLowerCase()) {

    	    case "chrome":
    	        driver = new ChromeDriver();
    	        break;

    	    case "firefox":
    	        driver = new FirefoxDriver();
    	        break;

    	    case "edge":
    	        driver = new EdgeDriver();
    	        break;

    	    default:
    	        throw new RuntimeException("Invalid browser: " + browser);
    	}

        driver.get("https://www.google.com");

        Thread.sleep(5000);
        System.out.println(driver.getTitle());

        driver.quit();
    }
}