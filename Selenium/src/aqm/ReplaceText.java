package aqm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReplaceText 
{
	public static void main(String[] args) throws Throwable {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		WebElement username = driver.findElement(By.id("email"));
		driver.findElement(By.id("pass")).sendKeys("pass");
		username.sendKeys("Facebbok");
		Thread.sleep(2000);
		username.clear();
		Thread.sleep(2000);
		username.sendKeys("FB");
		
		

	} 	
}
