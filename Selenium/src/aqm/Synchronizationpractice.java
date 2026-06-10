package aqm;

import java.time.Duration;
import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Synchronizationpractice {
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.xpath("//span[@data-cy=\'closeModal\']")).click();
		
		driver.findElement(By.xpath("//span[text()=\"Departure\"]")).click();
		

		for (;;) {
			
			try {
				driver.findElement(By.xpath("//div[text()='November 2025']/../..//p[text()='7']")).click();
				break;
				
			} catch (Exception e) {
				driver.findElement(By.xpath("//span[@aria-label=\"Next Month\"]")).click();
			}
			
		}
		
		
	}

}
