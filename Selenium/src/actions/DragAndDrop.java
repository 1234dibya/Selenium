package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		

		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		//to capture iframe
		WebElement iframe = driver.findElement(By.xpath("//*[@id=\"post-2669\"]/div[2]/div/div/div[1]/p/iframe"));
		
		//switch to iframe
		driver.switchTo().frame(iframe);
		//capture img
		WebElement img1 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
		WebElement img2 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		WebElement img3 = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
		WebElement img4 = driver.findElement(By.xpath("//img[@alt='On top of Kozi kopka']"));
		//capture trash
		WebElement trash = driver.findElement(By.id("trash"));
		
		Actions a=new Actions(driver);
		//drag and drop element to trash
		a.dragAndDrop(img1, trash).perform();
		//other way
		a.clickAndHold(img2).moveToElement(trash).release().perform();
		//a.dragAndDrop(img2, trash).perform();
		a.dragAndDrop(img3, trash).perform();
		//a.dragAndDrop(img4, trash).perform();
		//other way
		a.dragAndDropBy(img4, 821, 137).perform();
		
		//identify gallery
		WebElement gallery = driver.findElement(By.id("gallery"));
		a.dragAndDrop(img1, gallery).perform();
		a.dragAndDrop(img2, gallery).perform();
		a.dragAndDrop(img3, gallery).perform();
		a.dragAndDrop(img4, gallery).perform();
		
		
		
		
		
		
		
		
		
		
		

	}

}
