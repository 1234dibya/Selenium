package javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.selenium.dev/downloads/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		//scrollBy
//		js.executeScript("window.scrollBy(0,500)");
//		Thread.sleep(3000);
//		js.executeScript("window.scrollBy(0,500)");
//		Thread.sleep(3000);
//		js.executeScript("window.scrollBy(0,500)");
//		Thread.sleep(3000);
		
		//scrollTo
		js.executeScript("window.scrollTo(0,500)");
		Thread.sleep(3000);
		js.executeScript("window.scrollTo(0,500)");
		Thread.sleep(3000);
		js.executeScript("window.scrollTo(0,800)");
		Thread.sleep(3000);
		

	}

}
