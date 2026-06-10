package synchronisation;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Makemytrip {

	public static void main(String[] args)  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		driver.findElement(By.xpath("//span[@data-testid='country-lang-switcher']")).click();
		//WebElement country = driver.findElement(By.xpath("//div[text()='Country']"));
		WebElement countryd = driver.findElement(By.xpath("//div[contains(text(),'Country')]/following-sibling::div"));
		countryd.click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		WebElement united = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='United Arab Emirates']")));
		united.click();
				//("//span[text()='United Arab Emirates']"));
//		WebElement s = driver.findElement(By.xpath("//div[text()='Country']/..//span[contains(text(),'United Arab Emirates')]"));
//		Select dropdown=new Select(s);
//		dropdown.getFirstSelectedOption();
		
		
		 

	}

}
