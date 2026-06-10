package dropdownorlist;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoWebShop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("Books")).click();
		WebElement book = driver.findElement(By.id("products-orderby"));
		Select dropdown=new Select(book);
		dropdown.selectByVisibleText("Name: A to Z");
		
		
		
		
		 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.get("https://demowebshop.tricentis.com/");
//		
//		driver.findElement(By.partialLinkText("Books")).click();
//		//Price: Low to High
//		WebElement book = driver.findElement(By.id("products-orderby"));
//		Select a=new Select(book);
//		a.selectByVisibleText("Price: Low to High");
		
		

	}

}
