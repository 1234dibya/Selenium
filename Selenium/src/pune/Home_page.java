package pune;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class Home_page {
	public WebDriver driver;
	String expectedTitle="Demo Web Shop";
	String expectedEmail="dibya1@gmail.com";
	String expectedPassword="Dibya@1234";
	
	@Parameters("browser")
	@BeforeClass
	public void toLaunchBrowser(@Optional("edge")String bname) {
		if(bname.equals("safari")) {
			driver=new SafariDriver();
		}
		else if(bname.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(bname.equals("edge")) {
			driver=new EdgeDriver();
		}
		Reporter.log("empty browser got launched");
		driver.manage().window().maximize();
		Reporter.log("browser got maximized");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@BeforeMethod
	public void toLogin() {
		driver.get("https://demowebshop.tricentis.com/");
		String actualTitle = driver.getTitle();
		if(actualTitle.equals(expectedTitle)) {
			Reporter.log("successfully navigated to demowebshop");
		}
		else {
			Reporter.log("failed to navigate");
		}
		driver.findElement(By.linkText("Log in")).click();
		WebElement actualEmail = driver.findElement(By.id("Email"));
		actualEmail.sendKeys(expectedEmail);
		WebElement actualPassword = driver.findElement(By.id("Password"));
		actualPassword.sendKeys(expectedPassword);
		driver.findElement(By.xpath("//input[@value='Log in']")).submit();
		Reporter.log("Successfully login");
		
	}
	@AfterMethod
	public void toLogout() {
		driver.findElement(By.linkText("Log out"));
		Reporter.log("successfully logout");
	}
	@AfterClass
	public void toCloseBrowser() {
		Reporter.log("close the browser");
		driver.quit();
	}
	

}
