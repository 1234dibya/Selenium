package aqm;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import revise.TakeScreenshotAs;

public class ElementScreenshot 
{
	public static void main(String[] args) throws Throwable {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		
		driver.get("https://www.flipkart.com/");
		 Thread.sleep(2000);
		 
		 driver.findElement(By.xpath("//img[@alt=\"Minutes\"]"));
		 
		TakesScreenshot ts=(TakesScreenshot)driver;
		 File temp=driver.findElement(By.xpath("//img[@alt=\"Minutes\"]")).getScreenshotAs(OutputType.FILE);
		 
		 File src= new File("./errorShot/yu.png");
		 FileHandler.copy(temp, src);
		 
		
	}

}
