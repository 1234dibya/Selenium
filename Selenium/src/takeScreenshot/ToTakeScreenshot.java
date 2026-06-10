package takeScreenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToTakeScreenshot {

	public static void main(String[] args)throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		TakesScreenshot h=(TakesScreenshot)driver;
		File temp = h.getScreenshotAs(OutputType.FILE);
		File s=new File("./errorShot/j.png");
		FileHandler.copy(temp, s);
		driver.close();
//		TakesScreenshot ts =(TakesScreenshot) driver;//typecasting
//		File temp = ts.getScreenshotAs(OutputType.FILE);
//		File src=new File("./errorShot/Flipkart.png");
//		FileHandler.copy(temp, src);
//		driver.close();
		

	}

}
