package dataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Facebook {
	@DataProvider(name="cred")
	public String[][] tosendData() {
		String [][]a= {
				{"dibya@gmail.com","Dibya@1234"},
				{"x@gmailcom","X@1234"},
				{"j@gmail.com","X@1234"}
				};
		return a;
	}
	@Test(dataProvider="cred")
	public void testCase(String username,String password) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
	}
}
