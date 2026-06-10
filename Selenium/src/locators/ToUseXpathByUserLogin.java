package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseXpathByUserLogin {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(10000);
		driver.findElement(By.id("loginBtn")).click();
		Thread.sleep(10000);
		driver.findElement(By.id("Email")).sendKeys("dibyajyotisenapati033@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("Password")).sendKeys("Dibya@898989");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Login")).click();
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		driver.findElement(By.id("//button[@id='loginBtn']")).click();
//		Thread.sleep(8000);
//		driver.findElement(By.id("Email")).sendKeys("dibyajyotisenapati033@gmail.com");
//		Thread.sleep(2000);
//		driver.findElement(By.id("Password")).sendKeys("Dibya@898989");
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Login")).click();
//		Thread.sleep(2000);
//		driver.quit();
		//button[@id='loginBtn']
////span[text()='Login']
	}

}
