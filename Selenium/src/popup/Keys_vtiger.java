package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keys_vtiger {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.vtiger.com/");
		WebElement company = driver.findElement(By.partialLinkText("Company"));
		Actions a=new Actions(driver);
		
		a.moveToElement(company).perform();
		
		driver.findElement(By.partialLinkText("Contact Us")).click();
		WebElement s = driver.findElement(By.xpath("//p[contains(text(), '+91 9243602352')]"));
		
		System.out.println(s.getText());
		
		
		
	}

}
