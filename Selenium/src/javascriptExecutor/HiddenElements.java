package javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenElements {

	public static  void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/reg");
		WebElement hiddenElement = driver.findElement(By.id("custom_gender"));
		//To handle javascriptExecutor
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].value='women with beard'",hiddenElement );

	}

}
