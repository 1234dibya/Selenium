package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.selenium.dev/downloads/");
		WebElement saucelabs = driver.findElement(By.xpath("//img[@title='Sauce Labs']"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,500)");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollTo(0,800)");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//		Thread.sleep(2000);
		//js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		//WebElement saucelabs = driver.findElement(By.xpath("//img[@title='Sauce Labs']"));
		js.executeScript("arguments[0].scrollIntoView(false)", saucelabs);
		js.executeScript("arguments[0].click()", saucelabs);
		
		

	}

}
