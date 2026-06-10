package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://omayo.blogspot.com/");
		WebElement comp = driver.findElement(By.linkText("compendiumdev"));
		Actions a=new Actions(driver);
		Thread.sleep(2000);
		a.moveToElement(comp).keyDown(Keys.CONTROL).click().keyUp(Keys.CONTROL).perform();

	}

}
