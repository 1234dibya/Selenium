package listeners;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.Util;


@Listeners(listeners.Mylistenersa.class)
public class Basea {
	public WebDriver driver;
	
	@BeforeTest
	public void setUp() throws InterruptedException {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
	}
	@Test(priority=1)
	public void testLogo() {
		boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertEquals(status,true);
	}
	@Test(priority=2)
	public void testUrl() {
		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/loginh");
	}
	@Test(priority=3, dependsOnMethods= {"testUrl"})
	public void testTitle() {
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	}
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		if(ITestResult.FAILURE==result.getStatus()) {
			//File screenshotfile =((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			//FileUtils.copyFile(screenshotfile, new FILE("C:\Users\HP\OneDrive\Documents\sc\\failure.png");
//			TakesScreenshot ts=(TakesScreenshot)driver;
//		    File temp = ts.getScreenshotAs(OutputType.FILE);
//		    File src=new File("./errorShot/failure.png");
//		    org.openqa.selenium.io.FileHandler.copy(temp, src);
			Util.takesScreenshot(driver, result.getName());
		}
	}
	@AfterTest
	public void tearDown() {
	    if(driver != null) {
	        driver.quit();
	    }
	}
	
}
