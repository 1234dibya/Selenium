package assignment;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class Barbequenation {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.barbequenation.com/");
		driver.manage().window().maximize();
		String sessionId = driver.getWindowHandle();
		String url = driver.getCurrentUrl();
		Dimension sizeOf = driver.manage().window().getSize();
		Point positionOfBrowser = driver.manage().window().getPosition();
		System.out.println(positionOfBrowser+" "+ sessionId+" "+sizeOf);
		driver.quit();

	}

}
