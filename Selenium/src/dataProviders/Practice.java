package dataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Practice {
	@DataProvider(name="op")
	public String[][] toSendData(){
		String [][]a= {
				{"dibya@gmail.com","Dibya@1234"},
				{"dibya@gmail1.com","Dibya@123"},
				{"dibya@gmail2.com","Dibya@12"},
		};
		return a;
		
	}
	@Test(dataProvider="op")
	public void testCase(String uname,String password) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys(uname);
		driver.findElement(By.id("pass")).sendKeys(password);
	}
}
