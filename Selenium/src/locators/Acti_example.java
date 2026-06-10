package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Acti_example {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.actitime.com/free-online-trial");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("FirstName")).sendKeys("Dibya");
		Thread.sleep(4000);
		driver.findElement(By.id("LastName")).sendKeys("jyoti");
		Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys("dibya@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("Company")).sendKeys("x");
		driver.close();

	}

}
