package MobileAutomation;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.List;

import io.appium.java_client.android.AndroidDriver;

public class MyTestCases {
	
	//those 2 are NEW!!
	
	AndroidDriver driver;
	
	DesiredCapabilities caps = new DesiredCapabilities();
	
	@BeforeTest
	
	public void mySetUp() {
		
		caps.setCapability("platformName", "Android");
		caps.setCapability("appium:deviceName", "KAQA");
		
		File myapp = new File("src/MobileAutomation/calculator.apk");
		
		caps.setCapability("appium:app", myapp.getAbsolutePath());
		
	}
	
	@BeforeMethod
	
	public void myBeforeEachTest() throws MalformedURLException {
		
		driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);
		
	}
	
	
	
	@Test(priority = 1 , enabled = true)
	
	public void MyTest() throws IOException {
		
	driver.findElement(By.id("com.google.android.calculator:id/digit_9")).click();
	
	driver.findElement(By.id("com.google.android.calculator:id/op_mul")).click();
	
	driver.findElement(By.id("com.google.android.calculator:id/digit_5")).click();
	
	System.out.println(driver.findElement(By.id("com.google.android.calculator:id/result_preview")).getText());
	
	String ActualValue = driver.findElement(By.id("com.google.android.calculator:id/result_preview")).getText();
		
	Assert.assertEquals(ActualValue, "45");
	
	TakesScreenshot ts = (TakesScreenshot) driver;
	
	File file = ts.getScreenshotAs(OutputType.FILE);
	
	FileUtils.copyFile(file, new File("src/MobileAutomation/Screenshots/1.jpg"));
	
	}
	
	
	@Test(priority = 2, enabled = true , invocationCount = 3)
	
	public void clickonNumbersOnly() throws IOException, InterruptedException {
		
		List<WebElement> allButtons = driver.findElements(By.className("android.widget.ImageButton"));
		
		for(int i = 0; i < allButtons.size() ; i++) {
			if(allButtons.get(i).getDomAttribute("resource-id").contains("digit")) {
				allButtons.get(i).click();
			}
		}
		Thread.sleep(1000);
		Date timeStamp = new Date();
		
		String newTimeStamp = timeStamp.toString().replace(":", "-");
		
		System.out.println(timeStamp);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File file = ts.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(file, new File("src/MobileAutomation/Screenshots/"+newTimeStamp+".jpg"));	
		
	}
  
}
