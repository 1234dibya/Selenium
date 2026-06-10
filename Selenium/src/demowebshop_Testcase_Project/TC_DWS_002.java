package demowebshop_Testcase_Project;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_DWS_002 extends BaseClass {
	String expectedData="Computers";
	@Test
	public void computerPage() {
		driver.findElement(By.partialLinkText("Computers")).click();
		String actualData = driver.findElement(By.xpath("//h1[text()='Computers']")).getText();
		Assert.assertEquals(actualData,expectedData);
		Reporter.log("Successfully navigated to Computer page",true);
//		SoftAssert a=new SoftAssert();
//		a.assertNotEquals(actualData,expectedData);
//		Reporter.log("Successfully navigated to computer page",true);
//		a.assertAll();
		
	}
}

