package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://yonobusiness.sbi/login/yonobusinesslogin");
		
		driver.findElement(By.xpath("//a[text()='Login']")).click();
		
		driver.findElement(By.id("password")).sendKeys("123456wert");
	   
		WebElement eyeIcon =driver.findElement(By.xpath("//div[@class='showPassword shownhide']"));
		Actions ref=new Actions(driver);
		
		ref.clickAndHold(eyeIcon).perform()	;
	
		Thread.sleep(2000);

	}

}
