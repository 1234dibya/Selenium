package demowebshop_Testcase_Project;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_DWS_001 extends BaseClass {
	String expectedData="Books";
	@Test
	public void bookPage() {
		driver.findElement(By.partialLinkText("Books")).click();
		String actualData = driver.findElement(By.xpath("//h1[text()='Books']")).getText();
//		if(actualData.equals(expectedData)) {
//			Reporter.log("successfully navigated to book page",true);
//		}
//		else {
//			Reporter.log("Failed to navigated to book page",true);
//		}
		//Hard assert
//		Assert.assertEquals(actualData,expectedData);
//		Reporter.log("successfully navigated to book page",true);
		//Soft assert
		SoftAssert as=new SoftAssert();
		as.assertEquals(actualData,expectedData);
		Reporter.log("successfully navigated to book page",true);
		as.assertAll();
		
}
}
