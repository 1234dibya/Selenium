package dataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demowebshop {
	@DataProvider(name="kl")
	public String[][] toSendData() {
		String [][]a= {
				{"dibya@gmail.com","dibya@1234"},
				{"dibya8@gmail.com","Dibya@1234"},
				{"santosh@gmail.com","Santosh@1234"}
	};
		return a;
		
}
	@Test(dataProvider="kl")
	public void testCase(String username,String password) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/ ");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}
}
