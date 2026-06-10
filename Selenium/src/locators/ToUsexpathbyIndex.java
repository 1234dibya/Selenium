package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUsexpathbyIndex {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@name='search_query'])[1]")).sendKeys("maa toh bina");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//button[@title='Search']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//img[contains(@src,'https://i.ytimg.com/vi/Aj8TYAlawGs/')]")).click();
		Thread.sleep(500000);
	}

}
