package synchronisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplictWait {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.woodenstreet.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement popup = driver.findElement(By.id("loginclose1"));
		//To declare explicit wait
		//WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		//wait.until(ExpectedConditions.visibilityOf(popup)).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
		wait.until(ExpectedConditions.visibilityOf(popup)).click();
		
		//package synchronization;
        
        // Wait for the popup element to be visible
        //WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginclose1")));
        
        // Click on the popup close button
        //popup.click();
        
        // Optional: Close the browser
       // driver.quit();
//    }
//}
	}

}
