package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseXpathByPreceding {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/HP/OneDrive/Desktop/Movies.html");
		Thread.sleep(2000);
		String text = driver.findElement(By.xpath("//td[text()='KGF2']/preceding-sibling::td")).getText();
		System.out.println(text);
		driver.quit();

	}

}
