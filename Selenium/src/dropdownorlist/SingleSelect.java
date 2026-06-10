package dropdownorlist;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelect {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com/reg");
		//Identify all dropdowns
		WebElement daydropdown = driver.findElement(By.id("day"));
		WebElement monthdropdown = driver.findElement(By.id("month"));
		WebElement yeardropdown = driver.findElement(By.id("year"));
		
		//to handle dropdown
		Select a=new Select(daydropdown);	
		Select b=new Select(monthdropdown);
		Select c=new Select(yeardropdown);
		//call methods
		a.selectByIndex(1);
		b.selectByValue("7");
		c.selectByVisibleText("2001");
		System.out.println(b.isMultiple());
		
		List<WebElement> allMonths = b.getOptions();
		for(WebElement name:allMonths) {
			System.out.println(name.getText());
		}
		
		
	}

}
