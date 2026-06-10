package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseXpathByDependentAndIndependent {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	driver.get("https://www.shoppersstack.com/");
		
		Thread.sleep(60000);
		driver.findElement(By.xpath("//span[text()='roadster']/../..//button[text()='add to cart']")).click();
	}

}
