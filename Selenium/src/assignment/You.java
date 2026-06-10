package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class You {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://youtube.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("search_query")).sendKeys("maheroo");
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//button[@title='Search']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//img[contains(@src,'https://i.ytimg.com/vi/1G0tpiX8uF0/hq720.jpg?sqp')]")).click();
		Thread.sleep(20000);
		driver.quit();
	}

}
