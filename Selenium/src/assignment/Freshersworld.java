package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Freshersworld {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.freshersworld.com/user/register?src=homeheader");
		Thread.sleep(2000);
		driver.findElement(By.name("firstname")).sendKeys("Dibyajyoti");
		Thread.sleep(2000);
		driver.findElement(By.id("lastname")).sendKeys("senapati");
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("");

	}

}
