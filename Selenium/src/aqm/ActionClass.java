package aqm;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass 
{
	public static void main(String[] args) throws Throwable {
		WebDriver driver= new ChromeDriver(); 
		
		driver.manage().window().maximize();
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		
		
		WebElement iframe = driver.findElement(By.xpath("//iframe[@src='../../demoSite/practice/droppable/photo-manager.html']"));
		   
		driver.switchTo().frame(iframe);
		
		Thread.sleep(2000);
		WebElement img1 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		WebElement img2 = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
		
		WebElement img3 = driver.findElement(By.xpath("//img[@alt='On top of Kozi kopka']"));
		WebElement img4 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
		
	    
	    
	    WebElement trashh = driver.findElement(By.id("trash"));
	    
	    Actions A= new Actions(driver);
	    
	    A.dragAndDrop(img1, trashh).perform();
	    A.dragAndDrop(img2, trashh).perform();
	    A.dragAndDrop(img3, trashh).perform();
	    A.dragAndDrop(img4, trashh).perform();  
	    WebElement gallery = driver.findElement(By.id("gallery")); 
	    A.dragAndDrop(img1, gallery).perform();
	    A.dragAndDrop(img2, gallery).perform();
	    A.dragAndDrop(img3, gallery).perform();
	    A.dragAndDrop(img4, gallery).perform();
	    
	    Thread.sleep(2000);
	    driver.switchTo().defaultContent();	 
	    driver.findElement(By.xpath("//*[@id='menu-item-6898']/a")).click();
	   
	    Thread.sleep(2000);
	    
	    
	   
	
	}

}
