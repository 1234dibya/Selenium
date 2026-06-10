package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Practice {
	@Test(enabled=true)
	public void Create() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Reporter.log("Created successfully");	
		
		}
	@Test(enabled=false)
	public void Edit() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://baskinrobbinsindia.com/");
		Reporter.log("Edited successfully");	
		
	}
	@Test(enabled=true)
    public void Delete() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
	Reporter.log("Deleted successfully");	
	
	}

}
