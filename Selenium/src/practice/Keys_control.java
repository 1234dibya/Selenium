package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keys_control {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/");
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("dibya@1234");
		email.sendKeys(Keys.CONTROL+"A");
		email.sendKeys(Keys.CONTROL+"C");
		WebElement pass = driver.findElement(By.id("pass"));
		Thread.sleep(2000);
		pass.sendKeys(Keys.CONTROL+"V");
		
		
		
		
		

	}

}
