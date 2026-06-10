package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class User_navigate {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("gender-male")).click();
		
		driver.findElement(By.id("FirstName")).sendKeys("dibya");
		Thread.sleep(2000);
		
		driver.findElement(By.id("LastName")).sendKeys("jyoti");
		Thread.sleep(2000);
		
		driver.findElement(By.id("Email")).sendKeys("jyoti1@gmail.com");
		Thread.sleep(2000);	
		
		driver.findElement(By.id("Password")).sendKeys("Dibya1@1234");
		Thread.sleep(2000);	
		
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Dibya1@1234");
		Thread.sleep(2000);	
		
		driver.findElement(By.id("register-button")).click();
		Thread.sleep(2000);	
		
		
		
		

	}

}
