package testscript;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {
		String actualtitle="Facebook – log in or sign up";
		String username="dibya@gmail.com";
		String password="Dibya@1234";
		String actualurl="https://www.facebook.com/";
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("browser is maximized");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		System.out.println("enter the url");
		
		
		String expectedurl = driver.getCurrentUrl();
		if(expectedurl.equals(actualurl)) {
			System.out.println("browser navigated to the login page successfully");
		}
		else {
			System.out.println("Failed to navigate to the url");
		}
		String expectedtitle = driver.getTitle();
		
		if(actualtitle.equals(expectedtitle)) {
			System.out.println("title meets successfully");
		}
		else {
			System.out.println("title not meets successfully");
		}
		
		//username
		WebElement usernametextfield = driver.findElement(By.id("email"));
		usernametextfield.clear();
		usernametextfield.sendKeys("username");
		
		String actual=usernametextfield.getAttribute("value");
		if(username.equals(actual)) {
			System.out.println("");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
