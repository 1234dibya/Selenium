package assignment;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class Paper {

	public static void main(String[] args) throws MalformedURLException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.abhibus.com/");
		driver.manage().window().maximize();
		//driver.navigate().to(new URL("https://www.abhibus.com/"));
	    String titleOfWebpage = driver.getTitle();
	   String sessionId = driver.getWindowHandle();
	   String currentUrl = driver.getCurrentUrl();
	   String sourceCode = driver.getPageSource();
	   Navigation nav = driver.navigate();
	   nav.refresh();
	   Dimension sizeOf = driver.manage().window().getSize();//to get size
	   System.out.println(sizeOf.getHeight());
	   System.out.println(sizeOf.getWidth());
	   Dimension d=new Dimension(500,500);
	   driver.manage().window().setSize(d);
	   Point pos = driver.manage().window().getPosition();
	   System.out.println(pos);
	   System.out.println(pos.getX());
	   System.out.println(pos.getY());
	   Point p=new Point(150,150);
	   driver.manage().window().setPosition(p);
	   System.out.println(titleOfWebpage+" "+sessionId+" "+currentUrl+" "+sourceCode);
	   driver.close();

	}

}
