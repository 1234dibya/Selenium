package webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseGetSize {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		Dimension size = driver.findElement(By.id("newsletter-subscribe-button")).getSize();
		Thread.sleep(2000);
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		Rectangle rect = driver.findElement(By.id("newsletter-subscribe-button")).getRect();
		Thread.sleep(2000);
		System.out.println(rect.x);
		System.out.println(rect.y);
		System.out.println(rect.height);
		System.out.println(rect.width);
		
		

	}

}
