package batch;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Bike {
	@Test(groups="smoke")
	public void bikeNew() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.royalenfield.com/in/en/home/");
		Reporter.log("Bmw bikes only available");
		driver.quit();
	}

}
