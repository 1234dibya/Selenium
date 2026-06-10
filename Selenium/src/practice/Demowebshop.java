package practice;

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
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Demowebshop {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		TakesScreenshot ts=(TakesScreenshot)driver;
		//File temp = ts.getScreenshotAs(OutputType.FILE);
		File temp=driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")).getScreenshotAs(OutputType.FILE);
		File src=new File("./errorShot/demo.png");
		FileHandler.copy(temp, src);
		driver.findElement(By.partialLinkText("Books")).click();
		WebElement b = driver.findElement(By.id("products-orderby"));
		Select dropdown=new Select(b);
		dropdown.selectByVisibleText("Price: Low to High");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		//driver.switchTo().alert();
		WebElement facebook = driver.findElement(By.linkText("Facebook"));
		facebook.click();
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		Set<String> child = driver.getWindowHandles();
		for(String s:child) {
			if(!s.equals(parent)) {
			driver.switchTo().window(s);
			driver.findElement(By.id("«r10»")).sendKeys("dibya@gmail.com");
		}
		//js.executeScript("arguments[0].values=dibya@gmail.com",true);
		
		

	}

}
}

