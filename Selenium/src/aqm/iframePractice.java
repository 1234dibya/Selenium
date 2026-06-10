package aqm;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframePractice {
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		driver.get("https://www.dream11.com/");
		driver.findElement(By.linkText("About")).click();
		
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		
		Set<String> child = driver.getWindowHandles();
		System.out.println(child);
		 
		for (String s : child) {
			if (!s.equals(parent)) {
				driver.switchTo().window(s);
				driver.findElement(By.linkText("Dream Responsibly")).click();
				
			}
			
		}
		
		
	}	

}
