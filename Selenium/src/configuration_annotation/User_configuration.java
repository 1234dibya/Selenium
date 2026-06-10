package configuration_annotation;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class User_configuration {
	@BeforeTest
	public void beforeTest() {
		Reporter.log("Before test",true);
	}
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("Before suite",true);
	}
	@BeforeClass
	public void beforeClass() {
		Reporter.log("Before class",true);
	}
	@BeforeMethod
	public void beforeMethod() {
		Reporter.log("Before method",true);
	}
	@AfterTest
	public void afterTest() {
		Reporter.log("After test",true);
	}
	@AfterSuite
	public void afterSuite() {
		Reporter.log("After suite",true);
	}
	@AfterClass
	public void afterClass() {
		Reporter.log("After class",true);
	}
	@AfterMethod
	public void afterMethod() {
		Reporter.log("After method",true);
	}
	@Test
	public void testCase() {
		Reporter.log("Testcase",true);
	}
}
