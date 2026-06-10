package dataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;	

public class D {
	@DataProvider(name="cred")
	public String [][] toSendData(){
		String [][]a= {
				{"dibya@gmail.com","Dibya@1234"},
				{"dfgh@gmail.com","DFghjgh"},
				{"sdfgh@gmail.com","sdfghj"},
				{"sdfghjkjh@gmail.com","dfghjk"},
				{"dfghjk@gmail.com","dfghj"}
		};
		return a;
	}
		@Test(dataProvider="cred")
		public void testCase(String user,String password) {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.facebook.com/");
			driver.findElement(By.id("email")).sendKeys(user);
			driver.findElement(By.id("pass")).sendKeys(password);
			driver.findElement(By.id("Log in")).click();
	}

}
