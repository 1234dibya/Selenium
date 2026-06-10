package demo;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreManageMethod {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
	    //driver.manage().window().maximize();//to maximize
		//driver.manage().window().minimize();//to minimize the windows
		//driver.manage().window().fullscreen();//to fullscreen
		
//	  Dimension sizeOfBrowser = driver.manage().window().getSize();//to get the size of the browser return type Dimension
//	  System.out.println(sizeOfBrowser);
//	  System.out.println(sizeOfBrowser.getHeight());
//	  System.out.println(sizeOfBrowser.getWidth());
		
//	    Dimension d=new Dimension(500,800);
//	    driver.manage().window().setSize(d);
	   // driver.manage().window().setSize(new Dimension(500,800));//direct way
		
//		Point pos = driver.manage().window().getPosition();//to get the position of the browser and return type Point
//		System.out.println(pos);
//		System.out.println(pos.getX());
//		System.out.println(pos.getY());
		
//	    Point p=new Point(150, 150);
//		driver.manage().window().setPosition(p);//to set the position of the browser
		driver.manage().window().setPosition(new Point(150,150));//direct way
		
	}

}
