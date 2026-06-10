package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://petdiseasealerts.org/forecast-map/#/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		driver.switchTo().frame(0);
		driver.findElement(By.name("California")).click();
		
		
		
		
		
		//map-instance-5016
		
		
		
		
		
//		WebElement california = driver.findElement(By.id("california"));
//		driver.switchTo().frame("map-instance-41221");
//		JavascriptExecutor js=(JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,1000)");
//		california.click();
//	
	//	Actions a=new Actions(driver);
//		a.moveToElement(california).perform();
//		a.click();
		

	}

}
