package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keys_control {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("dibya@gmail.com");
		username.sendKeys(Keys.CONTROL+"A");
		username.sendKeys(Keys.CONTROL+"C");
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys(Keys.CONTROL+"V");
		

	}

}
