package webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		//boolean bool = driver.findElement(By.xpath("//img[@alt='Facebook']")).isDisplayed();
		 WebElement bool = driver.findElement(By.xpath("//img[@alt='Facebook']"));
		//System.out.println(bool);
		//validation
		Thread.sleep(2000);
		if(bool.isDisplayed()) {
		System.out.println("this logo is displayed");
		}
		else {
		System.out.println("this logo is not  displayed");
		
		

	}

}
}
