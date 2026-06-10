package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseXpathByAxes {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("file:///C:/Users/HP/OneDrive/Desktop/Movies.html");
		Thread.sleep(2000);
		String text = driver.findElement(By.xpath("//td[text()='KGF2']/following-sibling::td")).getText();
		System.out.println(text);
		

	}

}
