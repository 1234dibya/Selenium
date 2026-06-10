	package assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream11 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.dream11.com/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("About Us")).click();
		Thread.sleep(2000);
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		Set<String> child = driver.getWindowHandles();
		for(String s:child) {
			if(!s.equals(parent)) {
				driver.switchTo().window(s);
				driver.findElement(By.linkText("Dream Responsibly")).click();
			}
			driver.close();
		}
		
		

	}
	

}
