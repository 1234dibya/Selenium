package dataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo {
	@DataProvider(name="cred")
	public String [][] toSendData(){
		String [][]a= {
				{"dibya@gmail.com","Dibya@1234"},
				{"asdfgh@gmail.com","fghj"},
				{"dhdhdh@gmail.com","fghjk"},
				{"sdfghjk@gmail.com","dfghjk"}
		};
		return a;
		
	}
	@Test(dataProvider="cred")
	public void testCase(String uname,String pass) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(uname);
		driver.findElement(By.id("Password")).sendKeys(pass);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}

}
