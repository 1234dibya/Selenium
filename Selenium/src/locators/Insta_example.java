
package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Insta_example {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("username")).sendKeys("dibya@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("dibya@1234");

	}

}
