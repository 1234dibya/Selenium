package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Prio {
	@Test(priority=0,invocationCount=4)
	public void Cricbuzz() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		Reporter.log("Criccbuzz got executed");
	}
	@Test(priority=-8,invocationCount=8)
	public void BaskinRobbins() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://baskinrobbinsindia.com/");
		Reporter.log("Criccbuzz got executed");
	}
	@Test(priority=8,invocationCount=1)
	public void Amazon() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://amazon.in/");
		Reporter.log("Criccbuzz got executed");
	}

}
