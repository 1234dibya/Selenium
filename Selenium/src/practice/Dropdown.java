package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.facebook.com/reg");
		WebElement day = driver.findElement(By.id("day"));
		WebElement month = driver.findElement(By.id("month"));
		WebElement year = driver.findElement(By.id("year"));
		Select a=new Select(day);
		Select b=new Select(month);
		Select c=new Select(year);
		a.selectByIndex(1);
		b.selectByValue("4");
		c.selectByVisibleText("2025");
		System.out.println(b.isMultiple());
		List<WebElement> allMonths = b.getOptions();
		for(WebElement x:allMonths) {
			System.out.println(x.getText());
		}

	}

}
