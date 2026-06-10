package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Draganddrop {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/#google_vignette");
		WebElement iframe = driver.findElement(By.xpath("//iframe[@class='demo-frame lazyloaded']"));
		driver.switchTo().frame(iframe);
		
        WebElement img1 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
        WebElement img2 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake'] "));
        WebElement img3 = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
        WebElement img4 = driver.findElement(By.xpath("//img[@alt='On top of Kozi kopka']"));
        WebElement trash = driver.findElement(By.id("trash"));
        Actions a=new Actions(driver);
        a.dragAndDrop(img1, trash).perform();
      //  a.dragAndDrop(img2, trash).perform();
        a.dragAndDrop(img3, trash).perform();
       // a.dragAndDrop(img4, trash).perform();
        //otherway
        a.clickAndHold(img2).moveToElement(trash).release().perform();
        a.dragAndDropBy(img4, 821, 137).perform();
        
        
        
        

	}

}
