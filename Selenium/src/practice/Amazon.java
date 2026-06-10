package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
	    WebElement jockey = driver.findElement(By.id("twotabsearchtextbox"));
	    jockey.sendKeys("jockey");
	    driver.findElement(By.id("nav-search-submit-button")).click();
	    WebElement addtocart = driver.findElement(By.xpath("//h2[contains(@aria-label,\"FP23 Men's Super Combed Cotton Elastane Stretch Printed Trunk with Ultrasoft Waistband\")]/../../../..//button[text()='Add to cart']"));
		addtocart.click();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		js.executeScript("window.scrollTo(0,800)");
		driver.switchTo().frame("DAsis");
		driver.findElement(By.xpath("//div[@id='a-popover-content-7']/..//button[text()='Add to cart']")).click();
	}

}
