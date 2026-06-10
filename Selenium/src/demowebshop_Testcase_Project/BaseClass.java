package demowebshop_Testcase_Project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {
	public WebDriver driver;
		String expectedTitle="Demo Web Shop";
		String exceptedEmail="dibya8@gmail.com";
		String expectedpassword="Dibya@1234";
		@Parameters("browser")//cross browser testing   
		@BeforeClass
		public void toLaunchBrowser(@Optional("chrome")String bname) {//optional
			if(bname.equals("edge")) {
				driver=new EdgeDriver();
			}
			else if(bname.equals("firefox")){
				driver=new FirefoxDriver();
			}
			else if(bname.equals("chrome")) {
				driver=new ChromeDriver();
			}
			
			Reporter.log("Empty browser got launched",true);
			driver.manage().window().maximize();
			Reporter.log("Browser got maximized",true);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		@BeforeMethod
		public void toLogin() {
			driver.get("https://demowebshop.tricentis.com/");
			String actualTitle=driver.getTitle();
			if(expectedTitle.equals(actualTitle)) {
				Reporter.log("Successfully navigated to demowebshop", true);
			}
			else {
				Reporter.log("Failed to navigated demowebhop",true);
			}
			driver.findElement(By.linkText("Log in")).click();
		    WebElement actualEmail = driver.findElement(By.id("Email"));
		    actualEmail.sendKeys(exceptedEmail);
		    WebElement actualPassword = driver.findElement(By.id("Password"));
		    actualPassword.sendKeys(expectedpassword);
		    driver.findElement(By.xpath("//input[@value='Log in']")).click();
		    Reporter.log("Successfully login", true);	
		}
		@AfterMethod
		public void toLogout() {
			driver.findElement(By.linkText("Log out")).click();
			Reporter.log("Successfully logout",true);
		}
		@AfterClass
		public void toCloseBrowser() {
			Reporter.log("browser closed successfully",true);
			driver.quit();
		}

	}


