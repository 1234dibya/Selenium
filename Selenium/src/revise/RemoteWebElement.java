package revise;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class RemoteWebElement {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.dream11.com/");
		File temp = driver.findElement(By.xpath("//img[@src='https://cdnflags.dream11.com/d11-static-pages/images/dream11LogoWhite.webp']")).getScreenshotAs(OutputType.FILE);
		File src=new File("./errorShot/dream.png");
		FileHandler.copy(temp, src);
		
		

	}

}
