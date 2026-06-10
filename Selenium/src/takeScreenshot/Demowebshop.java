package takeScreenshot;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Demowebshop {

//	public static void main(String[] args) throws InterruptedException, IOException {
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.zomato.com/");
//		Thread.sleep(2000);
//		TakesScreenshot z=(TakesScreenshot)driver;
//		File temp = z.getScreenshotAs(OutputType.FILE);
//		File src=new File("./errorShot/zomato.png");
//		FileHandler.copy(temp, src);
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.navigate().to(new URL("https://www.zomato.com/"));
			Thread.sleep(2000);
			TakesScreenshot ts=(TakesScreenshot)driver;
			File temp=ts.getScreenshotAs(OutputType.FILE);
			File src=new File("./errorShot/nn.png");
			FileHandler.copy(temp, src);
			
			
		
	}
		

	}


