package webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseIsDisplayed {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println(login.isDisplayed());
		System.out.println(login.isEnabled());
		driver.findElement(By.name("username")).sendKeys("dibya@1234");
		driver.findElement(By.name("password")).sendKeys("Dibya@1234");
		System.out.println(login.isDisplayed());
	    System.out.println(login.isEnabled());
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,1000)");
	

	}

}

