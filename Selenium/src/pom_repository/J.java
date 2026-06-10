package pom_repository;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;


public class J {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.navigate().to("https://www.globalsqa.com/demo-site/draganddrop/");
		
		WebElement iframe = driver.findElement(By.xpath("//iframe[@class='demo-frame lazyloaded']"));
		
		driver.switchTo().frame(iframe);
		WebElement img1 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
		WebElement img2 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		
		WebElement trash = driver.findElement(By.id("trash"));
			
		Actions a=new Actions(driver);
		a.dragAndDrop(img1, trash).perform();
		a.dragAndDrop(img2, trash).perform();
		driver.switchTo().defaultContent();
		
		WebElement cheetsheet = driver.findElement(By.id("menu-item-6898"));
		cheetsheet.click();
		Thread.sleep(2000);
		driver.navigate().back();
		driver.navigate().forward();
		String originalwindow = driver.getWindowHandle();
		
		driver.findElement(By.linkText("SQL Cheat Sheet")).click();
		Set<String> allwindows = driver.getWindowHandles();
		
		for (String handle : allwindows) {
			if(!handle.equals(originalwindow)){
            driver.switchTo().window(handle);
            WebElement sqljoins = driver.findElement(By.xpath("//p[contains(text(),'Visualizing SQL Joins')]"));
        }
		}
		//WebElement sqljoins = driver.findElement(By.xpath("//p[contains(text(),'Visualizing SQL Joins')]"));		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,1000)");
		Thread.sleep(2000);
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src=new File("./errorShot/pjoin.png");
		FileHandler.copy(temp, src);
		
		
		driver.close();
}
	}



