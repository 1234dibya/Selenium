package demowebshop_project;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TC_DWS_001 extends Base_class {
	String expectedData="Books";
	@Test
	public void bookPage() {
		driver.findElement(By.partialLinkText("Books")).click();
		String actualData = driver.findElement(By.xpath("//h1[text()='Books']")).getText();
		Assert.assertEquals(expectedData,actualData);
		Reporter.log("successfully navigated to book page");
	}
	
}  