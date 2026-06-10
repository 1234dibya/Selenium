package takeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import revise.TakeScreenshotAs;

public class Practice {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/account/login?ret=/");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		TakesScreenshot ts=(TakesScreenshot)driver;
		File temp = driver.findElement(By.xpath("//img[@alt='Flipkart']")).getScreenshotAs(OutputType.FILE);
		File src=new File("./errorShot/flip.png");
		FileHandler.copy(temp, src);
		
		
		
		
		
		
//		TakesScreenshot h=(TakesScreenshot)driver;
//		File temp = h.getScreenshotAs(OutputType.FILE);
//		File src=new File("./errorShot/fl.png");
//		FileHandler.copy(temp, src);
//		
		

	}

}
