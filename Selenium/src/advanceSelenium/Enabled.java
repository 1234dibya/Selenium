package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {

	public class Prio {
		@Test(enabled=true)
		public void Cricbuzz() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.cricbuzz.com/");
			Reporter.log("Criccbuzz got executed");
		}
		@Test(enabled=false)
		public void BaskinRobbins() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://baskinrobbinsindia.com/");
			Reporter.log("Criccbuzz got executed");
		}
		@Test()
		public void Amazon() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://amazon.in/");
			Reporter.log("Criccbuzz got executed");
		}

	}
}
