package popup;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascriptpopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		driver.switchTo().frame("login_page");
		driver.findElement(By.linkText("CONTINUE")).click();
		Alert ref = driver.switchTo().alert();
		ref.getText();
		Thread.sleep(2000);
		ref.accept();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.get("https://netbanking.hdfcbank.com/netbanking/");
//		driver.switchTo().frame("login_page");
//		driver.findElement(By.linkText("CONTINUE")).click();
//		Alert alert = driver.switchTo().alert();
//		alert.getText();
//		Thread.sleep(2000);
//		alert.accept();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		driver.switchTo().frame("login_page");
//		driver.findElement(By.linkText("CONTINUE")).click();
//		Alert pop=driver.switchTo().alert();
//		System.out.println(pop.getText());
//		Thread.sleep(2000);
//		pop.accept();
		
		
		
		
		
		
		
		
		
//		/destination_publishing_iframe_hdfcbank_0
		
		
		
		
		
		
		
		
		
		
		
//		driver.switchTo().frame("login_page");
//	    driver.findElement(By.linkText("CONTINUE")).click();
//	    
//	    Alert alertpopup = driver.switchTo().alert();
//	    System.out.println(alertpopup.getText());
//	    alertpopup.accept();
//		

	}

}
