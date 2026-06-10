package pune;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Books extends Home_page {
	String expectedData="Books";
	@Test
	public void bookPage() {
		driver.findElement(By.partialLinkText("Books")).click();
		String actualData = driver.findElement(By.xpath("//h1[text()='Books']")).getText();
		Assert.assertEquals(actualData,expectedData);
		Reporter.log("successfully navigated to book page");
	}
}
