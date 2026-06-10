package javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-male")).click();
		WebElement fn = driver.findElement(By.id("FirstName"));
		WebElement ln = driver.findElement(By.id("LastName"));
		WebElement email = driver.findElement(By.id("Email"));
		WebElement pass = driver.findElement(By.id("Password"));
		WebElement cpass = driver.findElement(By.id("ConfirmPassword"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='Dibya'",fn);
		js.executeScript("arguments[0].value='jyoti'",ln);
		js.executeScript("arguments[0].value='dibya@gmail.com'",email);
		js.executeScript("arguments[0].value='Dibya@1234'",pass);
		js.executeScript("arguments[0].value='Dibya'",fn);
		js.executeScript("arguments[0].value='Dibya@1234'",cpass);
		driver.findElement(By.id("register-button")).click();
		js.executeScript("window.scrollBy(0,500)", true);
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		

	}

}
