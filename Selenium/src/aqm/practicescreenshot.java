package aqm;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import revise.TakeScreenshotAs;

public class practicescreenshot {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//img[@alt=\"Mobiles & Tablets\"]"));
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		File temp= driver.findElement(By.xpath("//img[@alt=\"Mobiles & Tablets\"]")).getScreenshotAs(OutputType.FILE);
		
		File src= new File("./errorShot/uyi.png");
		FileHandler.copy(temp, src);
		
		
	}
}
