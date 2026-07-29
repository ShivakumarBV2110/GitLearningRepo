package demoPackage;


import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.functions.ExpectedCondition;

public class CustomerAppFlow {
	
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws MalformedURLException {
		
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setPlatformName("Android");
		options.setAutomationName("UIAutomator2");
		options.setUdid("RZ8W1077NCV");
		options.setAppPackage("com.rupeek.customer.debug");		
	    options.setAppActivity("com.rupeek.app_main_apk.main.SplashActivity");
	    options.setNoReset(true);
	    
	    AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),
	            options);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    
	 WebElement EnterPIN_TxtBox =    driver.findElement(By.xpath("//android.widget.EditText[@resource-id='com.rupeek.customer.debug:id/pinView']"));
	 
	 wait.until(ExpectedConditions.visibilityOf(EnterPIN_TxtBox));
	 
	 EnterPIN_TxtBox.sendKeys("1234");
	 
	 
	 
	}

}
