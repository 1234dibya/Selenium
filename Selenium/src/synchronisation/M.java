package synchronisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class M {

	public static void main(String[] args) {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.makemytrip.com/");
			driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
			driver.findElement(By.xpath("//span[text()='From']")).click();
			
			WebElement from = driver.findElement(By.xpath("//input[@placeholder='From']"));
			from.sendKeys("Bhubaneswar");
			
			WebElement bhubaneswar = driver.findElement(By.xpath("//p[text()='Bhubaneswar, India']"));
			driver.findElement(By.xpath("//span[text()='To']")).click();
			
			WebElement to = driver.findElement(By.xpath("//input[@placeholder='To']"));
			to.sendKeys("ranchi");
			
			WebElement ranchi = driver.findElement(By.xpath("//p[text()='Birsa Munda Airport']"));
			driver.findElement(By.xpath("//span[text()='Ranchi']")).click();
			
			Actions ref=new Actions(driver);
			ref.moveToElement(from).perform();
			ref.moveToElement(bhubaneswar).click().perform();
			ref.moveToElement(ranchi).click().perform();

	}

}
