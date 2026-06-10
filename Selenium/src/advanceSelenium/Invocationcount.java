package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Invocationcount {

		@Test(invocationCount=1)
		public void cricbuzz() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.cricbuzz.com/");
			Reporter.log("Cricbuzz got executed");
		}
		@Test(invocationCount=4)
		public void baskinRobbins() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.cricbuzz.com/");
			Reporter.log("Cricbuzz got executed");
		}

		@Test(invocationCount=8)
		public void amazon() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.cricbuzz.com/");
			Reporter.log("Cricbuzz got executed");
		}


	}


