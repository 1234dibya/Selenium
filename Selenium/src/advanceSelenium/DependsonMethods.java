package advanceSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsonMethods {

	public class Prio {
		@Test()
		public void CreateAccount() {
			
			Reporter.log("Create account",true);
		}
		@Test(dependsOnMethods="CreateAccount")
		public void EditAccount() {
			
			Reporter.log("Edit account",true);
		}
		@Test(dependsOnMethods="EditAccount")
		public void DeleteAccount() {
			
			Reporter.log("Delete account",true);
		}

}
}
