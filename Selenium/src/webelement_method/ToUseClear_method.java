package webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseClear_method {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.vtiger.com/vtigercrm/");
		Thread.sleep(2000);
		WebElement user = driver.findElement(By.id("username"));
		user.clear();
		user.sendKeys("dibyajyoti senapati");
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.id("password"));
		password.clear();
		password.sendKeys("Dibya@1234");
		Thread.sleep(2000);
		driver.quit();

	}

}
