package assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Amazon {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mamy poko pants"+ Keys.ENTER);
        driver.findElement(By.xpath("//span[text()='MamyPoko Pants All Night Absorb Baby Diapers, Medium (M), 48 Count 7-12 kg']")).click();
		String parent = driver.getWindowHandle();
		System.out.println();
		Set<String> child = driver.getWindowHandles();
		System.out.println();
		for(String s:child) {
			if(!s.equals(parent)) {
				driver.switchTo().window(s);
				Thread.sleep(5000);
				TakesScreenshot d=(TakesScreenshot)driver;
				File temp = d.getScreenshotAs(OutputType.FILE);
				File src=new File("./errorShot/amazon.jpg");
				FileHandler.copy(temp, src);
				Thread.sleep(2000);
				
			}
		}
	}

}
