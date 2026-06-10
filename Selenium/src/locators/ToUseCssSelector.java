package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseCssSelector {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//driver.navigate().to(null);
		
		driver.findElement(By.cssSelector("input[value='Search']")).click();
		Thread.sleep(2000);
		driver.quit();

	}

}
