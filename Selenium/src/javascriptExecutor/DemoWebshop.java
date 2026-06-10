package javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebshop {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-male")).click();
		WebElement fn = driver.findElement(By.id("FirstName"));
		WebElement ln = driver.findElement(By.id("LastName"));
		
		WebElement em = driver.findElement(By.id("Email"));
		
		
		WebElement ps = driver.findElement(By.id("Password"));
		WebElement cs = driver.findElement(By.id("ConfirmPassword"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='Dibya'",fn );
		js.executeScript("arguments[0].value='jyoti'",ln);
		js.executeScript("arguments[0].value='dibya@gmail.com'",em );
		js.executeScript("arguments[0].value='Dibya@1234'",ps );
		js.executeScript("arguments[0].value='Dibya@1234'",cs );
		driver.findElement(By.id("register-button")).click();

	}

}
