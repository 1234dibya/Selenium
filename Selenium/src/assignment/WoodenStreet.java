package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WoodenStreet {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.woodenstreet.com/");
		for(;;) {
			try {
				driver.findElement(By.id("loginclose1")).click();
				break;
			}
			catch(Exception e) {
				Thread.sleep(3000);
			}
			driver.findElement(By.linkText("Sofas")).click();
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//img[@alt='Feltro Sheesham Wood Sofa Bed With Storage (King Size, Walnut Irish Cream)']"));
			Thread.sleep(2000);
			
		driver.findElement(By.xpath("//img[@alt='Everett L-Shape Corner Fabric Sofa (Velvet, Dark Olive Green)']")).click();
			Thread.sleep(2000);
//			driver.findElement(By.xpath("//img[@alt='Henry 3 Seater Sofa'and @data-was-processed='true']")).click();
//			Thread.sleep(2000);
		}

	}

}
