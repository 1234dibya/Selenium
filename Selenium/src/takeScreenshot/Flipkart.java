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

public class Flipkart {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		TakesScreenshot ts=(TakesScreenshot)driver;
//		File temp = ts.getScreenshotAs(OutputType.FILE);
//		File src=new File("./errorShot/ee.png");
//		FileHandler.copy(temp, src);
		File temp = driver.findElement(By.xpath("//img[@alt='Flight Bookings']")).getScreenshotAs(OutputType.FILE);
		File src=new File("./errorShot/oo.png");
		FileHandler.copy(temp, src);
		

	}

}
