package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_upload {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.naukri.com/registration/createAccount");
		driver.findElement(By.xpath("//h2[contains(text(),'experienced')]")).click();
		//to avoid file handle pop-up
		driver.findElement(By.xpath("//div[@class='resume-upload']")).sendKeys("C:\\Users\\HP\\OneDrive\\Desktop.1pdf");
		Thread.sleep(2000);
		
		

	}

}
