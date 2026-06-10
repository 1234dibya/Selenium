package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
		@Test(priority=-8)
		public void Cricbuzz() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.cricbuzz.com/");
			Reporter.log("Cricbuzz got executed");
		}
		@Test(priority=2)
		public void BaskinRobbins() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://baskinrobbinsindia.com/");
			Reporter.log("Cricbuzz got executed");
		}
		@Test(priority=8)
		public void Amazon() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://amazon.in/");
			Reporter.log("Cricbuzz got executed");
		}

	}

