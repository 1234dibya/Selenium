package demo;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToNavigateMethod {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.navigate().to("https://www.flipkart.com/");
		//driver.navigate().to(new URL("https://www.flipkart.com/"));
		driver.get("https:www.flipkart.com/");
		Thread.sleep(3000);
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		//to use navigate method
		Navigation nav = driver.navigate();//return type navigation interface
		nav.back();//flipkart
		Thread.sleep(2000);
		nav.forward();//insta
		Thread.sleep(2000);
		nav.refresh();
		
		

	}

} 
