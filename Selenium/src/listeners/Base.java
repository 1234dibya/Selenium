package listeners;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import utility.Util;
//@Listeners(listeners.Mylistenersa.class)
public class Base {
	public WebDriver driver;
	
	@Parameters("browsers")
	@BeforeClass
	public void toLaunchBrowser(@Optional("chrome")String bname) {
		if(bname.equals("edge")) {
			driver=new EdgeDriver();
		}
		else if(bname.equals("safari")) {
			driver=new SafariDriver();
		}
		else if(bname.equals("chrome")) {
			driver=new ChromeDriver();
		}
	}
	@BeforeMethod
	public void toLogin() throws InterruptedException {
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
	}
	@Test
	public void toTestLogo() {
		boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertEquals(status,true);
	}
	@Test
	public void toTestUrl() {
		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/loginj");
	}
	@Test
	public void toTestTitle() {
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	}
	@AfterMethod
	public void toTakeScreenshot(ITestResult result) throws IOException {
		if(ITestResult.FAILURE==result.getStatus()) {
			Util.takesScreenshot(driver, result.getName());
		}
	}
	@AfterClass
	public void tearDown() {
	    if(driver != null) {
	        driver.quit();
	    }
	

	
}
}
	
