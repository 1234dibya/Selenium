package bike;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HeroHonda {
	@Test(groups="smoke")
	public void Splendor() {
		WebDriver  driver=new ChromeDriver();
		driver.get("https://www.heromotocorp.com/en-in.html");
		Reporter.log("HeroHonda got executed",true);
		driver.quit();
	}
}
