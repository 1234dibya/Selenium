package advanceSelenium;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnTestng {
	@Test
	public void Cricbuzz() {
		Reporter.log("Cricbuzz got executed", true);
	}
	@Test
	public void Bigbasket() {
		Reporter.log("Bigbasket got executed", true);
	}
	@Test
	public void Aeroplane() {
		Reporter.log("Aeroplane got executed", true);
	}
	@Test(priority=-1)
	public void Amazon() {
		Reporter.log("Amazon got executed", true);
	}
}
