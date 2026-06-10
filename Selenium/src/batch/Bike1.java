package batch;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Bike1 {

	@Test(groups="functional")
	public void bikeNew() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.jaguar.com/en-in/jdx/index.html");
		Reporter.log("Jaguar new edition available");
		driver.quit();
	}
}
