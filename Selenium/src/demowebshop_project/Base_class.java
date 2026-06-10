package demowebshop_project;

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

public class Base_class {
	public WebDriver driver;
	String expectedTitle="Demo Web Shop";
	String expectedEmail="dibya1@gmail.com";
	String expectedPassword="Dibya@1234";
	@Parameters("browser")
	@BeforeClass
	public void toLaunchBrowser(@Optional("chrome")String bname) {
		if(bname.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(bname.equals("edge")) {
			driver=new EdgeDriver();
		}
		else if(bname.equals("chrome")) {
			driver=new ChromeDriver();
		}
		Reporter.log("empty browser got opened");
		driver.manage().window().maximize();
		Reporter.log("browser got maximized");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}      
	@BeforeMethod
	public void toLogin() {
		driver.get("https://demowebshop.tricentis.com/");
		String actualTitle = driver.getTitle();
		if(expectedTitle.equals(actualTitle)) {
			Reporter.log("successfully navigated to webpage");
		}
		else {
			Reporter.log("failed to navigated to webpage");
		}
		driver.findElement(By.linkText("Log in")).click();
		WebElement actualEmail = driver.findElement(By.id("Email"));
		actualEmail.sendKeys(expectedEmail);
		WebElement actualPassword = driver.findElement(By.id("Password"));
		actualPassword.sendKeys(expectedPassword);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Reporter.log("successfully login");
		
	}  
	@AfterMethod
	public void toLogout() {
		driver.findElement(By.linkText("Log out")).click();
		Reporter.log("successfully logout");
	}
	@AfterClass
	public void tocloseBrowser() {
		Reporter.log("successfully close the browser");
		driver.quit();
	}
}
