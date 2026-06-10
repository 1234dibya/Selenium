package bike;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Bmw {
	@Test(groups="smoke")
	public void bmwop() {
		WebDriver  driver=new ChromeDriver();
		driver.get("https://www.bmw-motorrad.in/en/models/modeloverview.html");
		Reporter.log("Bmw got executed",true);
		driver.quit();
}
}
	