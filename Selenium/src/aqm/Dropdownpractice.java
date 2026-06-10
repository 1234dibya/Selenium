  package aqm;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpractice 
{
	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		
		driver.get("https://www.sugarcrm.com/au/request-demo/");
		 Alert jk = driver.switchTo().alert();
		jk.accept();
		
		Thread.sleep(2000);
		WebElement jkk = driver.findElement(By.id("id=\"CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll\""));
		
		WebElement ele= driver.findElement(By.id("id=\"input_1_8\""));
		Select sel= new Select(ele);
		
		Thread.sleep(1000);
		sel.selectByVisibleText("51 - 100 employees");   
		Thread.sleep(1000);
		sel.selectByValue("level1");
		Thread.sleep(1000);
		sel.selectByIndex(5);
		
	}

}
