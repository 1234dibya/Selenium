package aqm;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class AyushScreenshot 
{
  public static void main(String[] args) throws IOException, Throwable  
  {
	  	 WebDriver driver= new ChromeDriver();
	  	 driver.manage().window().maximize();
	  	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
	  	 driver.get("https://www.myntra.com");
	  	 Thread.sleep(2000);
	  	 driver.findElement(By.linkText("Women")).click();
	  	 
	
}

}
